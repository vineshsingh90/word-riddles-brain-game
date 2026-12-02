package com.example

import android.os.Looper
import android.view.WindowInsetsController
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class MainActivityImmersiveModeTest {

    @Test
    fun mainActivity_enablesImmersiveTransientSystemBarsBehavior_andReappliesOnFocus() {
        val controller = Robolectric.buildActivity(MainActivity::class.java).setup()
        try {
            val activity = controller.get()
            shadowOf(Looper.getMainLooper()).idle()

            val compatController = WindowCompat.getInsetsController(activity.window, activity.window.decorView)
            assertEquals(
                WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE,
                compatController.systemBarsBehavior
            )

            val platformController = activity.window.insetsController!!
            assertEquals(
                WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE,
                platformController.systemBarsBehavior
            )

            val initialInsets = ViewCompat.getRootWindowInsets(activity.window.decorView)
            assertNotNull(initialInsets)
            assertFalse(initialInsets!!.isVisible(WindowInsetsCompat.Type.statusBars()))
            assertFalse(initialInsets.isVisible(WindowInsetsCompat.Type.navigationBars()))

            // Simulate system bars temporarily revealed and focus returning to MainActivity
            compatController.show(WindowInsetsCompat.Type.systemBars())
            shadowOf(Looper.getMainLooper()).idle()

            activity.onWindowFocusChanged(true)
            shadowOf(Looper.getMainLooper()).idle()

            assertEquals(
                WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE,
                compatController.systemBarsBehavior
            )
            val refocusedInsets = ViewCompat.getRootWindowInsets(activity.window.decorView)
            assertNotNull(refocusedInsets)
            assertFalse(refocusedInsets!!.isVisible(WindowInsetsCompat.Type.statusBars()))
            assertFalse(refocusedInsets.isVisible(WindowInsetsCompat.Type.navigationBars()))
        } finally {
            controller.pause().stop().destroy()
            shadowOf(Looper.getMainLooper()).idle()
        }
    }
}
