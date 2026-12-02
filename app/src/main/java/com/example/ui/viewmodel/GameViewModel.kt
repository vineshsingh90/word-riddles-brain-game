package com.example.ui.viewmodel

import android.app.Activity
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.RiddleBank
import com.example.data.ads.RewardAdCoordinator
import com.example.data.ads.RewardAdPlacement
import com.example.data.ads.RewardAdResult
import com.example.data.local.AppPreferences
import com.example.data.local.ThemeMode
import com.example.data.repository.GameProgressRepository
import com.example.data.repository.LevelSolveOutcome
import com.example.data.review.InAppReviewCoordinator
import com.example.model.InteractiveMechanic
import com.example.model.InteractiveOption
import com.example.model.PuzzleType
import com.example.model.RiddleLevel
import com.example.model.SolvedLevelRecord
import com.example.model.UserProfile
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

data class LetterTile(
    val id: Int,
    val char: Char
)

data class SolvedModalState(
    val level: RiddleLevel,
    val coinsEarned: Int,
    val iqGained: Int,
    val usedSkip: Boolean,
    val alreadySolved: Boolean = false,
    val nextLevelId: String?
)

data class ActivePuzzleState(
    val level: RiddleLevel,
    val levelDocId: String,
    val isDailyChallenge: Boolean,
    val availableTiles: List<LetterTile> = emptyList(),
    val placedTileIds: List<Int?> = emptyList(),
    val lockedIndices: Set<Int> = emptySet(),
    val eliminatedOptions: Set<String> = emptySet(),
    val sequenceCompletedIds: List<String> = emptyList(),
    val clueRevealed: Boolean = false,
    val attempts: Int = 0,
    val hintsUsedOnLevel: Int = 0,
    val feedbackMessage: String? = null,
    val shakeTrigger: Int = 0,
    val isCompleting: Boolean = false,
    val solvedModal: SolvedModalState? = null
)

sealed interface DashboardUiState {
    data object Loading : DashboardUiState
    data class Success(
        val profile: UserProfile,
        val solvedRecords: List<SolvedLevelRecord>,
        val solvedIds: Set<String>,
        val dailyChallenge: RiddleLevel,
        val isDailyCompleted: Boolean,
        val nextUnsolvedLevel: RiddleLevel
    ) : DashboardUiState

    data class Error(val message: String) : DashboardUiState
}

data class DailyCheckInUiState(
    val claimedToday: Boolean = false,
    val streakDays: Int = 0,
    val rewardCoins: Long = GameProgressRepository.DAILY_CHECK_IN_COINS,
    val lastClaimedDate: String = ""
)

