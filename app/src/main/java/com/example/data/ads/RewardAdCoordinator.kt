package com.example.data.ads

import android.app.Activity
import android.content.Context
import android.os.Handler
import android.os.Looper
import android.util.Log
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.FullScreenContentCallback
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAdLoadCallback
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import java.util.EnumMap
import java.util.concurrent.atomic.AtomicBoolean

enum class RewardAdPlacement(
    val adUnitId: String,
    val defaultRewardCoins: Long,
    val minRewardCoins: Long
) {
    LETTER(
        adUnitId = "ca-app-pub-3589010522720933/7625655135",
        defaultRewardCoins = 30L,
        minRewardCoins = 15L
    ),
    CLUE(
        adUnitId = "ca-app-pub-3589010522720933/9780918870",
        defaultRewardCoins = 40L,
        minRewardCoins = 25L
    ),
    SOLVE(
        adUnitId = "ca-app-pub-3589010522720933/4866348596",
        defaultRewardCoins = 60L,
        minRewardCoins = 50L
    )
}

sealed interface RewardAdResult {
    data class RewardEarned(val coins: Long) : RewardAdResult
    data object DismissedWithoutReward : RewardAdResult
    data class Failed(val message: String) : RewardAdResult
}

interface RewardAdCoordinator {
    fun initializeAndPreload()
    fun showRewardedInterstitial(
        activity: Activity?,
        placement: RewardAdPlacement = RewardAdPlacement.LETTER,
        onResult: (RewardAdResult) -> Unit
    )
}

