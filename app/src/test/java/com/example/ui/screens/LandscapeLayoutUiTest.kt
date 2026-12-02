package com.example.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.getBoundsInRoot
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performScrollToNode
import androidx.compose.ui.unit.dp
import com.example.data.RiddleBank
import com.example.data.local.ThemeMode
import com.example.model.PuzzleType
import com.example.model.SolvedLevelRecord
import com.example.model.UserProfile
import com.example.ui.theme.WordRiddlesTheme
import com.example.ui.viewmodel.ActivePuzzleState
import com.example.ui.viewmodel.DailyCheckInUiState
import com.example.ui.viewmodel.DashboardUiState
import com.example.ui.viewmodel.LetterTile
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36], qualifiers = "w800dp-h360dp-land")
class LandscapeLayoutUiTest {

    @get:Rule
    val composeRule = createComposeRule()

    private fun sampleDashboardState(): DashboardUiState.Success {
        val first = RiddleBank.levels.first()
        return DashboardUiState.Success(
            profile = UserProfile(coins = 160L, iqScore = 120L, streakCount = 4L, solvedCount = 3L),
            solvedRecords = listOf(
                SolvedLevelRecord(
                    levelId = first.id,
                    levelTitle = first.title,
                    category = first.chapter.title,
                    attempts = 1
                )
            ),
            solvedIds = setOf(first.id),
            dailyChallenge = RiddleBank.getDailyChallenge(),
            isDailyCompleted = false,
            nextUnsolvedLevel = first
        )
    }

    @Test
    fun splashScreen_compactLandscape_rendersHorizontalLockupAndProgressBar() {
        composeRule.mainClock.autoAdvance = false

        composeRule.setContent {
            WordRiddlesTheme {
                Box(modifier = Modifier.size(800.dp, 360.dp)) {
                    AnimatedSplashScreen(
                        onSplashFinished = {},
                        splashDurationMs = 1850L
                    )
                }
            }
        }

        composeRule.mainClock.advanceTimeByFrame()
        composeRule.waitForIdle()
        composeRule.mainClock.advanceTimeBy(950L)
        composeRule.waitForIdle()

        composeRule.onNodeWithTag("animated_splash_screen").assertIsDisplayed()
        composeRule.onNodeWithTag("splash_emblem").assertIsDisplayed()
        composeRule.onNodeWithTag("splash_word_tiles").assertIsDisplayed()
        composeRule.onNodeWithTag("splash_title").assertIsDisplayed()
        composeRule.onNodeWithTag("splash_progress_bar").assertIsDisplayed()

        val emblemBounds = composeRule.onNodeWithTag("splash_emblem").getBoundsInRoot()
        val titleBounds = composeRule.onNodeWithTag("splash_title").getBoundsInRoot()
        assertTrue(
            "Expected emblem ($emblemBounds) to be to the left of title ($titleBounds) in landscape",
            emblemBounds.right <= titleBounds.left
        )
    }

    @Test
    fun playScreen_wordRiddleLandscape_displaysSplitPromptTilesAndHintsSimultaneously() {
        val level = RiddleBank.levels.first { it.type == PuzzleType.WORD_RIDDLE }
        val chars = level.answer.uppercase().filter { it.isLetter() }.toList()
        val puzzleState = ActivePuzzleState(
            level = level,
            levelDocId = level.id,
            isDailyChallenge = false,
            availableTiles = chars.mapIndexed { index, c -> LetterTile(id = index, char = c) },
            placedTileIds = List(chars.size) { null }
        )

        composeRule.setContent {
            WordRiddlesTheme(darkTheme = false) {
                Box(modifier = Modifier.size(800.dp, 360.dp)) {
                    PlayScreen(
                        puzzleState = puzzleState,
                        coins = 40L,
                        hapticsEnabled = false,
                        isDarkTheme = false,
                        largeRiddleText = false,
                        onToggleTheme = {},
                        onBack = {},
                        onTapAvailableTile = {},
                        onTapPlacedSlot = {},
                        onClearPlaced = {},
                        onShuffleTiles = {},
                        onSubmitQuizOption = {},
                        onTapInteractiveOption = {},
                        onUseRevealHint = {},
                        onUseClueHint = {},
                        onUseSkipLevel = {},
                        onNextLevel = {}
                    )
                }
            }
        }

        composeRule.waitForIdle()
        composeRule.onNodeWithText(level.prompt).assertIsDisplayed()
        composeRule.onNodeWithTag("answer_slot_0").assertIsDisplayed()
        composeRule.onNodeWithTag("letter_tile_0").assertIsDisplayed()
        composeRule.onNodeWithTag("hint_reveal_button").assertIsDisplayed()
        composeRule.onNodeWithTag("hint_clue_button").assertIsDisplayed()
        composeRule.onNodeWithTag("hint_skip_button").assertIsDisplayed()

        val promptBounds = composeRule.onNodeWithText(level.prompt).getBoundsInRoot()
        val letterTileBounds = composeRule.onNodeWithTag("letter_tile_0").getBoundsInRoot()
        val hintRevealBounds = composeRule.onNodeWithTag("hint_reveal_button").getBoundsInRoot()
        val hintSkipBounds = composeRule.onNodeWithTag("hint_skip_button").getBoundsInRoot()
        assertTrue(
            "Expected prompt ($promptBounds) in left pane beside tiles ($letterTileBounds)",
            promptBounds.right <= letterTileBounds.left
        )
        assertTrue(
            "Expected hint bar ($hintRevealBounds) below riddle prompt ($promptBounds)",
            hintRevealBounds.top >= promptBounds.bottom
        )
        assertTrue(
            "Expected hint bar ($hintSkipBounds) inside left pane beside tiles ($letterTileBounds)",
            hintSkipBounds.right <= letterTileBounds.left
        )
    }

