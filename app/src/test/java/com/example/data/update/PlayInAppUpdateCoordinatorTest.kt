package com.example.data.update

import android.app.Activity
import android.content.Context
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.IntentSenderRequest
import androidx.core.app.ActivityOptionsCompat
import androidx.test.core.app.ApplicationProvider
import com.example.data.local.AppPreferences
import com.google.android.play.core.appupdate.AppUpdateManagerFactory
import com.google.android.play.core.appupdate.testing.FakeAppUpdateManager
import com.google.android.play.core.install.model.AppUpdateType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.shadows.ShadowLooper
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class PlayInAppUpdateCoordinatorTest {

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
    fun noUpdateAvailable_keepsIdleAndDoesNotLaunch() {
        val fakeManager = FakeAppUpdateManager(context)
        fakeManager.setUpdateNotAvailable()
        val coordinator = PlayInAppUpdateCoordinator(fakeManager, prefs) { fakeNowMillis }
        val launcher = RecordingLauncher()
        coordinator.registerUpdateLauncher(launcher)

        coordinator.checkAndStartUpdateIfNeeded()
        ShadowLooper.idleMainLooper()

        assertFalse(fakeManager.isImmediateFlowVisible)
        assertFalse(fakeManager.isConfirmationDialogVisible)
        assertEquals(InAppUpdateUiState.Idle, coordinator.updateState.value)
    }

    @Test
    fun highPriorityOrStaleUpdate_selectsImmediateFlow() {
        val fakeManager = FakeAppUpdateManager(context)
        fakeManager.setUpdateAvailable(999, AppUpdateType.IMMEDIATE)
        fakeManager.setUpdatePriority(PlayInAppUpdateCoordinator.IMMEDIATE_PRIORITY_THRESHOLD)
        val coordinator = PlayInAppUpdateCoordinator(fakeManager, prefs) { fakeNowMillis }
        val launcher = RecordingLauncher()
        coordinator.registerUpdateLauncher(launcher)

        coordinator.checkAndStartUpdateIfNeeded()
        ShadowLooper.idleMainLooper()

        assertTrue(fakeManager.isImmediateFlowVisible)
        assertFalse(fakeManager.isConfirmationDialogVisible)
    }

    @Test
    fun flexibleUpdate_downloadsAndReachesReadyToInstall_andCompletesUpdate() {
        val fakeManager = FakeAppUpdateManager(context)
        fakeManager.setUpdateAvailable(999, AppUpdateType.FLEXIBLE)
        fakeManager.setUpdatePriority(1)
        val coordinator = PlayInAppUpdateCoordinator(fakeManager, prefs) { fakeNowMillis }
        val launcher = RecordingLauncher()
        coordinator.registerUpdateLauncher(launcher)

        coordinator.checkAndStartUpdateIfNeeded()
        ShadowLooper.idleMainLooper()

        assertTrue(fakeManager.isConfirmationDialogVisible)

        fakeManager.userAcceptsUpdate()
        fakeManager.downloadStarts()
        fakeManager.setTotalBytesToDownload(1000L)
        fakeManager.setBytesDownloaded(450L)
        ShadowLooper.idleMainLooper()

        assertEquals(InAppUpdateUiState.Downloading(45), coordinator.updateState.value)

        fakeManager.downloadCompletes()
        ShadowLooper.idleMainLooper()

        assertEquals(InAppUpdateUiState.ReadyToInstall, coordinator.updateState.value)

        coordinator.completeFlexibleUpdate()
        ShadowLooper.idleMainLooper()

        assertTrue(fakeManager.isInstallSplashScreenVisible)
        fakeManager.installCompletes()
        ShadowLooper.idleMainLooper()

        assertEquals(InAppUpdateUiState.Idle, coordinator.updateState.value)
        coordinator.unregister()
    }

    @Test
    fun declinedFlexibleUpdate_enforces24HourCooldown() {
        val fakeManager = FakeAppUpdateManager(context)
        fakeManager.setUpdateAvailable(999, AppUpdateType.FLEXIBLE)
        fakeManager.setUpdatePriority(0)
        val coordinator = PlayInAppUpdateCoordinator(fakeManager, prefs) { fakeNowMillis }
        val launcher = RecordingLauncher()
        coordinator.registerUpdateLauncher(launcher)

        coordinator.checkAndStartUpdateIfNeeded()
        ShadowLooper.idleMainLooper()
        assertTrue(fakeManager.isConfirmationDialogVisible)

        // Simulate user declining the flexible update dialog
        fakeManager.userRejectsUpdate()
        coordinator.handleUpdateFlowResult(Activity.RESULT_CANCELED)
        assertEquals(fakeNowMillis, prefs.getLastFlexibleUpdateDeclinedTimeMillis())
        assertEquals(InAppUpdateUiState.Idle, coordinator.updateState.value)

        // New session within 24h cooldown should NOT prompt flexible update again
        val secondFakeManager = FakeAppUpdateManager(context)
        secondFakeManager.setUpdateAvailable(999, AppUpdateType.FLEXIBLE)
        secondFakeManager.setUpdatePriority(0)
        val secondSessionCoordinator = PlayInAppUpdateCoordinator(secondFakeManager, prefs) {
            fakeNowMillis + 60_000L
        }
        secondSessionCoordinator.registerUpdateLauncher(RecordingLauncher())
        secondSessionCoordinator.checkAndStartUpdateIfNeeded()
        ShadowLooper.idleMainLooper()

        assertFalse(secondFakeManager.isConfirmationDialogVisible)
        assertNull(
            secondSessionCoordinator.determineDesiredUpdateType(secondFakeManager.appUpdateInfo.result)
        )

        // After 24h cooldown expires, flexible update can be prompted again
        val afterCooldownCoordinator = PlayInAppUpdateCoordinator(secondFakeManager, prefs) {
            fakeNowMillis + PlayInAppUpdateCoordinator.FLEXIBLE_DECLINE_COOLDOWN_MILLIS + 1_000L
        }
        assertEquals(
            AppUpdateType.FLEXIBLE,
            afterCooldownCoordinator.determineDesiredUpdateType(secondFakeManager.appUpdateInfo.result)
        )
    }

    @Test
    fun onResumeCheck_detectsAlreadyDownloadedFlexibleUpdate() {
        val fakeManager = FakeAppUpdateManager(context)
        fakeManager.setUpdateAvailable(999, AppUpdateType.FLEXIBLE)
        val coordinator = PlayInAppUpdateCoordinator(fakeManager, prefs) { fakeNowMillis }
        val launcher = RecordingLauncher()
        coordinator.registerUpdateLauncher(launcher)

        coordinator.checkAndStartUpdateIfNeeded()
        ShadowLooper.idleMainLooper()
        fakeManager.userAcceptsUpdate()
        fakeManager.downloadStarts()
        fakeManager.downloadCompletes()
        ShadowLooper.idleMainLooper()

        // Simulate a fresh coordinator after activity recreation on resume
        val resumedCoordinator = PlayInAppUpdateCoordinator(fakeManager, prefs) { fakeNowMillis }
        resumedCoordinator.onResumeCheck()
        ShadowLooper.idleMainLooper()

        assertEquals(InAppUpdateUiState.ReadyToInstall, resumedCoordinator.updateState.value)
        assertFalse(fakeManager.isImmediateFlowVisible)
        AppUpdateManagerFactory.create(context)
    }

    private class RecordingLauncher : ActivityResultLauncher<IntentSenderRequest>() {
        override val contract =
            androidx.activity.result.contract.ActivityResultContracts.StartIntentSenderForResult()

        override fun launch(input: IntentSenderRequest, options: ActivityOptionsCompat?) = Unit

        override fun unregister() = Unit
    }
}
