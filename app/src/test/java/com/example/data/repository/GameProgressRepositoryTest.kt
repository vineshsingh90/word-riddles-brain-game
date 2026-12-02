package com.example.data.repository

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.RiddleBank
import com.example.data.local.GameDatabase
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class GameProgressRepositoryTest {

    private lateinit var db: GameDatabase
    private lateinit var repository: GameProgressRepository

    @Before
    fun setUp() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(context, GameDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        repository = GameProgressRepository(db.gameDao())
    }

    @After
    fun tearDown() {
        db.close()
    }

    @Test
    fun ensureProfile_solveLevel_spendHint_andReset_updatesLocalDatabase() = runBlocking {
        val profile = repository.ensureUserProfile().getOrThrow()
        assertEquals(150L, profile.coins)
        assertEquals(100L, profile.iqScore)

        val level = RiddleBank.levels.first()
        assertEquals(10, level.rewardCoins)
        val earned = repository.recordLevelSolved(
            level = level,
            attempts = 1,
            hintsUsedOnLevel = 0,
            usedSkip = false,
            isDailyChallenge = false,
            todayDateStr = "2026-11-14",
            yesterdayDateStr = "2026-11-13"
        ).getOrThrow()
        assertEquals(10, earned)

        val updated = repository.getUserProfile().getOrThrow()
        assertNotNull(updated)
        assertEquals(160L, updated!!.coins)
        assertEquals(1L, updated.solvedCount)

        val solved = repository.observeSolvedLevels().first()
        assertEquals(1, solved.size)
        assertEquals(level.id, solved.first().levelId)

        assertTrue(repository.spendCoinsForHint(15).isSuccess)
        val afterHint = repository.getUserProfile().getOrThrow()!!
        assertEquals(145L, afterHint.coins)

        assertTrue(repository.resetProgress().isSuccess)
        val afterReset = repository.getUserProfile().getOrThrow()!!
        assertEquals(150L, afterReset.coins)
        assertEquals(0L, afterReset.solvedCount)
        assertTrue(repository.observeSolvedLevels().first().isEmpty())
    }

    @Test
    fun recordLevelSolvedOutcome_whenClassicLevelAlreadySolved_rewardsZeroCoinsAndZeroIq() = runBlocking {
        repository.ensureUserProfile().getOrThrow()
        val level = RiddleBank.levels.first()

        val firstOutcome = repository.recordLevelSolvedOutcome(
            level = level,
            attempts = 1,
            hintsUsedOnLevel = 0,
            usedSkip = false,
            isDailyChallenge = false,
            todayDateStr = "2026-12-02",
            yesterdayDateStr = "2026-12-01"
        ).getOrThrow()
        assertFalse(firstOutcome.alreadySolved)
        assertEquals(10, firstOutcome.coinsEarned)
        assertEquals(level.iqGain, firstOutcome.iqGained)

        val profileAfterFirst = repository.getUserProfile().getOrThrow()!!
        assertEquals(160L, profileAfterFirst.coins)
        assertEquals(100L + level.iqGain, profileAfterFirst.iqScore)
        assertEquals(1L, profileAfterFirst.solvedCount)

        val replayOutcome = repository.recordLevelSolvedOutcome(
            level = level,
            attempts = 2,
            hintsUsedOnLevel = 0,
            usedSkip = false,
            isDailyChallenge = false,
            todayDateStr = "2026-12-02",
            yesterdayDateStr = "2026-12-01"
        ).getOrThrow()
        assertTrue(replayOutcome.alreadySolved)
        assertEquals(0, replayOutcome.coinsEarned)
        assertEquals(0, replayOutcome.iqGained)

        val profileAfterReplay = repository.getUserProfile().getOrThrow()!!
        assertEquals(160L, profileAfterReplay.coins)
        assertEquals(100L + level.iqGain, profileAfterReplay.iqScore)
        assertEquals(1L, profileAfterReplay.solvedCount)
        val record = repository.observeSolvedLevels().first().single()
        assertEquals(3L, record.attempts)
    }

    @Test
    fun recordLevelSolvedOutcome_whenDailyChallengeAlreadySolvedToday_rewardsZeroCoins() = runBlocking {
        repository.ensureUserProfile().getOrThrow()
        val dailyLevel = RiddleBank.dailyPool.first()
        val docId = "daily_2026_12_02"

        val firstOutcome = repository.recordLevelSolvedOutcome(
            level = dailyLevel,
            levelDocId = docId,
            attempts = 1,
            hintsUsedOnLevel = 0,
            usedSkip = false,
            isDailyChallenge = true,
            todayDateStr = "2026-12-02",
            yesterdayDateStr = "2026-12-01"
        ).getOrThrow()
        assertFalse(firstOutcome.alreadySolved)
        assertEquals(50, firstOutcome.coinsEarned)

        val afterFirst = repository.getUserProfile().getOrThrow()!!
        assertEquals(200L, afterFirst.coins)
        assertEquals(1L, afterFirst.streakCount)

        val replayOutcome = repository.recordLevelSolvedOutcome(
            level = dailyLevel,
            levelDocId = docId,
            attempts = 1,
            hintsUsedOnLevel = 0,
            usedSkip = false,
            isDailyChallenge = true,
            todayDateStr = "2026-12-02",
            yesterdayDateStr = "2026-12-01"
        ).getOrThrow()
        assertTrue(replayOutcome.alreadySolved)
        assertEquals(0, replayOutcome.coinsEarned)
        assertEquals(0, replayOutcome.iqGained)

        val afterReplay = repository.getUserProfile().getOrThrow()!!
        assertEquals(200L, afterReplay.coins)
        assertEquals(1L, afterReplay.streakCount)
        assertEquals(1L, afterReplay.solvedCount)
    }
}
