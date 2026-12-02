package com.example.ui.screens

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.example.ui.theme.WordRiddlesTheme
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class SplashScreenUiTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun splashScreen_rendersAnimatedHeroElements_andAutoFinishesAfterDuration() {
        var finished = false
        composeRule.mainClock.autoAdvance = false

        composeRule.setContent {
            WordRiddlesTheme {
                AnimatedSplashScreen(
                    onSplashFinished = { finished = true },
                    splashDurationMs = 1850L
                )
            }
        }

        // Flush initial composition so LaunchedEffect starts its staggered choreography
        composeRule.mainClock.advanceTimeByFrame()
        composeRule.waitForIdle()

        // Advance past staggered emblem, W-O-R-D tile & title entrance animations (without finishing splash yet)
        composeRule.mainClock.advanceTimeBy(950L)
        composeRule.waitForIdle()

        composeRule.onNodeWithTag("animated_splash_screen").assertIsDisplayed()
        composeRule.onNodeWithTag("splash_emblem").assertIsDisplayed()
        composeRule.onNodeWithTag("splash_word_tiles").assertIsDisplayed()
        composeRule.onNodeWithTag("splash_title").assertIsDisplayed()
        composeRule.onNodeWithTag("splash_progress_bar").assertIsDisplayed()
        composeRule.onNodeWithText("RIDDLES").assertIsDisplayed()
        composeRule.onNodeWithText("Decode • Think • Conquer").assertIsDisplayed()

        // Advance past total splash duration -> triggers finish callback
        composeRule.mainClock.advanceTimeBy(1050L)
        composeRule.waitForIdle()
        assertTrue(finished)
    }

    @Test
    fun splashScreen_tapToSkip_triggersFinishImmediately() {
        var finished = false
        composeRule.mainClock.autoAdvance = false

        composeRule.setContent {
            WordRiddlesTheme {
                AnimatedSplashScreen(
                    onSplashFinished = { finished = true },
                    splashDurationMs = 1850L
                )
            }
        }

        composeRule.mainClock.advanceTimeBy(100L)
        composeRule.onNodeWithTag("animated_splash_screen").performClick()
        assertTrue(finished)
    }
}
