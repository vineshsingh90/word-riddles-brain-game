package com.example.ui.viewmodel

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.local.AppPreferences
import com.example.data.local.GameDatabase
import com.example.data.local.ThemeMode
import com.example.data.repository.GameProgressRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class GameViewModelThemeTest {

    @Test
    fun appPreferences_andViewModel_persistThemeAndLargeText() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val prefs = AppPreferences(context)
        prefs.setThemeMode(ThemeMode.LIGHT)
        prefs.setLargeRiddleText(false)

        val db = Room.inMemoryDatabaseBuilder(context, GameDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        try {
            val vm = GameViewModel(GameProgressRepository(db.gameDao()), prefs)
            assertEquals(ThemeMode.LIGHT, vm.themeMode.value)
            assertFalse(vm.largeRiddleText.value)

            vm.toggleLightDarkTheme(isCurrentlyDark = false)
            assertEquals(ThemeMode.DARK, vm.themeMode.value)
            assertEquals(ThemeMode.DARK, prefs.getThemeMode())

            vm.toggleLightDarkTheme(isCurrentlyDark = true)
            assertEquals(ThemeMode.LIGHT, vm.themeMode.value)
            assertEquals(ThemeMode.LIGHT, prefs.getThemeMode())

            vm.setLargeRiddleText(true)
            assertTrue(vm.largeRiddleText.value)
            assertTrue(prefs.isLargeRiddleText())
        } finally {
            db.close()
        }
    }
}
