package com.example.ui.screens

import androidx.compose.ui.test.assertHeightIsEqualTo
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.getBoundsInRoot
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToNode
import androidx.compose.ui.unit.dp
import com.example.data.RiddleBank
import com.example.model.UserProfile
import com.example.ui.theme.WordRiddlesTheme
import com.example.ui.viewmodel.DailyCheckInUiState
import com.example.ui.viewmodel.DashboardUiState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class HomeScreenDailyCheckInUiTest {

    @get:Rule
    val composeRule = createComposeRule()

    private fun sampleDashboardState(): DashboardUiState.Success {
        val first = RiddleBank.levels.first()
        return DashboardUiState.Success(
            profile = UserProfile(coins = 160L, iqScore = 100L, streakCount = 1L),
            solvedRecords = emptyList(),
            solvedIds = emptySet(),
            dailyChallenge = RiddleBank.getDailyChallenge(),
            isDailyCompleted = false,
            nextUnsolvedLevel = first
        )
    }

    @Test
    fun dailyCheckInCard_whenClaimed_showsDayStreakAndClaimedBadge() {
        composeRule.setContent {
            WordRiddlesTheme(darkTheme = false) {
                HomeScreen(
                    state = sampleDashboardState(),
                    isDarkTheme = false,
                    onToggleTheme = {},
                    onPlayLevel = { _, _ -> },
                    dailyCheckInState = DailyCheckInUiState(
                        claimedToday = true,
                        streakDays = 3,
                        rewardCoins = 10L,
                        lastClaimedDate = "2026-11-23"
                    )
                )
            }
        }

        composeRule.waitForIdle()
        composeRule.onNodeWithTag("home_feed_list")
            .performScrollToNode(hasTestTag("daily_check_in_card"))
        composeRule.onNodeWithTag("daily_check_in_card").assertIsDisplayed()
        composeRule.onNodeWithText("Daily Check-In • Day 3").assertIsDisplayed()
        composeRule.onNodeWithText("+10 free coins added today").assertIsDisplayed()
        composeRule.onNodeWithTag("daily_check_in_claimed_badge").assertIsDisplayed()
        composeRule.onNodeWithText("Hint bank: Letter 15 • Clue 25 • Solve 50 coins").assertIsDisplayed()
    }

    @Test
    fun dailyCheckInCard_whenUnclaimed_showsClaimButtonAndInvokesCallback() {
        var claimClicks = 0
        composeRule.setContent {
            WordRiddlesTheme(darkTheme = false) {
                HomeScreen(
                    state = sampleDashboardState(),
                    isDarkTheme = false,
                    onToggleTheme = {},
                    onPlayLevel = { _, _ -> },
                    dailyCheckInState = DailyCheckInUiState(
                        claimedToday = false,
                        streakDays = 2,
                        rewardCoins = 10L,
                        lastClaimedDate = "2026-11-22"
                    ),
                    onClaimDailyCheckIn = { claimClicks++ }
                )
            }
        }

        composeRule.waitForIdle()
        composeRule.onNodeWithTag("home_feed_list")
            .performScrollToNode(hasTestTag("daily_check_in_card"))
        composeRule.onNodeWithTag("daily_check_in_card").assertIsDisplayed()
        composeRule.onNodeWithText("Daily Check-In • Day 3").assertIsDisplayed()
        composeRule.onNodeWithTag("daily_check_in_claim_button")
            .assertIsDisplayed()
            .assertIsEnabled()
            .performClick()
        assertEquals(1, claimClicks)
    }

    @Test
    fun homeScreen_bottomBannerAdPlaceholder_isPinnedAtBottomWith50DpHeightAndExpectedText() {
        composeRule.setContent {
            WordRiddlesTheme(darkTheme = false) {
                HomeScreen(
                    state = sampleDashboardState(),
                    isDarkTheme = false,
                    onToggleTheme = {},
                    onPlayLevel = { _, _ -> }
                )
            }
        }

        composeRule.waitForIdle()
        val bannerNode = composeRule.onNodeWithTag("home_banner_ad_placeholder")
        bannerNode.assertIsDisplayed()
        bannerNode.assertHeightIsEqualTo(50.dp)
        composeRule.onNodeWithText("Word Riddle Puzzle").assertIsDisplayed()

        val feedBounds = composeRule.onNodeWithTag("home_feed_list").getBoundsInRoot()
        val bannerBounds = bannerNode.getBoundsInRoot()
        assertTrue(
            "Expected banner ($bannerBounds) to be positioned below home feed ($feedBounds)",
            bannerBounds.top >= feedBounds.bottom
        )
    }
}
