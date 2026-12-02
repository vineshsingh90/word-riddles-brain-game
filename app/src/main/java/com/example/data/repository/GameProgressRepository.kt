package com.example.data.repository

import android.content.Context
import com.example.data.local.GameDao
import com.example.data.local.GameDatabase
import com.example.model.RiddleLevel
import com.example.model.SolvedLevelRecord
import com.example.model.UserProfile
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

data class LevelSolveOutcome(
    val coinsEarned: Int,
    val iqGained: Int,
    val alreadySolved: Boolean
)

class GameProgressRepository(private val dao: GameDao) {

    private val solveMutex = Mutex()

    constructor(context: Context) : this(
        GameDatabase.getInstance(context.applicationContext).gameDao()
    )

    fun observeUserProfile(): Flow<UserProfile?> = dao.observeUserProfile()

    fun observeSolvedLevels(): Flow<List<SolvedLevelRecord>> = dao.observeSolvedLevels()

    suspend fun ensureUserProfile(): Result<UserProfile> = runCatching {
        val existing = dao.getUserProfile()
        if (existing != null) return@runCatching existing
        val now = System.currentTimeMillis()
        val initial = UserProfile(
            id = UserProfile.DEFAULT_PROFILE_ID,
            displayName = "Puzzle Master",
            coins = INITIAL_COINS,
            iqScore = INITIAL_IQ,
            createdAtMillis = now,
            updatedAtMillis = now
        )
        dao.upsertUserProfile(initial)
        initial
    }

    suspend fun getUserProfile(): Result<UserProfile?> = runCatching {
        dao.getUserProfile()
    }

    suspend fun recordLevelSolved(
        level: RiddleLevel,
        levelDocId: String = level.id,
        attempts: Int,
        hintsUsedOnLevel: Int,
        usedSkip: Boolean,
        isDailyChallenge: Boolean,
        todayDateStr: String,
        yesterdayDateStr: String
    ): Result<Int> = recordLevelSolvedOutcome(
        level = level,
        levelDocId = levelDocId,
        attempts = attempts,
        hintsUsedOnLevel = hintsUsedOnLevel,
        usedSkip = usedSkip,
        isDailyChallenge = isDailyChallenge,
        todayDateStr = todayDateStr,
        yesterdayDateStr = yesterdayDateStr
    ).map { it.coinsEarned }

    suspend fun recordLevelSolvedOutcome(
        level: RiddleLevel,
        levelDocId: String = level.id,
        attempts: Int,
        hintsUsedOnLevel: Int,
        usedSkip: Boolean,
        isDailyChallenge: Boolean,
        todayDateStr: String,
        yesterdayDateStr: String
    ): Result<LevelSolveOutcome> = solveMutex.withLock {
        runCatching {
            val now = System.currentTimeMillis()
            val profile = dao.getUserProfile() ?: ensureUserProfile().getOrThrow()
            val existingLevel = dao.getSolvedLevel(levelDocId)
            val dailyAlreadyClaimedToday = isDailyChallenge && profile.lastDailyDate == todayDateStr

            if (existingLevel != null || dailyAlreadyClaimedToday) {
                if (existingLevel != null) {
                    dao.upsertSolvedLevel(
                        existingLevel.copy(
                            attempts = (existingLevel.attempts + attempts.coerceAtLeast(1)).coerceAtMost(1000L),
                            updatedAtMillis = now
                        )
                    )
                } else {
                    dao.upsertSolvedLevel(
                        SolvedLevelRecord(
                            levelId = levelDocId,
                            levelTitle = level.title.take(80),
                            category = level.chapter.title.take(40),
                            attempts = attempts.coerceIn(1, 1000).toLong(),
                            hintsUsed = hintsUsedOnLevel.coerceIn(0, 100).toLong(),
                            coinsEarned = 0L,
                            solvedWithSkip = usedSkip,
                            createdAtMillis = now,
                            updatedAtMillis = now
                        )
                    )
                }
                return@runCatching LevelSolveOutcome(
                    coinsEarned = 0,
                    iqGained = 0,
                    alreadySolved = true
                )
            }

            val earnedCoins = if (usedSkip) 0 else level.rewardCoins
            val iqGain = if (usedSkip) 1 else level.iqGain

            val newStreak = if (isDailyChallenge && profile.lastDailyDate != todayDateStr) {
                if (profile.lastDailyDate == yesterdayDateStr) profile.streakCount + 1L else 1L
            } else {
                profile.streakCount
            }
            val newLastDaily = if (isDailyChallenge) todayDateStr else profile.lastDailyDate

            val record = SolvedLevelRecord(
                levelId = levelDocId,
                levelTitle = level.title.take(80),
                category = level.chapter.title.take(40),
                attempts = attempts.coerceIn(1, 1000).toLong(),
                hintsUsed = hintsUsedOnLevel.coerceIn(0, 100).toLong(),
                coinsEarned = earnedCoins.coerceIn(0, 500).toLong(),
                solvedWithSkip = usedSkip,
                createdAtMillis = now,
                updatedAtMillis = now
            )

            val updatedProfile = profile.copy(
                coins = (profile.coins + earnedCoins).coerceAtMost(1_000_000L),
                iqScore = (profile.iqScore + iqGain).coerceAtMost(500L),
                solvedCount = (profile.solvedCount + 1L).coerceAtMost(10_000L),
                streakCount = newStreak.coerceAtMost(10_000L),
                lastDailyDate = newLastDaily.take(16),
                updatedAtMillis = now
            )

            dao.recordSolveAndUpdateProfile(record, updatedProfile)
            LevelSolveOutcome(
                coinsEarned = earnedCoins,
                iqGained = iqGain,
                alreadySolved = false
            )
        }
    }