class GameViewModel(
    private val repository: GameProgressRepository,
    private val appPreferences: AppPreferences? = null,
    private val inAppReviewCoordinator: InAppReviewCoordinator? = null,
    private val rewardAdCoordinator: RewardAdCoordinator? = null,
    private val todayProvider: () -> String = { RiddleBank.todayDateString() },
    private val yesterdayProvider: () -> String = { RiddleBank.yesterdayDateString() }
) : ViewModel() {

    private val checkInMutex = Mutex()

    private val _themeMode = MutableStateFlow(appPreferences?.getThemeMode() ?: ThemeMode.SYSTEM)
    val themeMode: StateFlow<ThemeMode> = _themeMode.asStateFlow()

    private val _largeRiddleText = MutableStateFlow(appPreferences?.isLargeRiddleText() ?: false)
    val largeRiddleText: StateFlow<Boolean> = _largeRiddleText.asStateFlow()

    private val _activePuzzle = MutableStateFlow<ActivePuzzleState?>(null)
    val activePuzzle: StateFlow<ActivePuzzleState?> = _activePuzzle.asStateFlow()

    private val _snackbarMessage = MutableStateFlow<String?>(null)
    val snackbarMessage: StateFlow<String?> = _snackbarMessage.asStateFlow()

    private val _loadingRewardAdPlacement = MutableStateFlow<RewardAdPlacement?>(null)
    val loadingRewardAdPlacement: StateFlow<RewardAdPlacement?> = _loadingRewardAdPlacement.asStateFlow()

    private val _dailyCheckInState = MutableStateFlow(buildInitialCheckInState())
    val dailyCheckInState: StateFlow<DailyCheckInUiState> = _dailyCheckInState.asStateFlow()

    val dashboardState: StateFlow<DashboardUiState> = combine(
        repository.observeUserProfile(),
        repository.observeSolvedLevels()
    ) { profile, solvedRecords ->
        val resolvedProfile = profile ?: UserProfile()
        val solvedIds = solvedRecords.map { it.levelId }.toSet()
        val todayStr = todayProvider()
        val dailyDocId = "daily_" + todayStr.replace("-", "_")
        val isDailyDone = resolvedProfile.lastDailyDate == todayStr || solvedIds.contains(dailyDocId)
        val nextUnsolved = RiddleBank.levels.firstOrNull { !solvedIds.contains(it.id) }
            ?: RiddleBank.levels.first()

        DashboardUiState.Success(
            profile = resolvedProfile,
            solvedRecords = solvedRecords.sortedByDescending { it.updatedAtMillis },
            solvedIds = solvedIds,
            dailyChallenge = RiddleBank.getDailyChallenge(),
            isDailyCompleted = isDailyDone,
            nextUnsolvedLevel = nextUnsolved
        ) as DashboardUiState
    }.catch { error ->
        if (error is CancellationException) throw error
        Log.w(TAG, "Error observing game progress", error)
        emit(DashboardUiState.Error(error.message ?: "Unable to load saved progress."))
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000L),
        initialValue = DashboardUiState.Loading
    )

    init {
        viewModelScope.launch {
            repository.ensureUserProfile().onFailure { error ->
                Log.w(TAG, "Profile initialization failed", error)
            }
            checkDailyCheckInInternal()
        }
    }

    private fun buildInitialCheckInState(): DailyCheckInUiState {
        val prefs = appPreferences ?: return DailyCheckInUiState()
        val lastDate = prefs.getLastDailyCheckInDate()
        val today = todayProvider()
        return DailyCheckInUiState(
            claimedToday = lastDate == today,
            streakDays = prefs.getDailyCheckInStreak(),
            rewardCoins = GameProgressRepository.DAILY_CHECK_IN_COINS,
            lastClaimedDate = lastDate
        )
    }

    fun checkDailyCheckIn() {
        viewModelScope.launch {
            checkDailyCheckInInternal()
        }
    }

    private suspend fun checkDailyCheckInInternal() {
        checkInMutex.withLock {
            val prefs = appPreferences ?: return@withLock
            val today = todayProvider()
            val yesterday = yesterdayProvider()
            val lastDate = prefs.getLastDailyCheckInDate()

            if (lastDate == today) {
                _dailyCheckInState.value = DailyCheckInUiState(
                    claimedToday = true,
                    streakDays = prefs.getDailyCheckInStreak().coerceAtLeast(1),
                    rewardCoins = GameProgressRepository.DAILY_CHECK_IN_COINS,
                    lastClaimedDate = today
                )
                return@withLock
            }

            val previousStreak = prefs.getDailyCheckInStreak()
            val nextStreak = if (lastDate == yesterday) {
                (previousStreak + 1).coerceAtLeast(1)
            } else {
                1
            }

            repository.grantDailyCheckInCoins(GameProgressRepository.DAILY_CHECK_IN_COINS)
                .onSuccess {
                    prefs.setLastDailyCheckInDate(today)
                    prefs.setDailyCheckInStreak(nextStreak)
                    _dailyCheckInState.value = DailyCheckInUiState(
                        claimedToday = true,
                        streakDays = nextStreak,
                        rewardCoins = GameProgressRepository.DAILY_CHECK_IN_COINS,
                        lastClaimedDate = today
                    )
                    _snackbarMessage.value =
                        "Daily Check-In! +${GameProgressRepository.DAILY_CHECK_IN_COINS} free coins added (Day $nextStreak)"
                }
                .onFailure { error ->
                    Log.w(TAG, "Daily check-in reward failed", error)
                }
        }
    }

    fun consumeSnackbar() {
        _snackbarMessage.value = null
    }

    fun startLevel(levelId: String, isDaily: Boolean = false) {
        val level = if (isDaily) {
            RiddleBank.getDailyChallenge()
        } else {
            RiddleBank.findLevelById(levelId) ?: RiddleBank.levels.first()
        }
        val docId = if (isDaily) RiddleBank.dailyDocIdForToday() else level.id

        val answerChars = level.answer.uppercase().filter { it.isLetter() }
        val decoyChars = level.decoyLetters.uppercase().filter { it.isLetter() }
        val allChars = (answerChars + decoyChars).toList().shuffled()
        val tiles = allChars.mapIndexed { idx, ch -> LetterTile(id = idx, char = ch) }
        val slots = List(answerChars.length) { null }

        _loadingRewardAdPlacement.value = null
        _activePuzzle.value = ActivePuzzleState(
            level = level,
            levelDocId = docId,
            isDailyChallenge = isDaily,
            availableTiles = tiles,
            placedTileIds = slots
        )
    }

    fun closePuzzle() {
        _loadingRewardAdPlacement.value = null
        _activePuzzle.value = null
    }

    fun dismissSolvedModal() {
        _activePuzzle.update { it?.copy(solvedModal = null) }
    }

    fun launchInAppReviewIfReady(activity: Activity?, onFinished: () -> Unit) {
        val coordinator = inAppReviewCoordinator
        if (coordinator == null) {
            onFinished()
        } else {
            coordinator.launchIfReady(activity, onFinished)
        }
    }

    fun onTapAvailableTile(tileId: Int) {
        val current = _activePuzzle.value ?: return
        if (current.isCompleting || current.solvedModal != null) return
        if (current.placedTileIds.contains(tileId)) return

        val firstEmptySlot = current.placedTileIds.indexOfFirst { it == null }
        if (firstEmptySlot == -1) return

        val updatedSlots = current.placedTileIds.toMutableList()
        updatedSlots[firstEmptySlot] = tileId

        val nextState = current.copy(
            placedTileIds = updatedSlots,
            feedbackMessage = null
        )
        _activePuzzle.value = nextState

        if (updatedSlots.none { it == null }) {
            verifyWordAnswer(nextState)
        }
    }

    fun onTapPlacedSlot(slotIndex: Int) {
        val current = _activePuzzle.value ?: return
        if (current.isCompleting || current.solvedModal != null) return
        if (slotIndex in current.lockedIndices) return
        if (slotIndex !in current.placedTileIds.indices) return
        if (current.placedTileIds[slotIndex] == null) return

        val updatedSlots = current.placedTileIds.toMutableList()
        updatedSlots[slotIndex] = null
        _activePuzzle.value = current.copy(
            placedTileIds = updatedSlots,
            feedbackMessage = null
        )
    }

    fun onClearPlaced() {
        val current = _activePuzzle.value ?: return
        if (current.isCompleting || current.solvedModal != null) return
        val updatedSlots = current.placedTileIds.mapIndexed { idx, tileId ->
            if (idx in current.lockedIndices) tileId else null
        }
        _activePuzzle.value = current.copy(
            placedTileIds = updatedSlots,
            feedbackMessage = null
        )
    }

    fun onShuffleTiles() {
        val current = _activePuzzle.value ?: return
        if (current.isCompleting || current.solvedModal != null) return
        _activePuzzle.value = current.copy(
            availableTiles = current.availableTiles.shuffled()
        )
    }

    private fun verifyWordAnswer(state: ActivePuzzleState) {
        val tileMap = state.availableTiles.associateBy { it.id }
        val built = state.placedTileIds.mapNotNull { id -> id?.let { tileMap[it]?.char } }
            .joinToString("")
        val expected = state.level.answer.uppercase().filter { it.isLetter() }
        if (built == expected) {
            completeLevel(state, usedSkip = false)
        } else {
            _activePuzzle.update { cur ->
                cur?.copy(
                    attempts = cur.attempts + 1,
                    feedbackMessage = "Not quite right! Tap any letter to adjust or try a hint.",
                    shakeTrigger = cur.shakeTrigger + 1
                )
            }
        }
    }

    fun onSubmitQuizOption(option: String) {
        val current = _activePuzzle.value ?: return
        if (current.isCompleting || current.solvedModal != null) return
        if (option in current.eliminatedOptions) return

        if (option == current.level.answer) {
            completeLevel(current, usedSkip = false)
        } else {
            _activePuzzle.update { cur ->
                cur?.copy(
                    attempts = cur.attempts + 1,
                    eliminatedOptions = cur.eliminatedOptions + option,
                    feedbackMessage = "Tricked! Look closely at the wording and try another.",
                    shakeTrigger = cur.shakeTrigger + 1
                )
            }
        }
    }

    fun onTapInteractiveOption(option: InteractiveOption) {
        val current = _activePuzzle.value ?: return
        if (current.isCompleting || current.solvedModal != null) return
        val mechanic = current.level.interactiveMechanic ?: return

        when (mechanic) {
            InteractiveMechanic.TAP_SEQUENCE -> {
                if (option.id in current.sequenceCompletedIds) return
                val expectedRank = current.sequenceCompletedIds.size + 1
                if (option.sortRank == expectedRank) {
                    val updatedSeq = current.sequenceCompletedIds + option.id
                    val updatedState = current.copy(
                        sequenceCompletedIds = updatedSeq,
                        feedbackMessage = null
                    )
                    _activePuzzle.value = updatedState
                    if (updatedSeq.size == current.level.interactiveOptions.size) {
                        completeLevel(updatedState, usedSkip = false)
                    }
                } else {
                    _activePuzzle.update { cur ->
                        cur?.copy(
                            attempts = cur.attempts + 1,
                            sequenceCompletedIds = emptyList(),
                            feedbackMessage = "Wrong order! Resetting sequence—start with the smallest.",
                            shakeTrigger = cur.shakeTrigger + 1
                        )
                    }
                }
            }

            InteractiveMechanic.STROOP_COLOR,
            InteractiveMechanic.ODD_ONE_OUT,
            InteractiveMechanic.HIDDEN_WORD_TAP,
            InteractiveMechanic.LARGEST_VALUE_TRAP -> {
                if (option.isCorrectTarget) {
                    completeLevel(current, usedSkip = false)
                } else {
                    _activePuzzle.update { cur ->
                        cur?.copy(
                            attempts = cur.attempts + 1,
                            eliminatedOptions = cur.eliminatedOptions + option.id,
                            feedbackMessage = "That's a trap! Read the instruction carefully.",
                            shakeTrigger = cur.shakeTrigger + 1
                        )
                    }
                }
            }
        }
    }

    fun useRevealOrEliminateHint(activity: Activity? = null) {
        val current = _activePuzzle.value ?: return
        if (current.isCompleting || current.solvedModal != null || _loadingRewardAdPlacement.value != null) return
        if (!hasAvailableRevealStep(current)) return

        viewModelScope.launch {
            val profile = (dashboardState.value as? DashboardUiState.Success)?.profile
                ?: repository.getUserProfile().getOrNull()
                ?: return@launch

            if (profile.coins >= COST_REVEAL_LETTER) {
                executeRevealHint(current, earnedCoinsFromAd = 0L)
            } else if (rewardAdCoordinator != null && activity != null) {
                _loadingRewardAdPlacement.value = RewardAdPlacement.LETTER
                rewardAdCoordinator.showRewardedInterstitial(
                    activity = activity,
                    placement = RewardAdPlacement.LETTER
                ) { result ->
                    _loadingRewardAdPlacement.value = null
                    when (result) {
                        is RewardAdResult.RewardEarned -> {
                            val latest = _activePuzzle.value ?: return@showRewardedInterstitial
                            if (latest.solvedModal == null) {
                                viewModelScope.launch {
                                    executeRevealHint(latest, earnedCoinsFromAd = result.coins)
                                }
                            }
                        }

                        RewardAdResult.DismissedWithoutReward -> {
                            _snackbarMessage.value = "Watch the full ad to earn coins and reveal a letter."
                        }

                        is RewardAdResult.Failed -> {
                            _snackbarMessage.value = result.message
                        }
                    }
                }
            } else {
                _snackbarMessage.value = "Need $COST_REVEAL_LETTER coins! Solve a daily or classic riddle to earn more."
            }
        }
    }

    private fun hasAvailableRevealStep(current: ActivePuzzleState): Boolean {
        return when (current.level.type) {
            PuzzleType.WORD_RIDDLE -> {
                val expected = current.level.answer.uppercase().filter { it.isLetter() }
                val tileMap = current.availableTiles.associateBy { it.id }
                val targetIndex = expected.indices.firstOrNull { idx ->
                    if (idx in current.lockedIndices) return@firstOrNull false
                    val placedId = current.placedTileIds.getOrNull(idx)
                    placedId == null || tileMap[placedId]?.char != expected[idx]
                }
                if (targetIndex == null) {
                    verifyWordAnswer(current)
                    false
                } else {
                    true
                }
            }

            PuzzleType.TRICKY_QUIZ -> current.level.options.any {
                it != current.level.answer && it !in current.eliminatedOptions
            }

            PuzzleType.BRAIN_INTERACTIVE -> {
                if (current.level.interactiveMechanic == InteractiveMechanic.TAP_SEQUENCE) {
                    val nextRank = current.sequenceCompletedIds.size + 1
                    current.level.interactiveOptions.any { it.sortRank == nextRank }
                } else {
                    current.level.interactiveOptions.any {
                        !it.isCorrectTarget && it.id !in current.eliminatedOptions
                    }
                }
            }
        }
    }

    private suspend fun executeRevealHint(
        current: ActivePuzzleState,
        earnedCoinsFromAd: Long
    ) {
        suspend fun applyCoinChange(): Result<Long?> {
            return if (earnedCoinsFromAd > 0L) {
                repository.grantAdCoinsAndSpendForHint(
                    earnedCoins = earnedCoinsFromAd,
                    hintCost = COST_REVEAL_LETTER
                )
            } else {
                repository.spendCoinsForHint(COST_REVEAL_LETTER).map { null }
            }
        }

        fun formatAdRewardNote(actionMsg: String, remainingBalance: Long?): String {
            return if (earnedCoinsFromAd > 0L && remainingBalance != null) {
                "$actionMsg (+$earnedCoinsFromAd ad coins earned, $remainingBalance saved)"
            } else {
                actionMsg
            }
        }

        when (current.level.type) {
            PuzzleType.WORD_RIDDLE -> {
                val expected = current.level.answer.uppercase().filter { it.isLetter() }
                val tileMap = current.availableTiles.associateBy { it.id }
                val targetIndex = expected.indices.firstOrNull { idx ->
                    if (idx in current.lockedIndices) return@firstOrNull false
                    val placedId = current.placedTileIds.getOrNull(idx)
                    placedId == null || tileMap[placedId]?.char != expected[idx]
                }
                if (targetIndex == null) {
                    verifyWordAnswer(current)
                    return
                }

                val neededChar = expected[targetIndex]
                val usedByLocked = current.lockedIndices.mapNotNull { current.placedTileIds[it] }.toSet()
                val matchingTile = current.availableTiles.firstOrNull { tile ->
                    tile.char == neededChar &&
                        tile.id !in usedByLocked &&
                        !current.placedTileIds.contains(tile.id)
                } ?: current.availableTiles.firstOrNull { tile ->
                    tile.char == neededChar && tile.id !in usedByLocked
                } ?: return

                applyCoinChange().onSuccess { remaining ->
                    _activePuzzle.update { latest ->
                        if (latest == null) return@update null
                        val updatedSlots = latest.placedTileIds.toMutableList()
                        for (i in updatedSlots.indices) {
                            if (updatedSlots[i] == matchingTile.id && i !in latest.lockedIndices) {
                                updatedSlots[i] = null
                            }
                        }
                        updatedSlots[targetIndex] = matchingTile.id
                        val updated = latest.copy(
                            placedTileIds = updatedSlots,
                            lockedIndices = latest.lockedIndices + targetIndex,
                            hintsUsedOnLevel = latest.hintsUsedOnLevel + 1,
                            feedbackMessage = formatAdRewardNote("Letter '$neededChar' revealed!", remaining)
                        )
                        if (updated.placedTileIds.none { it == null }) {
                            val built = updated.placedTileIds.mapNotNull { id -> id?.let { tileMap[it]?.char } }.joinToString("")
                            if (built == expected) {
                                completeLevel(updated, usedSkip = false)
                            }
                        }
                        updated
                    }
                }.onFailure { err ->
                    _snackbarMessage.value = err.message ?: "Could not spend coins."
                }
            }

            PuzzleType.TRICKY_QUIZ -> {
                val wrongRemaining = current.level.options.filter {
                    it != current.level.answer && it !in current.eliminatedOptions
                }
                if (wrongRemaining.isEmpty()) return
                val toEliminate = wrongRemaining.shuffled().take(1).toSet()
                applyCoinChange().onSuccess { remaining ->
                    _activePuzzle.update { latest ->
                        latest?.copy(
                            eliminatedOptions = latest.eliminatedOptions + toEliminate,
                            hintsUsedOnLevel = latest.hintsUsedOnLevel + 1,
                            feedbackMessage = formatAdRewardNote("Eliminated one wrong trap!", remaining)
                        )
                    }
                }.onFailure { err ->
                    _snackbarMessage.value = err.message ?: "Could not spend coins."
                }
            }

            PuzzleType.BRAIN_INTERACTIVE -> {
                val mechanic = current.level.interactiveMechanic
                if (mechanic == InteractiveMechanic.TAP_SEQUENCE) {
                    val nextRank = current.sequenceCompletedIds.size + 1
                    val nextItem = current.level.interactiveOptions.firstOrNull { it.sortRank == nextRank } ?: return
                    applyCoinChange().onSuccess { remaining ->
                        _activePuzzle.update { latest ->
                            if (latest == null) return@update null
                            val updatedSeq = latest.sequenceCompletedIds + nextItem.id
                            val updated = latest.copy(
                                sequenceCompletedIds = updatedSeq,
                                hintsUsedOnLevel = latest.hintsUsedOnLevel + 1,
                                feedbackMessage = formatAdRewardNote("Next step '${nextItem.label}' selected!", remaining)
                            )
                            if (updatedSeq.size == latest.level.interactiveOptions.size) {
                                completeLevel(updated, usedSkip = false)
                            }
                            updated
                        }
                    }.onFailure { err ->
                        _snackbarMessage.value = err.message ?: "Could not spend coins."
                    }
                } else {
                    val wrongRemaining = current.level.interactiveOptions.filter {
                        !it.isCorrectTarget && it.id !in current.eliminatedOptions
                    }
                    if (wrongRemaining.isEmpty()) return
                    val toEliminate = wrongRemaining.first().id
                    applyCoinChange().onSuccess { remaining ->
                        _activePuzzle.update { latest ->
                            latest?.copy(
                                eliminatedOptions = latest.eliminatedOptions + toEliminate,
                                hintsUsedOnLevel = latest.hintsUsedOnLevel + 1,
                                feedbackMessage = formatAdRewardNote("Removed one decoy option!", remaining)
                            )
                        }
                    }.onFailure { err ->
                        _snackbarMessage.value = err.message ?: "Could not spend coins."
                    }
                }
            }
        }
    }

    fun useClueHint(activity: Activity? = null) {
        val current = _activePuzzle.value ?: return
        if (current.isCompleting || current.solvedModal != null || current.clueRevealed || _loadingRewardAdPlacement.value != null) return

        viewModelScope.launch {
            val profile = (dashboardState.value as? DashboardUiState.Success)?.profile
                ?: repository.getUserProfile().getOrNull()
                ?: return@launch

            if (profile.coins >= COST_CLUE) {
                executeClueHint(earnedCoinsFromAd = 0L)
            } else if (rewardAdCoordinator != null && activity != null) {
                _loadingRewardAdPlacement.value = RewardAdPlacement.CLUE
                rewardAdCoordinator.showRewardedInterstitial(
                    activity = activity,
                    placement = RewardAdPlacement.CLUE
                ) { result ->
                    _loadingRewardAdPlacement.value = null
                    when (result) {
                        is RewardAdResult.RewardEarned -> {
                            val latest = _activePuzzle.value ?: return@showRewardedInterstitial
                            if (latest.solvedModal == null && !latest.clueRevealed) {
                                viewModelScope.launch {
                                    executeClueHint(earnedCoinsFromAd = result.coins)
                                }
                            }
                        }

                        RewardAdResult.DismissedWithoutReward -> {
                            _snackbarMessage.value = "Watch the full ad to earn coins and unlock the clue."
                        }

                        is RewardAdResult.Failed -> {
                            _snackbarMessage.value = result.message
                        }
                    }
                }
            } else {
                _snackbarMessage.value = "Need $COST_CLUE coins for a clue!"
            }
        }
    }

    private suspend fun executeClueHint(earnedCoinsFromAd: Long) {
        val coinResult: Result<Long?> = if (earnedCoinsFromAd > 0L) {
            repository.grantAdCoinsAndSpendForHint(
                earnedCoins = earnedCoinsFromAd,
                hintCost = COST_CLUE
            )
        } else {
            repository.spendCoinsForHint(COST_CLUE).map { null }
        }

        coinResult.onSuccess { remaining ->
            val note = if (earnedCoinsFromAd > 0L && remaining != null) {
                "Clue unlocked! (+$earnedCoinsFromAd ad coins earned, $remaining saved)"
            } else {
                null
            }
            _activePuzzle.update { latest ->
                latest?.copy(
                    clueRevealed = true,
                    hintsUsedOnLevel = latest.hintsUsedOnLevel + 1,
                    feedbackMessage = note ?: latest.feedbackMessage
                )
            }
        }.onFailure { err ->
            _snackbarMessage.value = err.message ?: "Could not unlock clue."
        }
    }

    fun useSkipLevel(activity: Activity? = null) {
        val current = _activePuzzle.value ?: return
        if (current.isCompleting || current.solvedModal != null || _loadingRewardAdPlacement.value != null) return

        viewModelScope.launch {
            val profile = (dashboardState.value as? DashboardUiState.Success)?.profile
                ?: repository.getUserProfile().getOrNull()
                ?: return@launch

            if (profile.coins >= COST_SKIP) {
                executeSolveHint(current, earnedCoinsFromAd = 0L)
            } else if (rewardAdCoordinator != null && activity != null) {
                _loadingRewardAdPlacement.value = RewardAdPlacement.SOLVE
                rewardAdCoordinator.showRewardedInterstitial(
                    activity = activity,
                    placement = RewardAdPlacement.SOLVE
                ) { result ->
                    _loadingRewardAdPlacement.value = null
                    when (result) {
                        is RewardAdResult.RewardEarned -> {
                            val latest = _activePuzzle.value ?: return@showRewardedInterstitial
                            if (latest.solvedModal == null) {
                                viewModelScope.launch {
                                    executeSolveHint(latest, earnedCoinsFromAd = result.coins)
                                }
                            }
                        }

                        RewardAdResult.DismissedWithoutReward -> {
                            _snackbarMessage.value = "Watch the full ad to earn coins and solve the level."
                        }

                        is RewardAdResult.Failed -> {
                            _snackbarMessage.value = result.message
                        }
                    }
                }
            } else {
                _snackbarMessage.value = "Need $COST_SKIP coins to solve and reveal the answer!"
            }
        }
    }

    private suspend fun executeSolveHint(
        current: ActivePuzzleState,
        earnedCoinsFromAd: Long
    ) {
        val coinResult: Result<Long?> = if (earnedCoinsFromAd > 0L) {
            repository.grantAdCoinsAndSpendForHint(
                earnedCoins = earnedCoinsFromAd,
                hintCost = COST_SKIP
            )
        } else {
            repository.spendCoinsForHint(COST_SKIP).map { null }
        }

        coinResult.onSuccess { remaining ->
            if (earnedCoinsFromAd > 0L && remaining != null) {
                _snackbarMessage.value = "+$earnedCoinsFromAd ad coins earned, $remaining saved"
            }
            completeLevel(
                current.copy(hintsUsedOnLevel = current.hintsUsedOnLevel + 1),
                usedSkip = true
            )
        }.onFailure { err ->
            _snackbarMessage.value = err.message ?: "Could not skip level."
        }
    }

    private fun completeLevel(state: ActivePuzzleState, usedSkip: Boolean) {
        if (state.isCompleting || state.solvedModal != null) return
        val latestSnapshot = _activePuzzle.value
        if (latestSnapshot != null && (latestSnapshot.isCompleting || latestSnapshot.solvedModal != null)) return
        _activePuzzle.update { it?.copy(isCompleting = true) }

        val currentList = RiddleBank.levels
        val nextId = if (state.isDailyChallenge) {
            null
        } else {
            val idx = currentList.indexOfFirst { it.id == state.level.id }
            if (idx >= 0 && idx + 1 < currentList.size) currentList[idx + 1].id else null
        }

        val wasAlreadySolved = (dashboardState.value as? DashboardUiState.Success)
            ?.solvedIds
            ?.contains(state.levelDocId) == true

        viewModelScope.launch {
            val result = repository.recordLevelSolvedOutcome(
                level = state.level,
                levelDocId = state.levelDocId,
                attempts = (state.attempts + 1).coerceAtLeast(1),
                hintsUsedOnLevel = state.hintsUsedOnLevel,
                usedSkip = usedSkip,
                isDailyChallenge = state.isDailyChallenge,
                todayDateStr = todayProvider(),
                yesterdayDateStr = yesterdayProvider()
            )
            val outcome = result.getOrElse {
                LevelSolveOutcome(
                    coinsEarned = if (usedSkip || wasAlreadySolved) 0 else state.level.rewardCoins,
                    iqGained = if (wasAlreadySolved) 0 else if (usedSkip) 1 else state.level.iqGain,
                    alreadySolved = wasAlreadySolved
                )
            }
            if (!outcome.alreadySolved && !usedSkip && result.isSuccess) {
                val solvedCount = repository.getUserProfile().getOrNull()?.solvedCount ?: 0L
                inAppReviewCoordinator?.prepareIfEligible(
                    solvedCount = solvedCount,
                    usedSkip = false
                )
            }
            _activePuzzle.update { cur ->
                cur?.copy(
                    isCompleting = false,
                    solvedModal = SolvedModalState(
                        level = state.level,
                        coinsEarned = outcome.coinsEarned,
                        iqGained = outcome.iqGained,
                        usedSkip = usedSkip,
                        alreadySolved = outcome.alreadySolved,
                        nextLevelId = nextId
                    )
                )
            }
        }
    }

    fun setThemeMode(mode: ThemeMode) {
        _themeMode.value = mode
        appPreferences?.setThemeMode(mode)
    }

    fun toggleLightDarkTheme(isCurrentlyDark: Boolean) {
        val next = if (isCurrentlyDark) ThemeMode.LIGHT else ThemeMode.DARK
        setThemeMode(next)
    }

    fun setLargeRiddleText(enabled: Boolean) {
        _largeRiddleText.value = enabled
        appPreferences?.setLargeRiddleText(enabled)
    }

    fun toggleHaptics(enabled: Boolean) {
        viewModelScope.launch {
            repository.setHapticsEnabled(enabled).onFailure { err ->
                _snackbarMessage.value = err.message ?: "Could not save setting."
            }
        }
    }

    fun updateDisplayName(name: String) {
        viewModelScope.launch {
            repository.updateDisplayName(name).onSuccess {
                _snackbarMessage.value = "Player name updated!"
            }.onFailure { err ->
                _snackbarMessage.value = err.message ?: "Could not update name."
            }
        }
    }

    fun resetAllProgress(onDone: () -> Unit) {
        viewModelScope.launch {
            repository.resetProgress().onSuccess {
                _activePuzzle.value = null
                _snackbarMessage.value = "Progress reset. Fresh 150 coins ready!"
                onDone()
            }.onFailure { err ->
                _snackbarMessage.value = err.message ?: "Failed to reset progress."
            }
        }
    }

    companion object {
        private const val TAG = "GameViewModel"
        const val COST_REVEAL_LETTER = 15
        const val COST_CLUE = 25
        const val COST_SKIP = 50
    }
}
