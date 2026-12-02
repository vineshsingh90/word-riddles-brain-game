package com.example.data.update

import android.app.Activity
import android.content.Context
import android.util.Log
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.IntentSenderRequest
import com.example.data.local.AppPreferences
import com.google.android.play.core.appupdate.AppUpdateInfo
import com.google.android.play.core.appupdate.AppUpdateManager
import com.google.android.play.core.appupdate.AppUpdateManagerFactory
import com.google.android.play.core.appupdate.AppUpdateOptions
import com.google.android.play.core.install.InstallStateUpdatedListener
import com.google.android.play.core.install.model.AppUpdateType
import com.google.android.play.core.install.model.InstallStatus
import com.google.android.play.core.install.model.UpdateAvailability
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

sealed interface InAppUpdateUiState {
    data object Idle : InAppUpdateUiState
    data class Downloading(val progressPercent: Int?) : InAppUpdateUiState
    data object ReadyToInstall : InAppUpdateUiState
}

interface InAppUpdateCoordinator {
    val updateState: StateFlow<InAppUpdateUiState>
    fun registerUpdateLauncher(launcher: ActivityResultLauncher<IntentSenderRequest>)
    fun unregister()
    fun checkAndStartUpdateIfNeeded()
    fun onResumeCheck()
    fun handleUpdateFlowResult(resultCode: Int)
    fun completeFlexibleUpdate()
}