    @Test
    fun playScreen_trickyQuizLandscape_rendersOptionsInTwoColumns() {
        val level = RiddleBank.levels.first { it.type == PuzzleType.TRICKY_QUIZ && it.options.size >= 4 }
        val puzzleState = ActivePuzzleState(
            level = level,
            levelDocId = level.id,
            isDailyChallenge = false
        )

        composeRule.setContent {
            WordRiddlesTheme(darkTheme = false) {
                Box(modifier = Modifier.size(800.dp, 360.dp)) {
                    PlayScreen(
                        puzzleState = puzzleState,
                        coins = 40L,
                        hapticsEnabled = false,
                        isDarkTheme = false,
                        largeRiddleText = false,
                        onToggleTheme = {},
                        onBack = {},
                        onTapAvailableTile = {},
                        onTapPlacedSlot = {},
                        onClearPlaced = {},
                        onShuffleTiles = {},
                        onSubmitQuizOption = {},
                        onTapInteractiveOption = {},
                        onUseRevealHint = {},
                        onUseClueHint = {},
                        onUseSkipLevel = {},
                        onNextLevel = {}
                    )
                }
            }
        }

        composeRule.waitForIdle()
        composeRule.onNodeWithTag("quiz_option_0").assertIsDisplayed()
        composeRule.onNodeWithTag("quiz_option_1").assertIsDisplayed()
        val opt0 = composeRule.onNodeWithTag("quiz_option_0").getBoundsInRoot()
        val opt1 = composeRule.onNodeWithTag("quiz_option_1").getBoundsInRoot()
        assertTrue(
            "Expected option 0 ($opt0) beside option 1 ($opt1) in two-column landscape grid",
            opt0.right <= opt1.left
        )
    }

    @Test
    fun homeScreen_landscape_rendersSideBySideDailyCardsAndTwoColumnChapters() {
        composeRule.setContent {
            WordRiddlesTheme(darkTheme = false) {
                Box(modifier = Modifier.size(800.dp, 360.dp)) {
                    HomeScreen(
                        state = sampleDashboardState(),
                        isDarkTheme = false,
                        onToggleTheme = {},
                        onPlayLevel = { _, _ -> },
                        dailyCheckInState = DailyCheckInUiState(
                            claimedToday = false,
                            streakDays = 1,
                            rewardCoins = 10L
                        )
                    )
                }
            }
        }

        composeRule.waitForIdle()
        composeRule.onNodeWithTag("featured_hero_card").assertIsDisplayed()
        composeRule.onNodeWithTag("play_next_level_button").assertIsDisplayed()

        composeRule.onNodeWithTag("home_feed_list")
            .performScrollToNode(hasTestTag("daily_check_in_card"))
        composeRule.onNodeWithTag("daily_challenge_card").assertIsDisplayed()
        composeRule.onNodeWithTag("daily_check_in_card").assertIsDisplayed()

        val dailyBounds = composeRule.onNodeWithTag("daily_challenge_card").getBoundsInRoot()
        val checkInBounds = composeRule.onNodeWithTag("daily_check_in_card").getBoundsInRoot()
        assertTrue(
            "Expected Daily Challenge ($dailyBounds) beside Daily Check-In ($checkInBounds)",
            dailyBounds.right <= checkInBounds.left
        )

        composeRule.onNodeWithTag("home_feed_list")
            .performScrollToNode(hasTestTag("chapter_card_classic_riddles"))
        composeRule.onNodeWithTag("chapter_card_classic_riddles").assertIsDisplayed()
        composeRule.onNodeWithTag("chapter_card_tricky_teasers").assertIsDisplayed()

        val ch1 = composeRule.onNodeWithTag("chapter_card_classic_riddles").getBoundsInRoot()
        val ch2 = composeRule.onNodeWithTag("chapter_card_tricky_teasers").getBoundsInRoot()
        assertTrue(
            "Expected chapter 1 ($ch1) beside chapter 2 ($ch2) in wide 2-column grid",
            ch1.right <= ch2.left
        )
    }

    @Test
    fun settingsScreen_landscape_rendersAppearanceBesideReadingFeedback() {
        composeRule.setContent {
            WordRiddlesTheme(darkTheme = false) {
                Box(modifier = Modifier.size(800.dp, 360.dp)) {
                    SettingsScreen(
                        state = sampleDashboardState(),
                        themeMode = ThemeMode.LIGHT,
                        isDarkTheme = false,
                        largeRiddleText = false,
                        onToggleTheme = {},
                        onSelectThemeMode = {},
                        onToggleLargeRiddleText = {},
                        onToggleHaptics = {},
                        onResetProgress = {}
                    )
                }
            }
        }

        composeRule.waitForIdle()
        composeRule.onNodeWithTag("settings_dark_mode_switch").assertIsDisplayed()
        composeRule.onNodeWithTag("large_text_switch").assertIsDisplayed()
        val darkBounds = composeRule.onNodeWithTag("settings_dark_mode_switch").getBoundsInRoot()
        val largeTextBounds = composeRule.onNodeWithTag("large_text_switch").getBoundsInRoot()
        assertTrue(
            "Expected Eye-Safe Appearance switch ($darkBounds) to the left of Reading & Feedback switch ($largeTextBounds)",
            darkBounds.right <= largeTextBounds.left
        )
    }
}
