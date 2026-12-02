package com.example.data.ads

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class AdServicesManifestTest {

    @Test
    fun `merged manifest excludes Privacy Sandbox AdServices permissions while keeping AdMob config`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val pm = context.packageManager

        val packageInfo = pm.getPackageInfo(
            context.packageName,
            PackageManager.GET_PERMISSIONS or PackageManager.GET_META_DATA
        )
        val requestedPermissions = packageInfo.requestedPermissions?.toSet().orEmpty()

        assertTrue(requestedPermissions.contains(Manifest.permission.INTERNET))
        assertTrue(requestedPermissions.contains(Manifest.permission.ACCESS_NETWORK_STATE))
        assertTrue(requestedPermissions.contains("com.google.android.gms.permission.AD_ID"))

        assertFalse(requestedPermissions.contains("android.permission.ACCESS_ADSERVICES_ATTRIBUTION"))
        assertFalse(requestedPermissions.contains("android.permission.ACCESS_ADSERVICES_TOPICS"))
        assertFalse(requestedPermissions.contains("android.permission.ACCESS_ADSERVICES_AD_ID"))

        val appInfo = pm.getApplicationInfo(context.packageName, PackageManager.GET_META_DATA)
        assertEquals(
            AdMobRewardAdCoordinator.ADMOB_APP_ID,
            appInfo.metaData?.getString("com.google.android.gms.ads.APPLICATION_ID")
        )
    }
}
