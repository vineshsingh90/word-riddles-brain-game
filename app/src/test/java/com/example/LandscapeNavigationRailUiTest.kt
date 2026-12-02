package com.example

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.getBoundsInRoot
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36], qualifiers = "w800dp-h360dp-land")
class LandscapeNavigationRailUiTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun mainActivity_landscape_usesSideNavigationRail_andSwitchesDestinations() {
        composeRule.onNodeWithTag("animated_splash_screen").assertIsDisplayed().performClick()
        composeRule.waitForIdle()

        composeRule.onNodeWithTag("nav_tab_play").assertIsDisplayed()
        composeRule.onNodeWithTag("nav_tab_stats").assertIsDisplayed()
        composeRule.onNodeWithTag("nav_tab_profile").assertIsDisplayed()
        composeRule.onNodeWithTag("nav_tab_settings").assertIsDisplayed()

        // Verify navigation tabs sit in a vertical NavigationRail on the left
        val playTabBounds = composeRule.onNodeWithTag("nav_tab_play").getBoundsInRoot()
        val settingsTabBounds = composeRule.onNodeWithTag("nav_tab_settings").getBoundsInRoot()
        assertTrue(
            "Expected NavigationRail items stacked vertically (play=$playTabBounds, settings=$settingsTabBounds)",
            playTabBounds.bottom <= settingsTabBounds.top
        )

        composeRule.onNodeWithTag("nav_tab_stats").performClick()
        composeRule.onNodeWithText("Brain IQ & Mastery").assertIsDisplayed()

        composeRule.onNodeWithTag("nav_tab_profile").performClick()
        composeRule.onNodeWithText("Player Profile").assertIsDisplayed()

        composeRule.onNodeWithTag("nav_tab_settings").performClick()
        composeRule.onNodeWithText("Eye-Safe Appearance").assertIsDisplayed()
    }
}
