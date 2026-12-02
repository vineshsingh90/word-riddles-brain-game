package com.example.data.review

import android.app.Activity
import android.content.Context
import android.util.Log
import com.example.data.local.AppPreferences
import com.google.android.play.core.review.ReviewException
import com.google.android.play.core.review.ReviewInfo
import com.google.android.play.core.review.ReviewManager
import com.google.android.play.core.review.ReviewManagerFactory
import java.util.concurrent.atomic.AtomicBoolean

interface InAppReviewCoordinator {
    fun isEligibleForReview(solvedCount: Long, usedSkip: Boolean): Boolean
    fun prepareIfEligible(solvedCount: Long, usedSkip: Boolean)
    fun launchIfReady(activity: Activity?, onFinished: () -> Unit)
}

class PlayInAppReviewCoordinator(
    private val reviewManager: ReviewManager,
    private val appPreferences: AppPreferences,
    private val currentTimeMillis: () -> Long = { System.currentTimeMillis() }
) : InAppReviewCoordinator {

    constructor(
        context: Context,
        appPreferences: AppPreferences
    ) : this(
        reviewManager = ReviewManagerFactory.create(context.applicationContext),
        appPreferences = appPreferences
    )

    @Volatile
    private var cachedReviewInfo: ReviewInfo? = null

    @Volatile
    private var cachedMilestone: Long? = null

    @Volatile
    private var requestInFlight: Boolean = false

    override fun isEligibleForReview(solvedCount: Long, usedSkip: Boolean): Boolean {
        if (usedSkip) return false
        if (solvedCount !in REVIEW_MILESTONES) return false
        if (solvedCount <= appPreferences.getLastReviewMilestoneSolvedCount()) return false

        val lastPromptMillis = appPreferences.getLastReviewPromptTimeMillis()
        if (lastPromptMillis > 0L) {
            val elapsed = currentTimeMillis() - lastPromptMillis
            if (elapsed < REVIEW_COOLDOWN_MILLIS) return false
        }
        return true
    }

    override fun prepareIfEligible(solvedCount: Long, usedSkip: Boolean) {
        if (!isEligibleForReview(solvedCount, usedSkip)) return
        if (cachedReviewInfo != null || requestInFlight) return

        requestInFlight = true
        runCatching {
            val request = reviewManager.requestReviewFlow()
            request.addOnCompleteListener { task ->
                requestInFlight = false
                if (task.isSuccessful) {
                    cachedReviewInfo = task.result
                    cachedMilestone = solvedCount
                } else {
                    val errorCode = (task.exception as? ReviewException)?.errorCode
                    Log.d(TAG, "In-app review pre-cache skipped (errorCode=$errorCode)")
                }
            }
        }.onFailure { err ->
            requestInFlight = false
            Log.d(TAG, "Unable to request in-app review flow", err)
        }
    }

    override fun launchIfReady(activity: Activity?, onFinished: () -> Unit) {
        val reviewInfo = cachedReviewInfo
        val milestone = cachedMilestone
        if (activity == null || activity.isFinishing || reviewInfo == null || milestone == null) {
            onFinished()
            return
        }

        // Consume single-use ReviewInfo immediately and record prompt attempt for quota protection
        cachedReviewInfo = null
        cachedMilestone = null
        appPreferences.setLastReviewPromptTimeMillis(currentTimeMillis())
        appPreferences.setLastReviewMilestoneSolvedCount(milestone)

        val completed = AtomicBoolean(false)
        val finishOnce: () -> Unit = {
            if (completed.compareAndSet(false, true)) {
                onFinished()
            }
        }

        runCatching {
            val flow = reviewManager.launchReviewFlow(activity, reviewInfo)
            flow.addOnCompleteListener { _ ->
                // Per Play Core docs: always continue normal user flow regardless of outcome
                finishOnce()
            }
        }.onFailure { err ->
            Log.d(TAG, "Unable to launch in-app review flow", err)
            finishOnce()
        }
    }

    companion object {
        private const val TAG = "PlayInAppReview"
        const val REVIEW_COOLDOWN_MILLIS = 30L * 24L * 60L * 60L * 1000L
        val REVIEW_MILESTONES: Set<Long> = setOf(5L, 25L, 75L, 150L, 300L, 500L)
    }
}
