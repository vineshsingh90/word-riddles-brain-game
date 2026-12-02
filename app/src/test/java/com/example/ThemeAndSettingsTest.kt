package com.example

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToNode
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ThemeAndSettingsTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun footerTabs_includeSettings_andHeaderThemeToggleSwitchesTheme() {
        composeRule.onNodeWithTag("animated_splash_screen").assertIsDisplayed().performClick()
        composeRule.waitForIdle()

        composeRule.onNodeWithTag("nav_tab_play").assertIsDisplayed()
        composeRule.onNodeWithTag("nav_tab_stats").assertIsDisplayed()
        composeRule.onNodeWithTag("nav_tab_profile").assertIsDisplayed()
        composeRule.onNodeWithTag("nav_tab_settings").assertIsDisplayed()

        composeRule.onNodeWithTag("header_app_launcher_icon").assertIsDisplayed()
        composeRule.onNodeWithTag("theme_toggle_button").assertIsDisplayed()

        // Navigate to Settings tab in footer
        composeRule.onNodeWithTag("nav_tab_settings").performClick()
        composeRule.onNodeWithTag("header_app_launcher_icon").assertIsDisplayed()
        composeRule.onNodeWithText("Eye-Safe Appearance").assertIsDisplayed()
        composeRule.onNodeWithTag("settings_dark_mode_switch").assertIsDisplayed()

        // Toggle theme via top-right header button
        composeRule.onNodeWithTag("theme_toggle_button").performClick()
        composeRule.onNodeWithText("Calm night slate active").assertIsDisplayed()

        composeRule.onNodeWithTag("theme_toggle_button").performClick()
        composeRule.onNodeWithText("Warm paper light active").assertIsDisplayed()

        // Scroll LazyColumn to Reading & Feedback controls and assert visibility
        composeRule.onNodeWithTag("settings_list")
            .performScrollToNode(hasTestTag("large_text_switch"))
        composeRule.onNodeWithTag("large_text_switch").assertIsDisplayed()
        composeRule.onNodeWithTag("haptics_switch").assertIsDisplayed()

        // Scroll to Community & Support links and assert all four rows are displayed
        composeRule.onNodeWithTag("settings_list")
            .performScrollToNode(hasTestTag("settings_support_email_row"))
        composeRule.onNodeWithTag("settings_rate_app_row").assertIsDisplayed()
        composeRule.onNodeWithTag("settings_share_app_row").assertIsDisplayed()
        composeRule.onNodeWithTag("settings_other_apps_row").assertIsDisplayed()
        composeRule.onNodeWithTag("settings_support_email_row").assertIsDisplayed()
        composeRule.onNodeWithText("My All Other Apps").assertIsDisplayed()
        composeRule.onNodeWithText("Support Email").assertIsDisplayed()
    }
}
