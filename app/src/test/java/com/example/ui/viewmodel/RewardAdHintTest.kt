package com.example.ui.viewmodel

import android.app.Activity
import android.content.Context
import android.os.Looper
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.RiddleBank
import com.example.data.ads.AdMobRewardAdCoordinator
import com.example.data.ads.RewardAdCoordinator
import com.example.data.ads.RewardAdPlacement
import com.example.data.ads.RewardAdResult
import com.example.data.local.GameDatabase
import com.example.data.repository.GameProgressRepository
import com.example.model.PuzzleType
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class RewardAdHintTest {

    private lateinit var context: Context
    private lateinit var db: GameDatabase
    private lateinit var repository: GameProgressRepository
    private lateinit var activity: Activity

    @Before
    fun setUp() {
        context = ApplicationProvider.getApplicationContext()
        db = Room.inMemoryDatabaseBuilder(context, GameDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        repository = GameProgressRepository(db.gameDao())
        activity = Robolectric.buildActivity(Activity::class.java).create().get()
    }

    @After
    fun tearDown() {
        db.close()
    }

    @Test
    fun adMobConstants_matchUserProvidedIds() {
        assertEquals("ca-app-pub-3589010522720933~5225441248", AdMobRewardAdCoordinator.ADMOB_APP_ID)
        assertEquals("ca-app-pub-3589010522720933/7625655135", AdMobRewardAdCoordinator.REWARDED_INTERSTITIAL_AD_UNIT_ID)
        assertEquals("ca-app-pub-3589010522720933/9780918870", AdMobRewardAdCoordinator.CLUE_AD_UNIT_ID)
        assertEquals("ca-app-pub-3589010522720933/4866348596", AdMobRewardAdCoordinator.SOLVE_AD_UNIT_ID)
        assertEquals("ca-app-pub-3589010522720933/7625655135", RewardAdPlacement.LETTER.adUnitId)
        assertEquals("ca-app-pub-3589010522720933/9780918870", RewardAdPlacement.CLUE.adUnitId)
        assertEquals("ca-app-pub-3589010522720933/4866348596", RewardAdPlacement.SOLVE.adUnitId)
    }

    @Test
    fun repository_grantAdCoinsAndSpendForHint_savesExtraCoinsAndUpdatesHintsUsed() = runBlocking {
        val initial = repository.ensureUserProfile().getOrThrow()

        // Set 0 coins -> earn 30 -> spend 15 -> 15 saved
        db.gameDao().updateUserProfile(initial.copy(coins = 0L, hintsUsed = 0L))
        val remainingFromZero = repository.grantAdCoinsAndSpendForHint(
            earnedCoins = 30L,
            hintCost = GameViewModel.COST_REVEAL_LETTER
        ).getOrThrow()
        assertEquals(15L, remainingFromZero)
        val afterZero = repository.getUserProfile().getOrThrow()!!
        assertEquals(15L, afterZero.coins)
        assertEquals(1L, afterZero.hintsUsed)

        // Set 10 coins -> earn 30 -> spend 15 -> 25 saved
        db.gameDao().updateUserProfile(afterZero.copy(coins = 10L))
        val remainingFromTen = repository.grantAdCoinsAndSpendForHint(
            earnedCoins = 30L,
            hintCost = GameViewModel.COST_REVEAL_LETTER
        ).getOrThrow()
        assertEquals(25L, remainingFromTen)
        val afterTen = repository.getUserProfile().getOrThrow()!!
        assertEquals(25L, afterTen.coins)
        assertEquals(2L, afterTen.hintsUsed)

        // Insufficient combined coins fails and leaves balance untouched
        db.gameDao().updateUserProfile(afterTen.copy(coins = 2L))
        val failure = repository.grantAdCoinsAndSpendForHint(
            earnedCoins = 5L,
            hintCost = GameViewModel.COST_REVEAL_LETTER
        )
        assertTrue(failure.isFailure)
        assertEquals(2L, repository.getUserProfile().getOrThrow()!!.coins)
    }

    @Test
    fun useRevealHint_whenEnoughCoins_spendsCoinsDirectlyWithoutShowingAd() = runBlocking {
        val profile = repository.ensureUserProfile().getOrThrow()
        db.gameDao().updateUserProfile(profile.copy(coins = 20L))

        val fakeAd = FakeRewardAdCoordinator(RewardAdResult.RewardEarned(30L))
        val viewModel = GameViewModel(
            repository = repository,
            rewardAdCoordinator = fakeAd
        )
        val wordLevel = RiddleBank.levels.first { it.type == PuzzleType.WORD_RIDDLE && it.answer.length >= 4 }
        viewModel.startLevel(wordLevel.id)

        viewModel.useRevealOrEliminateHint(activity)
        waitUntil { (viewModel.activePuzzle.value?.lockedIndices?.size ?: 0) == 1 }

        assertEquals(0, fakeAd.showCount)
        assertEquals(5L, repository.getUserProfile().getOrThrow()!!.coins)
        assertEquals(1, viewModel.activePuzzle.value!!.lockedIndices.size)
    }

    @Test
    fun useRevealHint_whenInsufficientCoins_showsAd_spends15_savesExtraCoinsForNextHint() = runBlocking {
        val profile = repository.ensureUserProfile().getOrThrow()
        db.gameDao().updateUserProfile(profile.copy(coins = 5L))

        val fakeAd = FakeRewardAdCoordinator(RewardAdResult.RewardEarned(30L))
        val viewModel = GameViewModel(
            repository = repository,
            rewardAdCoordinator = fakeAd
        )
        val wordLevel = RiddleBank.levels.first { it.type == PuzzleType.WORD_RIDDLE && it.answer.length >= 4 }
        viewModel.startLevel(wordLevel.id)

        // First tap: coins = 5 (< 15) -> shows LETTER ad (+30) -> spends 15 -> 20 saved
        viewModel.useRevealOrEliminateHint(activity)
        waitUntil { (viewModel.activePuzzle.value?.lockedIndices?.size ?: 0) == 1 }

        assertEquals(1, fakeAd.showCount)
        assertEquals(listOf(RewardAdPlacement.LETTER), fakeAd.requestedPlacements)
        assertEquals(20L, repository.getUserProfile().getOrThrow()!!.coins)
        assertTrue(
            viewModel.activePuzzle.value!!.feedbackMessage?.contains("20 saved") == true
        )

        // Second tap: uses saved 20 coins directly without showing ad -> 5 coins remain
        viewModel.useRevealOrEliminateHint(activity)
        waitUntil { (viewModel.activePuzzle.value?.lockedIndices?.size ?: 0) == 2 }

        assertEquals(1, fakeAd.showCount)
        assertEquals(5L, repository.getUserProfile().getOrThrow()!!.coins)
    }

    @Test
    fun useRevealHint_whenAdDismissedOrFailed_preservesCoinsAndShowsMessage() = runBlocking {
        val profile = repository.ensureUserProfile().getOrThrow()
        db.gameDao().updateUserProfile(profile.copy(coins = 4L))

        val dismissedAd = FakeRewardAdCoordinator(RewardAdResult.DismissedWithoutReward)
        val viewModel = GameViewModel(
            repository = repository,
            rewardAdCoordinator = dismissedAd
        )
        val wordLevel = RiddleBank.levels.first { it.type == PuzzleType.WORD_RIDDLE && it.answer.length >= 4 }
        viewModel.startLevel(wordLevel.id)

        viewModel.useRevealOrEliminateHint(activity)
        waitUntil { viewModel.snackbarMessage.value != null }

        assertEquals(1, dismissedAd.showCount)
        assertEquals(4L, repository.getUserProfile().getOrThrow()!!.coins)
        assertTrue(viewModel.activePuzzle.value!!.lockedIndices.isEmpty())
        assertTrue(viewModel.snackbarMessage.value!!.contains("Watch the full ad"))
        viewModel.consumeSnackbar()

        dismissedAd.nextResult = RewardAdResult.Failed("Ad isn't ready right now.")
        viewModel.useRevealOrEliminateHint(activity)
        waitUntil { viewModel.snackbarMessage.value != null }

        assertEquals(2, dismissedAd.showCount)
        assertEquals(4L, repository.getUserProfile().getOrThrow()!!.coins)
        assertTrue(viewModel.activePuzzle.value!!.lockedIndices.isEmpty())
        assertEquals("Ad isn't ready right now.", viewModel.snackbarMessage.value)
    }

    @Test
    fun useClueHint_whenEnoughCoins_spends25WithoutAd_andWhenInsufficient_showsClueAdAndSavesExtraCoins() = runBlocking {
        val profile = repository.ensureUserProfile().getOrThrow()
        db.gameDao().updateUserProfile(profile.copy(coins = 30L))

        val fakeAd = FakeRewardAdCoordinator(RewardAdResult.RewardEarned(40L))
        val viewModel = GameViewModel(
            repository = repository,
            rewardAdCoordinator = fakeAd
        )
        val wordLevel = RiddleBank.levels.first { it.type == PuzzleType.WORD_RIDDLE }
        viewModel.startLevel(wordLevel.id)

        // Enough coins (30 >= 25) -> spends 25 directly without ad, leaving 5
        viewModel.useClueHint(activity)
        waitUntil { viewModel.activePuzzle.value?.clueRevealed == true }

        assertEquals(0, fakeAd.showCount)
        assertEquals(5L, repository.getUserProfile().getOrThrow()!!.coins)

        // Start a second level with 10 coins (< 25) -> shows CLUE ad (+40) -> spends 25 -> saves 25
        val secondLevel = RiddleBank.levels[1]
        db.gameDao().updateUserProfile(repository.getUserProfile().getOrThrow()!!.copy(coins = 10L))
        viewModel.startLevel(secondLevel.id)

        viewModel.useClueHint(activity)
        waitUntil { viewModel.activePuzzle.value?.clueRevealed == true }

        assertEquals(1, fakeAd.showCount)
        assertEquals(listOf(RewardAdPlacement.CLUE), fakeAd.requestedPlacements)
        assertEquals(25L, repository.getUserProfile().getOrThrow()!!.coins)
        assertTrue(viewModel.activePuzzle.value!!.feedbackMessage?.contains("25 saved") == true)

        // Saved 25 coins can now pay for a Letter hint (15 coins) without any ad
        viewModel.useRevealOrEliminateHint(activity)
        waitUntil { (viewModel.activePuzzle.value?.lockedIndices?.size ?: 0) == 1 }
        assertEquals(1, fakeAd.showCount)
        assertEquals(10L, repository.getUserProfile().getOrThrow()!!.coins)
    }

    @Test
    fun useClueHint_whenAdDismissedOrFailed_keepsClueLockedAndPreservesCoins() = runBlocking {
        val profile = repository.ensureUserProfile().getOrThrow()
        db.gameDao().updateUserProfile(profile.copy(coins = 8L))

        val fakeAd = FakeRewardAdCoordinator(RewardAdResult.DismissedWithoutReward)
        val viewModel = GameViewModel(
            repository = repository,
            rewardAdCoordinator = fakeAd
        )
        viewModel.startLevel(RiddleBank.levels.first().id)

        viewModel.useClueHint(activity)
        waitUntil { viewModel.snackbarMessage.value != null }

        assertEquals(1, fakeAd.showCount)
        assertEquals(listOf(RewardAdPlacement.CLUE), fakeAd.requestedPlacements)
        assertEquals(8L, repository.getUserProfile().getOrThrow()!!.coins)
        assertFalse(viewModel.activePuzzle.value!!.clueRevealed)
        assertTrue(viewModel.snackbarMessage.value!!.contains("unlock the clue"))
    }

    @Test
    fun useSkipLevel_whenEnoughCoins_spends50WithoutAd_andWhenInsufficient_showsSolveAdAndSavesExtraCoins() = runBlocking {
        val profile = repository.ensureUserProfile().getOrThrow()
        db.gameDao().updateUserProfile(profile.copy(coins = 55L))

        val fakeAd = FakeRewardAdCoordinator(RewardAdResult.RewardEarned(60L))
        val viewModel = GameViewModel(
            repository = repository,
            rewardAdCoordinator = fakeAd
        )
        viewModel.startLevel(RiddleBank.levels.first().id)

        // Enough coins (55 >= 50) -> solves level directly without ad, leaving 5
        viewModel.useSkipLevel(activity)
        waitUntil { viewModel.activePuzzle.value?.solvedModal != null }

        assertEquals(0, fakeAd.showCount)
        assertTrue(viewModel.activePuzzle.value!!.solvedModal!!.usedSkip)
        assertEquals(5L, repository.getUserProfile().getOrThrow()!!.coins)

        // Start second level with 20 coins (< 50) -> shows SOLVE ad (+60) -> spends 50 -> saves 30
        db.gameDao().updateUserProfile(repository.getUserProfile().getOrThrow()!!.copy(coins = 20L))
        viewModel.startLevel(RiddleBank.levels[1].id)

        viewModel.useSkipLevel(activity)
        waitUntil { viewModel.activePuzzle.value?.solvedModal != null }

        assertEquals(1, fakeAd.showCount)
        assertEquals(listOf(RewardAdPlacement.SOLVE), fakeAd.requestedPlacements)
        assertTrue(viewModel.activePuzzle.value!!.solvedModal!!.usedSkip)
        assertEquals(30L, repository.getUserProfile().getOrThrow()!!.coins)
        assertEquals("+60 ad coins earned, 30 saved", viewModel.snackbarMessage.value)
    }

    @Test
    fun useSkipLevel_whenAdDismissed_keepsPuzzleActiveAndPreservesCoins() = runBlocking {
        val profile = repository.ensureUserProfile().getOrThrow()
        db.gameDao().updateUserProfile(profile.copy(coins = 12L))

        val fakeAd = FakeRewardAdCoordinator(RewardAdResult.DismissedWithoutReward)
        val viewModel = GameViewModel(
            repository = repository,
            rewardAdCoordinator = fakeAd
        )
        viewModel.startLevel(RiddleBank.levels.first().id)

        viewModel.useSkipLevel(activity)
        waitUntil { viewModel.snackbarMessage.value != null }

        assertEquals(1, fakeAd.showCount)
        assertEquals(listOf(RewardAdPlacement.SOLVE), fakeAd.requestedPlacements)
        assertEquals(12L, repository.getUserProfile().getOrThrow()!!.coins)
        assertNull(viewModel.activePuzzle.value!!.solvedModal)
        assertTrue(viewModel.snackbarMessage.value!!.contains("solve the level"))
    }

    @Test
    fun solveLevel_whenAlreadySolved_rewardsZeroCoinsAndMarksModalAlreadySolved() = runBlocking {
        val profile = repository.ensureUserProfile().getOrThrow()
        db.gameDao().updateUserProfile(profile.copy(coins = 100L))

        val viewModel = GameViewModel(repository = repository)
        val quizLevel = RiddleBank.levels.first { it.type == PuzzleType.TRICKY_QUIZ }

        // First solve awards coins and IQ
        viewModel.startLevel(quizLevel.id)
        viewModel.onSubmitQuizOption(quizLevel.answer)
        waitUntil { viewModel.activePuzzle.value?.solvedModal != null }

        val firstModal = viewModel.activePuzzle.value!!.solvedModal!!
        assertFalse(firstModal.alreadySolved)
        assertEquals(quizLevel.rewardCoins, firstModal.coinsEarned)
        assertEquals(quizLevel.iqGain, firstModal.iqGained)
        assertEquals(100L + quizLevel.rewardCoins, repository.getUserProfile().getOrThrow()!!.coins)

        // Replaying the already solved level awards 0 coins and 0 IQ
        viewModel.dismissSolvedModal()
        viewModel.startLevel(quizLevel.id)
        viewModel.onSubmitQuizOption(quizLevel.answer)
        waitUntil { viewModel.activePuzzle.value?.solvedModal != null }

        val replayModal = viewModel.activePuzzle.value!!.solvedModal!!
        assertTrue(replayModal.alreadySolved)
        assertEquals(0, replayModal.coinsEarned)
        assertEquals(0, replayModal.iqGained)
        assertEquals(100L + quizLevel.rewardCoins, repository.getUserProfile().getOrThrow()!!.coins)
    }

    private suspend fun waitUntil(timeoutMs: Long = 3000L, predicate: () -> Boolean) {
        val deadline = System.currentTimeMillis() + timeoutMs
        while (!predicate() && System.currentTimeMillis() < deadline) {
            Shadows.shadowOf(Looper.getMainLooper()).idle()
            delay(20L)
        }
        Shadows.shadowOf(Looper.getMainLooper()).idle()
        assertTrue("Condition not met within ${timeoutMs}ms", predicate())
    }

    private class FakeRewardAdCoordinator(
        var nextResult: RewardAdResult
    ) : RewardAdCoordinator {
        var showCount = 0
        val requestedPlacements = mutableListOf<RewardAdPlacement>()

        override fun initializeAndPreload() = Unit

        override fun showRewardedInterstitial(
            activity: Activity?,
            placement: RewardAdPlacement,
            onResult: (RewardAdResult) -> Unit
        ) {
            showCount++
            requestedPlacements.add(placement)
            onResult(nextResult)
        }
    }
}
