package com.example.ui.screens

import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.example.data.RiddleBank
import com.example.data.ads.RewardAdPlacement
import com.example.model.PuzzleType
import com.example.ui.theme.WordRiddlesTheme
import com.example.ui.viewmodel.ActivePuzzleState
import com.example.ui.viewmodel.LetterTile
import com.example.ui.viewmodel.SolvedModalState
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class PlayScreenRewardAdUiTest {

    @get:Rule
    val composeRule = createComposeRule()

    private fun samplePuzzleState(): ActivePuzzleState {
        val level = RiddleBank.levels.first { it.type == PuzzleType.WORD_RIDDLE }
        val chars = level.answer.uppercase().filter { it.isLetter() }.toList()
        return ActivePuzzleState(
            level = level,
            levelDocId = level.id,
            isDailyChallenge = false,
            availableTiles = chars.mapIndexed { index, c -> LetterTile(id = index, char = c) },
            placedTileIds = List(chars.size) { null }
        )
    }

    @Test
    fun hintButtons_when20Coins_show15CoinsForLetter_andWatchAdForClueAndSolve() {
        var revealClicks = 0
        var clueClicks = 0
        var solveClicks = 0
        val puzzle = samplePuzzleState()

        composeRule.setContent {
            WordRiddlesTheme(darkTheme = false) {
                PlayScreen(
                    puzzleState = puzzle,
                    coins = 20L,
                    hapticsEnabled = false,
                    isDarkTheme = false,
                    largeRiddleText = false,
                    loadingRewardAdPlacement = null,
                    onToggleTheme = {},
                    onBack = {},
                    onTapAvailableTile = {},
                    onTapPlacedSlot = {},
                    onClearPlaced = {},
                    onShuffleTiles = {},
                    onSubmitQuizOption = {},
                    onTapInteractiveOption = {},
                    onUseRevealHint = { revealClicks++ },
                    onUseClueHint = { clueClicks++ },
                    onUseSkipLevel = { solveClicks++ },
                    onNextLevel = {}
                )
            }
        }

        composeRule.waitForIdle()
        composeRule.onNodeWithTag("hint_reveal_button").assertIsDisplayed().assertIsEnabled()
        composeRule.onNodeWithTag("hint_clue_button").assertIsDisplayed().assertIsEnabled()
        composeRule.onNodeWithTag("hint_skip_button").assertIsDisplayed().assertIsEnabled()
        composeRule.onNodeWithText("15 coins").assertIsDisplayed()
        composeRule.onAllNodesWithText("Watch Ad").assertCountEquals(2)

        composeRule.onNodeWithTag("hint_reveal_button").performClick()
        composeRule.onNodeWithTag("hint_clue_button").performClick()
        composeRule.onNodeWithTag("hint_skip_button").performClick()

        assertEquals(1, revealClicks)
        assertEquals(1, clueClicks)
        assertEquals(1, solveClicks)
    }

    @Test
    fun hintButtons_when60Coins_showAllCoinCosts() {
        val puzzle = samplePuzzleState()

        composeRule.setContent {
            WordRiddlesTheme(darkTheme = false) {
                PlayScreen(
                    puzzleState = puzzle,
                    coins = 60L,
                    hapticsEnabled = false,
                    isDarkTheme = false,
                    largeRiddleText = false,
                    loadingRewardAdPlacement = null,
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

        composeRule.waitForIdle()
        composeRule.onNodeWithText("15 coins").assertIsDisplayed()
        composeRule.onNodeWithText("25 coins").assertIsDisplayed()
        composeRule.onNodeWithText("50 coins").assertIsDisplayed()
    }

    @Test
    fun hintButtons_whenCoinsBelow15_showWatchAdOnAllThreeButtons() {
        val puzzle = samplePuzzleState()

        composeRule.setContent {
            WordRiddlesTheme(darkTheme = false) {
                PlayScreen(
                    puzzleState = puzzle,
                    coins = 5L,
                    hapticsEnabled = false,
                    isDarkTheme = false,
                    largeRiddleText = false,
                    loadingRewardAdPlacement = null,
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

        composeRule.waitForIdle()
        composeRule.onNodeWithTag("hint_reveal_button").assertIsEnabled()
        composeRule.onNodeWithTag("hint_clue_button").assertIsEnabled()
        composeRule.onNodeWithTag("hint_skip_button").assertIsEnabled()
        composeRule.onAllNodesWithText("Watch Ad").assertCountEquals(3)
    }

    @Test
    fun hintButtons_whenLoadingClueAd_displaysLoadingOnClueAndDisablesButtons() {
        val puzzle = samplePuzzleState()

        composeRule.setContent {
            WordRiddlesTheme(darkTheme = false) {
                PlayScreen(
                    puzzleState = puzzle,
                    coins = 5L,
                    hapticsEnabled = false,
                    isDarkTheme = false,
                    largeRiddleText = false,
                    loadingRewardAdPlacement = RewardAdPlacement.CLUE,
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

        composeRule.waitForIdle()
        composeRule.onNodeWithTag("hint_reveal_button").assertIsNotEnabled()
        composeRule.onNodeWithTag("hint_clue_button").assertIsNotEnabled()
        composeRule.onNodeWithTag("hint_skip_button").assertIsNotEnabled()
        composeRule.onNodeWithText("Ad...").assertIsDisplayed()
        composeRule.onNodeWithText("Loading").assertIsDisplayed()
        composeRule.onNodeWithText("Letter").assertIsDisplayed()
        composeRule.onNodeWithText("Solve").assertIsDisplayed()
    }

    @Test
    fun victoryDialog_whenAlreadySolved_displaysZeroCoinBadgeAndNoExtraCoins() {
        val base = samplePuzzleState()
        val puzzle = base.copy(
            solvedModal = SolvedModalState(
                level = base.level,
                coinsEarned = 0,
                iqGained = 0,
                usedSkip = false,
                alreadySolved = true,
                nextLevelId = null
            )
        )

        composeRule.setContent {
            WordRiddlesTheme(darkTheme = false) {
                PlayScreen(
                    puzzleState = puzzle,
                    coins = 160L,
                    hapticsEnabled = false,
                    isDarkTheme = false,
                    largeRiddleText = false,
                    loadingRewardAdPlacement = null,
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

        composeRule.waitForIdle()
        composeRule.onNodeWithText("Solved Again!").assertIsDisplayed()
        composeRule.onNodeWithTag("victory_already_solved_badge").assertIsDisplayed()
        composeRule.onNodeWithText("Already Solved • +0 Coins").assertIsDisplayed()
        composeRule.onAllNodesWithText("+10 Coins").assertCountEquals(0)
        composeRule.onAllNodesWithText("+4 IQ").assertCountEquals(0)
    }
}