    suspend fun spendCoinsForHint(cost: Int): Result<Unit> = runCatching {
        val profile = dao.getUserProfile() ?: ensureUserProfile().getOrThrow()
        if (profile.coins < cost) {
            throw IllegalStateException("Not enough coins for this hint.")
        }
        dao.updateUserProfile(
            profile.copy(
                coins = (profile.coins - cost).coerceAtLeast(0L),
                hintsUsed = (profile.hintsUsed + 1L).coerceAtMost(100_000L),
                updatedAtMillis = System.currentTimeMillis()
            )
        )
    }

    suspend fun grantAdCoinsAndSpendForHint(
        earnedCoins: Long,
        hintCost: Int
    ): Result<Long> = runCatching {
        val profile = dao.getUserProfile() ?: ensureUserProfile().getOrThrow()
        val credited = (profile.coins + earnedCoins.coerceAtLeast(0L)).coerceAtMost(1_000_000L)
        if (credited < hintCost) {
            throw IllegalStateException("Not enough coins earned for this hint.")
        }
        val remainingCoins = (credited - hintCost).coerceAtLeast(0L)
        dao.updateUserProfile(
            profile.copy(
                coins = remainingCoins,
                hintsUsed = (profile.hintsUsed + 1L).coerceAtMost(100_000L),
                updatedAtMillis = System.currentTimeMillis()
            )
        )
        remainingCoins
    }

    suspend fun grantDailyCheckInCoins(amount: Long = DAILY_CHECK_IN_COINS): Result<Long> = runCatching {
        val safeAmount = amount.coerceAtLeast(0L)
        val profile = dao.getUserProfile() ?: ensureUserProfile().getOrThrow()
        val updatedCoins = (profile.coins + safeAmount).coerceAtMost(1_000_000L)
        dao.updateUserProfile(
            profile.copy(
                coins = updatedCoins,
                updatedAtMillis = System.currentTimeMillis()
            )
        )
        updatedCoins
    }

    suspend fun setHapticsEnabled(enabled: Boolean): Result<Unit> = runCatching {
        val profile = dao.getUserProfile() ?: ensureUserProfile().getOrThrow()
        dao.updateUserProfile(
            profile.copy(
                hapticsEnabled = enabled,
                updatedAtMillis = System.currentTimeMillis()
            )
        )
    }

    suspend fun updateDisplayName(name: String): Result<Unit> = runCatching {
        val safeName = name.trim().ifEmpty { "Puzzle Master" }.take(60)
        val profile = dao.getUserProfile() ?: ensureUserProfile().getOrThrow()
        dao.updateUserProfile(
            profile.copy(
                displayName = safeName,
                updatedAtMillis = System.currentTimeMillis()
            )
        )
    }

    suspend fun resetProgress(): Result<Unit> = runCatching {
        val current = dao.getUserProfile()
        val now = System.currentTimeMillis()
        val freshProfile = UserProfile(
            id = UserProfile.DEFAULT_PROFILE_ID,
            displayName = current?.displayName ?: "Puzzle Master",
            coins = INITIAL_COINS,
            iqScore = INITIAL_IQ,
            streakCount = 0L,
            lastDailyDate = "",
            solvedCount = 0L,
            hintsUsed = 0L,
            hapticsEnabled = current?.hapticsEnabled ?: true,
            createdAtMillis = current?.createdAtMillis ?: now,
            updatedAtMillis = now
        )
        dao.resetAll(freshProfile)
    }

    companion object {
        const val INITIAL_COINS = 150L
        const val INITIAL_IQ = 100L
        const val DAILY_CHECK_IN_COINS = 10L
    }
}
