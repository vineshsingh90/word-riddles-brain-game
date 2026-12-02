package com.example.ui.viewmodel

import android.app.Activity
import android.content.Context
import android.os.Looper
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.RiddleBank
import com.example.data.local.AppPreferences
import com.example.data.local.GameDatabase
import com.example.data.repository.GameProgressRepository
import com.example.model.PuzzleType
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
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
class DailyCheckInTest {

    private lateinit var context: Context
    private lateinit var db: GameDatabase
    private lateinit var repository: GameProgressRepository
    private lateinit var prefs: AppPreferences
    private lateinit var activity: Activity

    @Before
    fun setUp() {
        context = ApplicationProvider.getApplicationContext()
        context.getSharedPreferences("word_riddles_prefs", Context.MODE_PRIVATE)
            .edit()
            .clear()
            .commit()
        prefs = AppPreferences(context)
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
    fun openingApp_grants10FreeCoinsOncePerDay_andPreventsDuplicateClaimSameDay() = runBlocking {
        val viewModel = GameViewModel(
            repository = repository,
            appPreferences = prefs,
            todayProvider = { "2026-11-23" },
            yesterdayProvider = { "2026-11-22" }
        )

        waitUntil { viewModel.dailyCheckInState.value.claimedToday }

        assertEquals(160L, repository.getUserProfile().getOrThrow()!!.coins)
        assertEquals(1, viewModel.dailyCheckInState.value.streakDays)
        assertEquals("2026-11-23", prefs.getLastDailyCheckInDate())
        assertEquals(
            "Daily Check-In! +10 free coins added (Day 1)",
            viewModel.snackbarMessage.value
        )

        // Repeated check-in on same day (via lifecycle resume or second launch) must NOT grant again
        viewModel.consumeSnackbar()
        viewModel.checkDailyCheckIn()
        Shadows.shadowOf(Looper.getMainLooper()).idle()
        delay(50L)

        val secondSessionVm = GameViewModel(
            repository = repository,
            appPreferences = prefs,
            todayProvider = { "2026-11-23" },
            yesterdayProvider = { "2026-11-22" }
        )
        waitUntil { secondSessionVm.dailyCheckInState.value.claimedToday }

        assertEquals(160L, repository.getUserProfile().getOrThrow()!!.coins)
        assertEquals(1, secondSessionVm.dailyCheckInState.value.streakDays)
        assertEquals(null, secondSessionVm.snackbarMessage.value)
    }

    @Test
    fun consecutiveDailyOpens_incrementStreak_andMissedDayResetsStreakToOne() = runBlocking {
        var currentToday = "2026-11-23"
        var currentYesterday = "2026-11-22"

        val viewModel = GameViewModel(
            repository = repository,
            appPreferences = prefs,
            todayProvider = { currentToday },
            yesterdayProvider = { currentYesterday }
        )

        // Day 1 -> 150 + 10 = 160, streak 1
        waitUntil { viewModel.dailyCheckInState.value.streakDays == 1 }
        assertEquals(160L, repository.getUserProfile().getOrThrow()!!.coins)

        // Day 2 -> 160 + 10 = 170, streak 2
        currentToday = "2026-11-24"
        currentYesterday = "2026-11-23"
        viewModel.checkDailyCheckIn()
        waitUntil { viewModel.dailyCheckInState.value.streakDays == 2 }
        assertEquals(170L, repository.getUserProfile().getOrThrow()!!.coins)
        assertEquals(
            "Daily Check-In! +10 free coins added (Day 2)",
            viewModel.snackbarMessage.value
        )

        // Day 4 (missed Day 3) -> 170 + 10 = 180, streak resets to 1
        currentToday = "2026-11-26"
        currentYesterday = "2026-11-25"
        viewModel.checkDailyCheckIn()
        waitUntil {
            viewModel.dailyCheckInState.value.lastClaimedDate == "2026-11-26"
        }
        assertEquals(180L, repository.getUserProfile().getOrThrow()!!.coins)
        assertEquals(1, viewModel.dailyCheckInState.value.streakDays)
    }

    @Test
    fun dailyCheckInCoins_canBeUsedDirectlyForHints() = runBlocking {
        val initial = repository.ensureUserProfile().getOrThrow()
        db.gameDao().updateUserProfile(initial.copy(coins = 5L))

        val viewModel = GameViewModel(
            repository = repository,
            appPreferences = prefs,
            todayProvider = { "2026-11-23" },
            yesterdayProvider = { "2026-11-22" }
        )

        // 5 + 10 daily check-in = 15 coins -> enough for Letter hint (15 coins)
        waitUntil { viewModel.dailyCheckInState.value.claimedToday }
        assertEquals(15L, repository.getUserProfile().getOrThrow()!!.coins)

        val wordLevel = RiddleBank.levels.first { it.type == PuzzleType.WORD_RIDDLE && it.answer.length >= 4 }
        viewModel.startLevel(wordLevel.id)
        viewModel.useRevealOrEliminateHint(activity)
        waitUntil { (viewModel.activePuzzle.value?.lockedIndices?.size ?: 0) == 1 }

        assertEquals(0L, repository.getUserProfile().getOrThrow()!!.coins)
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
}