class AdMobRewardAdCoordinator(
    context: Context
) : RewardAdCoordinator {

    private class PlacementSlot {
        var isLoading: Boolean = false
        var cachedAd: RewardedInterstitialAd? = null
        var pendingActivity: Activity? = null
        var pendingCallback: ((RewardAdResult) -> Unit)? = null
    }

    private val appContext: Context = context.applicationContext
    private val mainHandler = Handler(Looper.getMainLooper())
    private val initScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val initStarted = AtomicBoolean(false)

    @Volatile
    private var isInitialized = false

    private val slots: Map<RewardAdPlacement, PlacementSlot> =
        EnumMap<RewardAdPlacement, PlacementSlot>(RewardAdPlacement::class.java).apply {
            RewardAdPlacement.entries.forEach { put(it, PlacementSlot()) }
        }

    override fun initializeAndPreload() {
        if (!initStarted.compareAndSet(false, true)) {
            if (isInitialized) {
                mainHandler.post { preloadAllPlacements() }
            }
            return
        }

        initScope.launch {
            runCatching {
                MobileAds.initialize(appContext) {
                    isInitialized = true
                    mainHandler.post { preloadAllPlacements() }
                }
            }.onFailure { err ->
                initStarted.set(false)
                Log.w(TAG, "MobileAds initialization failed", err)
            }
        }
    }

    override fun showRewardedInterstitial(
        activity: Activity?,
        placement: RewardAdPlacement,
        onResult: (RewardAdResult) -> Unit
    ) {
        if (activity == null || activity.isFinishing || activity.isDestroyed) {
            onResult(RewardAdResult.Failed("Unable to open ad right now."))
            return
        }

        mainHandler.post {
            val slot = slots.getValue(placement)
            val readyAd = slot.cachedAd
            if (readyAd != null) {
                slot.cachedAd = null
                presentAd(activity, placement, readyAd, onResult)
                return@post
            }

            slot.pendingActivity = activity
            slot.pendingCallback = onResult

            if (!isInitialized) {
                initializeAndPreload()
                // Also start loading the requested placement immediately in case initialization callback is delayed
                preloadAdIfNeeded(placement)
            } else {
                preloadAdIfNeeded(placement)
            }
        }
    }

    private fun preloadAllPlacements() {
        RewardAdPlacement.entries.forEach { placement ->
            preloadAdIfNeeded(placement)
        }
    }

    private fun preloadAdIfNeeded(placement: RewardAdPlacement) {
        val slot = slots.getValue(placement)
        if (slot.cachedAd != null || slot.isLoading) return
        slot.isLoading = true

        runCatching {
            RewardedInterstitialAd.load(
                appContext,
                placement.adUnitId,
                AdRequest.Builder().build(),
                object : RewardedInterstitialAdLoadCallback() {
                    override fun onAdLoaded(ad: RewardedInterstitialAd) {
                        slot.isLoading = false
                        val waitingActivity = slot.pendingActivity
                        val waitingCallback = slot.pendingCallback
                        slot.pendingActivity = null
                        slot.pendingCallback = null

                        if (waitingActivity != null && waitingCallback != null &&
                            !waitingActivity.isFinishing && !waitingActivity.isDestroyed
                        ) {
                            presentAd(waitingActivity, placement, ad, waitingCallback)
                        } else {
                            slot.cachedAd = ad
                        }
                    }

                    override fun onAdFailedToLoad(loadError: LoadAdError) {
                        slot.isLoading = false
                        slot.cachedAd = null
                        Log.w(TAG, "Rewarded interstitial (${placement.name}) failed to load: ${loadError.message}")
                        val waitingCallback = slot.pendingCallback
                        slot.pendingActivity = null
                        slot.pendingCallback = null
                        waitingCallback?.invoke(
                            RewardAdResult.Failed("Ad isn't ready right now. Please try again.")
                        )
                    }
                }
            )
        }.onFailure { err ->
            slot.isLoading = false
            val waitingCallback = slot.pendingCallback
            slot.pendingActivity = null
            slot.pendingCallback = null
            Log.w(TAG, "RewardedInterstitialAd.load (${placement.name}) threw exception", err)
            waitingCallback?.invoke(
                RewardAdResult.Failed("Ad isn't ready right now. Please try again.")
            )
        }
    }

    private fun presentAd(
        activity: Activity,
        placement: RewardAdPlacement,
        ad: RewardedInterstitialAd,
        onResult: (RewardAdResult) -> Unit
    ) {
        val resultDelivered = AtomicBoolean(false)
        var earnedCoins: Long? = null
        var adDismissed = false

        fun finishIfReady() {
            val coins = earnedCoins
            if (coins != null && adDismissed) {
                if (resultDelivered.compareAndSet(false, true)) {
                    onResult(RewardAdResult.RewardEarned(coins))
                }
            } else if (adDismissed) {
                if (resultDelivered.compareAndSet(false, true)) {
                    onResult(RewardAdResult.DismissedWithoutReward)
                }
            }
        }

        ad.fullScreenContentCallback = object : FullScreenContentCallback() {
            override fun onAdShowedFullScreenContent() {
                Log.d(TAG, "Rewarded interstitial ad (${placement.name}) shown.")
            }

            override fun onAdDismissedFullScreenContent() {
                adDismissed = true
                preloadAdIfNeeded(placement)
                finishIfReady()
            }

            override fun onAdFailedToShowFullScreenContent(adError: AdError) {
                Log.w(TAG, "Rewarded interstitial (${placement.name}) failed to show: ${adError.message}")
                preloadAdIfNeeded(placement)
                if (resultDelivered.compareAndSet(false, true)) {
                    onResult(RewardAdResult.Failed("Couldn't display the ad. Please try again."))
                }
            }
        }

        runCatching {
            ad.show(activity) { rewardItem ->
                val rawAmount = rewardItem.amount.toLong()
                val grantedCoins = if (rawAmount <= 1L) {
                    placement.defaultRewardCoins
                } else {
                    rawAmount.coerceAtLeast(placement.minRewardCoins)
                }
                earnedCoins = grantedCoins
                if (adDismissed) {
                    finishIfReady()
                }
            }
        }.onFailure { err ->
            Log.w(TAG, "Rewarded interstitial (${placement.name}) show threw exception", err)
            preloadAdIfNeeded(placement)
            if (resultDelivered.compareAndSet(false, true)) {
                onResult(RewardAdResult.Failed("Couldn't display the ad. Please try again."))
            }
        }
    }

    companion object {
        private const val TAG = "AdMobRewardAd"
        const val ADMOB_APP_ID = "ca-app-pub-3589010522720933~5225441248"
        const val REWARDED_INTERSTITIAL_AD_UNIT_ID = "ca-app-pub-3589010522720933/7625655135"
        const val CLUE_AD_UNIT_ID = "ca-app-pub-3589010522720933/9780918870"
        const val SOLVE_AD_UNIT_ID = "ca-app-pub-3589010522720933/4866348596"
        const val DEFAULT_AD_REWARD_COINS = 30L
        const val MIN_AD_REWARD_COINS = 15L
    }
}