class PlayInAppUpdateCoordinator(
    private val appUpdateManager: AppUpdateManager,
    private val appPreferences: AppPreferences,
    private val currentTimeMillis: () -> Long = { System.currentTimeMillis() }
) : InAppUpdateCoordinator {

    constructor(
        context: Context,
        appPreferences: AppPreferences
    ) : this(
        appUpdateManager = AppUpdateManagerFactory.create(context.applicationContext),
        appPreferences = appPreferences
    )

    private val _updateState = MutableStateFlow<InAppUpdateUiState>(InAppUpdateUiState.Idle)
    override val updateState: StateFlow<InAppUpdateUiState> = _updateState.asStateFlow()

    @Volatile
    private var updateLauncher: ActivityResultLauncher<IntentSenderRequest>? = null

    @Volatile
    private var activeUpdateType: Int? = null

    @Volatile
    private var listenerRegistered: Boolean = false

    @Volatile
    private var promptedThisSession: Boolean = false

    private val installStateListener = InstallStateUpdatedListener { state ->
        when (state.installStatus()) {
            InstallStatus.PENDING -> {
                _updateState.value = InAppUpdateUiState.Downloading(progressPercent = null)
            }

            InstallStatus.DOWNLOADING -> {
                val total = state.totalBytesToDownload()
                val downloaded = state.bytesDownloaded()
                val percent = if (total > 0L) {
                    ((downloaded * 100L) / total).toInt().coerceIn(0, 100)
                } else {
                    null
                }
                _updateState.value = InAppUpdateUiState.Downloading(progressPercent = percent)
            }

            InstallStatus.DOWNLOADED -> {
                _updateState.value = InAppUpdateUiState.ReadyToInstall
            }

            InstallStatus.INSTALLED,
            InstallStatus.CANCELED,
            InstallStatus.FAILED -> {
                _updateState.value = InAppUpdateUiState.Idle
                activeUpdateType = null
                unregisterListenerIfNeeded()
            }

            else -> Unit
        }
    }

    override fun registerUpdateLauncher(launcher: ActivityResultLauncher<IntentSenderRequest>) {
        updateLauncher = launcher
    }

    override fun unregister() {
        updateLauncher = null
        unregisterListenerIfNeeded()
    }

    override fun checkAndStartUpdateIfNeeded() {
        runCatching {
            appUpdateManager.appUpdateInfo
                .addOnSuccessListener { info ->
                    handleAppUpdateInfo(info, resumeOnly = false)
                }
                .addOnFailureListener { err ->
                    Log.d(TAG, "In-app update check unavailable", err)
                }
        }.onFailure { err ->
            Log.d(TAG, "Unable to query Play AppUpdateInfo", err)
        }
    }

    override fun onResumeCheck() {
        runCatching {
            appUpdateManager.appUpdateInfo
                .addOnSuccessListener { info ->
                    handleAppUpdateInfo(info, resumeOnly = true)
                }
                .addOnFailureListener { err ->
                    Log.d(TAG, "In-app update resume check unavailable", err)
                }
        }.onFailure { err ->
            Log.d(TAG, "Unable to query Play AppUpdateInfo on resume", err)
        }
    }

    override fun handleUpdateFlowResult(resultCode: Int) {
        val currentType = activeUpdateType
        if (resultCode != Activity.RESULT_OK) {
            if (currentType == AppUpdateType.FLEXIBLE) {
                appPreferences.setLastFlexibleUpdateDeclinedTimeMillis(currentTimeMillis())
            }
            activeUpdateType = null
            _updateState.value = InAppUpdateUiState.Idle
            unregisterListenerIfNeeded()
        }
    }

    override fun completeFlexibleUpdate() {
        runCatching {
            appUpdateManager.completeUpdate()
                .addOnSuccessListener {
                    _updateState.value = InAppUpdateUiState.Idle
                    activeUpdateType = null
                    unregisterListenerIfNeeded()
                }
                .addOnFailureListener { err ->
                    Log.d(TAG, "Unable to complete flexible update", err)
                }
        }.onFailure { err ->
            Log.d(TAG, "completeUpdate threw exception", err)
        }
    }

    internal fun determineDesiredUpdateType(info: AppUpdateInfo): Int? {
        if (info.updateAvailability() == UpdateAvailability.DEVELOPER_TRIGGERED_UPDATE_IN_PROGRESS &&
            info.isUpdateTypeAllowed(AppUpdateType.IMMEDIATE)
        ) {
            return AppUpdateType.IMMEDIATE
        }

        if (info.updateAvailability() != UpdateAvailability.UPDATE_AVAILABLE) {
            return null
        }

        val stalenessDays = info.clientVersionStalenessDays() ?: -1
        val priority = info.updatePriority()
        val wantsImmediate = priority >= IMMEDIATE_PRIORITY_THRESHOLD ||
            stalenessDays >= DAYS_FOR_IMMEDIATE_UPDATE

        if (wantsImmediate && info.isUpdateTypeAllowed(AppUpdateType.IMMEDIATE)) {
            return AppUpdateType.IMMEDIATE
        }

        if (info.isUpdateTypeAllowed(AppUpdateType.FLEXIBLE)) {
            val lastDeclined = appPreferences.getLastFlexibleUpdateDeclinedTimeMillis()
            val withinCooldown = lastDeclined > 0L &&
                (currentTimeMillis() - lastDeclined) < FLEXIBLE_DECLINE_COOLDOWN_MILLIS
            if (!withinCooldown) {
                return AppUpdateType.FLEXIBLE
            }
        }

        return null
    }

    private fun handleAppUpdateInfo(info: AppUpdateInfo, resumeOnly: Boolean) {
        if (info.installStatus() == InstallStatus.DOWNLOADED) {
            _updateState.value = InAppUpdateUiState.ReadyToInstall
            return
        }

        if (info.updateAvailability() == UpdateAvailability.DEVELOPER_TRIGGERED_UPDATE_IN_PROGRESS &&
            info.isUpdateTypeAllowed(AppUpdateType.IMMEDIATE)
        ) {
            startUpdateFlow(info, AppUpdateType.IMMEDIATE)
            return
        }

        if (resumeOnly || promptedThisSession) return

        val updateType = determineDesiredUpdateType(info) ?: return
        promptedThisSession = true
        startUpdateFlow(info, updateType)
    }

    private fun startUpdateFlow(info: AppUpdateInfo, updateType: Int) {
        val launcher = updateLauncher ?: return
        activeUpdateType = updateType
        if (updateType == AppUpdateType.FLEXIBLE) {
            registerListenerIfNeeded()
        }

        val options = AppUpdateOptions.newBuilder(updateType).build()
        runCatching {
            val started = appUpdateManager.startUpdateFlowForResult(info, launcher, options)
            if (!started) {
                activeUpdateType = null
                unregisterListenerIfNeeded()
            }
        }.onFailure { err ->
            Log.d(TAG, "Unable to start in-app update flow", err)
            activeUpdateType = null
            unregisterListenerIfNeeded()
        }
    }

    private fun registerListenerIfNeeded() {
        if (!listenerRegistered) {
            runCatching {
                appUpdateManager.registerListener(installStateListener)
                listenerRegistered = true
            }
        }
    }

    private fun unregisterListenerIfNeeded() {
        if (listenerRegistered) {
            runCatching {
                appUpdateManager.unregisterListener(installStateListener)
            }
            listenerRegistered = false
        }
    }

    companion object {
        private const val TAG = "PlayInAppUpdate"
        const val IMMEDIATE_PRIORITY_THRESHOLD = 4
        const val DAYS_FOR_IMMEDIATE_UPDATE = 14
        const val FLEXIBLE_DECLINE_COOLDOWN_MILLIS = 24L * 60L * 60L * 1000L
    }
}
