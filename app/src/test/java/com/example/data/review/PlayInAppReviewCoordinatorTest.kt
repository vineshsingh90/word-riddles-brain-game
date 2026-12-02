package com.example.data.review

import android.app.Activity
import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.local.AppPreferences
import com.google.android.play.core.review.testing.FakeReviewManager
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.shadows.ShadowLooper
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class PlayInAppReviewCoordinatorTest {

    private lateinit var context: Context
    private lateinit var prefs: AppPreferences
    private var fakeNowMillis: Long = 1_700_000_000_000L

    @Before
    fun setUp() {
        context = ApplicationProvider.getApplicationContext()
        context.getSharedPreferences("word_riddles_prefs", Context.MODE_PRIVATE)
            .edit()
            .clear()
            .commit()
        prefs = AppPreferences(context)
    }

    @Test
    fun milestoneEligibility_requiresExactMilestoneAndNoSkip() {
        val coordinator = PlayInAppReviewCoordinator(
            reviewManager = FakeReviewManager(context),
            appPreferences = prefs,
            currentTimeMillis = { fakeNowMillis }
        )

        assertFalse(coordinator.isEligibleForReview(solvedCount = 1L, usedSkip = false))
        assertFalse(coordinator.isEligibleForReview(solvedCount = 4L, usedSkip = false))
        assertFalse(coordinator.isEligibleForReview(solvedCount = 5L, usedSkip = true))
        assertTrue(coordinator.isEligibleForReview(solvedCount = 5L, usedSkip = false))
    }

    @Test
    fun prepareAndLaunch_completesFlow_recordsMilestone_andEnforcesCooldown() {
        val fakeManager = FakeReviewManager(context)
        val coordinator = PlayInAppReviewCoordinator(
            reviewManager = fakeManager,
            appPreferences = prefs,
            currentTimeMillis = { fakeNowMillis }
        )
        val activity = Robolectric.buildActivity(Activity::class.java).create().get()

        // Non-milestone should not cache review or block continuation
        coordinator.prepareIfEligible(solvedCount = 4L, usedSkip = false)
        ShadowLooper.idleMainLooper()
        var finishedCalls = 0
        coordinator.launchIfReady(activity) { finishedCalls++ }
        assertEquals(1, finishedCalls)
        assertEquals(0L, prefs.getLastReviewMilestoneSolvedCount())

        // Milestone 5 caches ReviewInfo and launches cleanly
        coordinator.prepareIfEligible(solvedCount = 5L, usedSkip = false)
        ShadowLooper.idleMainLooper()

        coordinator.launchIfReady(activity) { finishedCalls++ }
        ShadowLooper.idleMainLooper()

        assertEquals(2, finishedCalls)
        assertEquals(5L, prefs.getLastReviewMilestoneSolvedCount())
        assertEquals(fakeNowMillis, prefs.getLastReviewPromptTimeMillis())

        // Consumed ReviewInfo does not re-launch a second time
        coordinator.launchIfReady(activity) { finishedCalls++ }
        assertEquals(3, finishedCalls)

        // Cooldown blocks milestone 25 within 30 days
        fakeNowMillis += PlayInAppReviewCoordinator.REVIEW_COOLDOWN_MILLIS - 1_000L
        assertFalse(coordinator.isEligibleForReview(solvedCount = 25L, usedSkip = false))

        // Once 30 days have passed, milestone 25 becomes eligible again
        fakeNowMillis += 2_000L
        assertTrue(coordinator.isEligibleForReview(solvedCount = 25L, usedSkip = false))
    }

    @Test
    fun launchWithNullActivity_continuesFlowWithoutConsumingCachedReview() {
        val fakeManager = FakeReviewManager(context)
        val coordinator = PlayInAppReviewCoordinator(
            reviewManager = fakeManager,
            appPreferences = prefs,
            currentTimeMillis = { fakeNowMillis }
        )

        coordinator.prepareIfEligible(solvedCount = 5L, usedSkip = false)
        ShadowLooper.idleMainLooper()

        var continued = false
        coordinator.launchIfReady(activity = null) { continued = true }
        assertTrue(continued)
        assertEquals(0L, prefs.getLastReviewMilestoneSolvedCount())
    }
}
