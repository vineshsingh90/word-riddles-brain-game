package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.Backspace
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.FastForward
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.PlayCircle
import androidx.compose.material.icons.rounded.Shuffle
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.ads.RewardAdPlacement
import com.example.model.InteractiveMechanic
import com.example.model.InteractiveOption
import com.example.model.PuzzleType
import com.example.ui.components.CoinPill
import com.example.ui.components.DifficultyChip
import com.example.ui.components.ThemeToggleIconButton
import com.example.ui.theme.IndigoDeep
import com.example.ui.theme.WordRiddlesTheme
import com.example.ui.viewmodel.ActivePuzzleState
import com.example.ui.viewmodel.GameViewModel
import com.example.ui.viewmodel.SolvedModalState
import kotlin.math.roundToInt

@Composable
fun PlayScreen(
    puzzleState: ActivePuzzleState,
    coins: Long,
    hapticsEnabled: Boolean,
    isDarkTheme: Boolean,
    largeRiddleText: Boolean,
    loadingRewardAdPlacement: RewardAdPlacement? = null,
    onToggleTheme: () -> Unit,
    onBack: () -> Unit,
    onTapAvailableTile: (Int) -> Unit,
    onTapPlacedSlot: (Int) -> Unit,
    onClearPlaced: () -> Unit,
    onShuffleTiles: () -> Unit,
    onSubmitQuizOption: (String) -> Unit,
    onTapInteractiveOption: (InteractiveOption) -> Unit,
    onUseRevealHint: () -> Unit,
    onUseClueHint: () -> Unit,
    onUseSkipLevel: () -> Unit,
    onNextLevel: (String) -> Unit
) {
    val haptics = LocalHapticFeedback.current
    val shakeOffset = remember { Animatable(0f) }
    val colors = WordRiddlesTheme.colors

    BackHandler(onBack = onBack)

    LaunchedEffect(puzzleState.shakeTrigger) {
        if (puzzleState.shakeTrigger > 0) {
            if (hapticsEnabled) haptics.performHapticFeedback(HapticFeedbackType.LongPress)
            for (delta in listOf(-14f, 14f, -10f, 10f, -5f, 0f)) {
                shakeOffset.animateTo(delta, animationSpec = tween(45))
            }
        }
    }

    LaunchedEffect(puzzleState.solvedModal) {
        if (puzzleState.solvedModal != null && hapticsEnabled) {
            haptics.performHapticFeedback(HapticFeedbackType.LongPress)
        }
    }

    BoxWithConstraints(
        contentAlignment = Alignment.TopCenter,
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(colors.playGradientColors))
            .safeDrawingPadding()
    ) {
        val isLandscapeSplit = maxWidth >= 600.dp && maxWidth > maxHeight * 1.05f
        val isCompactHeight = maxHeight < 480.dp

        Column(
            modifier = Modifier
                .widthIn(max = if (isLandscapeSplit) 1120.dp else 680.dp)
                .fillMaxSize()
                .padding(
                    horizontal = if (isLandscapeSplit) 20.dp else 18.dp,
                    vertical = if (isLandscapeSplit) 8.dp else 12.dp
                )
        ) {
            // Top Arena Bar with Back, Title, Coin Pill & Top-Right Theme Toggle
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .clip(RoundedCornerShape(14.dp))
                        .background(colors.playControlBg)
                        .testTag("play_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "Back to Home",
                        tint = colors.playHeaderOnBg
                    )
                }

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 8.dp)
                ) {
                    Text(
                        text = if (puzzleState.isDailyChallenge) {
                            "DAILY CHALLENGE"
                        } else {
                            "LEVEL ${puzzleState.level.number}"
                        },
                        style = MaterialTheme.typography.labelMedium,
                        color = if (colors.isDark) colors.amberAccent else MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = puzzleState.level.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = colors.playHeaderOnBg,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                CoinPill(coins = coins)
                Spacer(modifier = Modifier.width(6.dp))
                ThemeToggleIconButton(
                    isDarkTheme = isDarkTheme,
                    onToggle = onToggleTheme,
                    containerColor = colors.playControlBg,
                    iconTint = if (colors.isDark) colors.amberAccent else colors.playHeaderOnBg
                )
            }

            Spacer(modifier = Modifier.height(if (isLandscapeSplit) 10.dp else 14.dp))

            if (isLandscapeSplit) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(18.dp),
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .weight(0.48f)
                            .fillMaxHeight()
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center,
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth()
                                .verticalScroll(rememberScrollState())
                        ) {
                            RiddlePromptCard(
                                puzzleState = puzzleState,
                                largeRiddleText = largeRiddleText,
                                shakeOffsetPx = shakeOffset.value.roundToInt(),
                                compact = isCompactHeight
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        HintActionBar(
                            puzzleState = puzzleState,
                            coins = coins,
                            loadingRewardAdPlacement = loadingRewardAdPlacement,
                            onUseRevealHint = onUseRevealHint,
                            onUseClueHint = onUseClueHint,
                            onUseSkipLevel = onUseSkipLevel
                        )
                    }

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .weight(0.52f)
                            .fillMaxHeight()
                            .verticalScroll(rememberScrollState())
                    ) {
                        PuzzleBoardSection(
                            puzzleState = puzzleState,
                            hapticsEnabled = hapticsEnabled,
                            useTwoColumnQuiz = true,
                            onTapPlacedSlot = onTapPlacedSlot,
                            onTapAvailableTile = onTapAvailableTile,
                            onClearPlaced = onClearPlaced,
                            onShuffleTiles = onShuffleTiles,
                            onSubmitQuizOption = onSubmitQuizOption,
                            onTapInteractiveOption = onTapInteractiveOption
                        )
                    }
                }
            } else {
                // Portrait / narrow layout
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                ) {
                    RiddlePromptCard(
                        puzzleState = puzzleState,
                        largeRiddleText = largeRiddleText,
                        shakeOffsetPx = shakeOffset.value.roundToInt(),
                        compact = false
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    PuzzleBoardSection(
                        puzzleState = puzzleState,
                        hapticsEnabled = hapticsEnabled,
                        useTwoColumnQuiz = false,
                        onTapPlacedSlot = onTapPlacedSlot,
                        onTapAvailableTile = onTapAvailableTile,
                        onClearPlaced = onClearPlaced,
                        onShuffleTiles = onShuffleTiles,
                        onSubmitQuizOption = onSubmitQuizOption,
                        onTapInteractiveOption = onTapInteractiveOption
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))
                HintActionBar(
                    puzzleState = puzzleState,
                    coins = coins,
                    loadingRewardAdPlacement = loadingRewardAdPlacement,
                    onUseRevealHint = onUseRevealHint,
                    onUseClueHint = onUseClueHint,
                    onUseSkipLevel = onUseSkipLevel
                )
            }
        }

        // Victory Celebration Dialog
        puzzleState.solvedModal?.let { solved ->
            VictoryDialog(
                solved = solved,
                isCompactHeight = isCompactHeight,
                onNextLevel = {
                    val nextId = solved.nextLevelId
                    if (nextId != null) onNextLevel(nextId) else onBack()
                },
                onBackHome = onBack
            )
        }
    }
}

@Composable
private fun RiddlePromptCard(
    puzzleState: ActivePuzzleState,
    largeRiddleText: Boolean,
    shakeOffsetPx: Int,
    compact: Boolean
) {
    val colors = WordRiddlesTheme.colors
    Card(
        shape = RoundedCornerShape(26.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = if (colors.isDark) 2.dp else 6.dp),
        modifier = Modifier
            .fillMaxWidth()
            .offset { IntOffset(shakeOffsetPx, 0) }
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(if (compact) 16.dp else 22.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(
                        text = puzzleState.level.type.label,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
                DifficultyChip(difficulty = puzzleState.level.difficulty)
            }

            Spacer(modifier = Modifier.height(if (compact) 12.dp else 18.dp))

            val promptStyle = if (largeRiddleText) {
                MaterialTheme.typography.headlineMedium.copy(
                    fontSize = 23.sp,
                    lineHeight = 32.sp
                )
            } else {
                MaterialTheme.typography.headlineMedium.copy(lineHeight = 29.sp)
            }

            Text(
                text = puzzleState.level.prompt,
                style = promptStyle,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center
            )

            AnimatedVisibility(
                visible = puzzleState.clueRevealed,
                enter = fadeIn() + slideInVertically()
            ) {
                Surface(
                    color = colors.amberContainer,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 14.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Lightbulb,
                            contentDescription = "Clue",
                            tint = colors.amberAccent,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Clue: ${puzzleState.level.clue}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = colors.onAmberContainer
                        )
                    }
                }
            }

            if (puzzleState.feedbackMessage != null) {
                val isHintConfirmation = puzzleState.feedbackMessage.contains("revealed", ignoreCase = true) ||
                    puzzleState.feedbackMessage.contains("unlocked", ignoreCase = true) ||
                    puzzleState.feedbackMessage.contains("Eliminated", ignoreCase = true) ||
                    puzzleState.feedbackMessage.contains("selected", ignoreCase = true) ||
                    puzzleState.feedbackMessage.contains("Removed", ignoreCase = true)
                Spacer(modifier = Modifier.height(12.dp))
                Surface(
                    color = if (isHintConfirmation) colors.mintContainer else colors.coralContainer,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = puzzleState.feedbackMessage,
                        style = MaterialTheme.typography.labelLarge,
                        color = if (isHintConfirmation) colors.onMintContainer else colors.onCoralContainer,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(10.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun PuzzleBoardSection(
    puzzleState: ActivePuzzleState,
    hapticsEnabled: Boolean,
    useTwoColumnQuiz: Boolean,
    onTapPlacedSlot: (Int) -> Unit,
    onTapAvailableTile: (Int) -> Unit,
    onClearPlaced: () -> Unit,
    onShuffleTiles: () -> Unit,
    onSubmitQuizOption: (String) -> Unit,
    onTapInteractiveOption: (InteractiveOption) -> Unit
) {
    val haptics = LocalHapticFeedback.current
    when (puzzleState.level.type) {
        PuzzleType.WORD_RIDDLE -> {
            WordRiddleBoard(
                puzzleState = puzzleState,
                onTapPlacedSlot = { idx ->
                    if (hapticsEnabled) haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    onTapPlacedSlot(idx)
                },
                onTapAvailableTile = { id ->
                    if (hapticsEnabled) haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    onTapAvailableTile(id)
                },
                onClearPlaced = onClearPlaced,
                onShuffleTiles = onShuffleTiles
            )
        }

        PuzzleType.TRICKY_QUIZ -> {
            TrickyQuizBoard(
                puzzleState = puzzleState,
                useTwoColumns = useTwoColumnQuiz && puzzleState.level.options.size >= 4,
                onSubmitOption = { opt ->
                    if (hapticsEnabled) haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    onSubmitQuizOption(opt)
                }
            )
        }

        PuzzleType.BRAIN_INTERACTIVE -> {
            BrainInteractiveBoard(
                puzzleState = puzzleState,
                onTapInteractive = { opt ->
                    if (hapticsEnabled) haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    onTapInteractiveOption(opt)
                }
            )
        }
    }
}

@Composable
private fun HintActionBar(
    puzzleState: ActivePuzzleState,
    coins: Long,
    loadingRewardAdPlacement: RewardAdPlacement?,
    onUseRevealHint: () -> Unit,
    onUseClueHint: () -> Unit,
    onUseSkipLevel: () -> Unit
) {
    val hasCoinsForLetter = coins >= GameViewModel.COST_REVEAL_LETTER
    val hasCoinsForClue = coins >= GameViewModel.COST_CLUE
    val hasCoinsForSolve = coins >= GameViewModel.COST_SKIP
    val anyAdLoading = loadingRewardAdPlacement != null
    val isLoadingLetterAd = loadingRewardAdPlacement == RewardAdPlacement.LETTER
    val isLoadingClueAd = loadingRewardAdPlacement == RewardAdPlacement.CLUE
    val isLoadingSolveAd = loadingRewardAdPlacement == RewardAdPlacement.SOLVE

    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        HintActionButton(
            icon = if (hasCoinsForLetter) Icons.Rounded.Visibility else Icons.Rounded.PlayCircle,
            label = when {
                isLoadingLetterAd -> "Ad..."
                puzzleState.level.type == PuzzleType.WORD_RIDDLE -> "Letter"
                else -> "1 Option"
            },
            subtitle = when {
                isLoadingLetterAd -> "Loading"
                hasCoinsForLetter -> "${GameViewModel.COST_REVEAL_LETTER} coins"
                else -> "Watch Ad"
            },
            enabled = !anyAdLoading,
            onClick = onUseRevealHint,
            testTag = "hint_reveal_button",
            modifier = Modifier.weight(1f)
        )
        HintActionButton(
            icon = if (hasCoinsForClue || puzzleState.clueRevealed) Icons.Rounded.Lightbulb else Icons.Rounded.PlayCircle,
            label = if (isLoadingClueAd) "Ad..." else "Clue",
            subtitle = when {
                isLoadingClueAd -> "Loading"
                hasCoinsForClue || puzzleState.clueRevealed -> "${GameViewModel.COST_CLUE} coins"
                else -> "Watch Ad"
            },
            enabled = !puzzleState.clueRevealed && !anyAdLoading,
            onClick = onUseClueHint,
            testTag = "hint_clue_button",
            modifier = Modifier.weight(1f)
        )
        HintActionButton(
            icon = if (hasCoinsForSolve) Icons.Rounded.FastForward else Icons.Rounded.PlayCircle,
            label = if (isLoadingSolveAd) "Ad..." else "Solve",
            subtitle = when {
                isLoadingSolveAd -> "Loading"
                hasCoinsForSolve -> "${GameViewModel.COST_SKIP} coins"
                else -> "Watch Ad"
            },
            enabled = !anyAdLoading,
            onClick = onUseSkipLevel,
            testTag = "hint_skip_button",
            modifier = Modifier.weight(1f)
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun WordRiddleBoard(
    puzzleState: ActivePuzzleState,
    onTapPlacedSlot: (Int) -> Unit,
    onTapAvailableTile: (Int) -> Unit,
    onClearPlaced: () -> Unit,
    onShuffleTiles: () -> Unit
) {
    val colors = WordRiddlesTheme.colors
    val tileMap = remember(puzzleState.availableTiles) {
        puzzleState.availableTiles.associateBy { it.id }
    }

    // Answer Slots
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        puzzleState.placedTileIds.forEachIndexed { index, tileId ->
            val char = tileId?.let { tileMap[it]?.char }
            val isLocked = index in puzzleState.lockedIndices
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = when {
                    isLocked -> colors.mintContainer
                    char != null -> colors.amberAccent
                    else -> colors.tileEmptySlotBg
                },
                border = BorderStroke(
                    width = 2.dp,
                    color = when {
                        isLocked -> colors.mintAccent
                        char != null -> colors.onTileSurface.copy(alpha = 0.25f)
                        else -> colors.tileBorder
                    }
                ),
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .clickable(enabled = char != null && !isLocked) { onTapPlacedSlot(index) }
                    .testTag("answer_slot_$index")
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = char?.toString() ?: "",
                        style = MaterialTheme.typography.headlineMedium,
                        color = if (isLocked) colors.onMintContainer else IndigoDeep
                    )
                }
            }
        }
    }

    Spacer(modifier = Modifier.height(18.dp))

    // Scrambled Letter Tile Tray
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        puzzleState.availableTiles.forEach { tile ->
            val isUsed = puzzleState.placedTileIds.contains(tile.id)
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = if (isUsed) colors.tileEmptySlotBg.copy(alpha = 0.5f) else colors.tileSurface,
                border = BorderStroke(
                    width = 1.dp,
                    color = if (isUsed) Color.Transparent else colors.tileBorder
                ),
                shadowElevation = if (isUsed || colors.isDark) 0.dp else 3.dp,
                modifier = Modifier
                    .size(50.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .clickable(enabled = !isUsed) { onTapAvailableTile(tile.id) }
                    .testTag("letter_tile_${tile.id}")
            ) {
                Box(contentAlignment = Alignment.Center) {
                    if (!isUsed) {
                        Text(
                            text = tile.char.toString(),
                            style = MaterialTheme.typography.headlineMedium,
                            color = colors.onTileSurface
                        )
                    }
                }
            }
        }
    }

    Spacer(modifier = Modifier.height(14.dp))

    Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        OutlinedButton(
            onClick = onClearPlaced,
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, colors.tileBorder),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = colors.playHeaderOnBg),
            modifier = Modifier
                .weight(1f)
                .height(48.dp)
                .testTag("clear_tiles_button")
        ) {
            Icon(Icons.AutoMirrored.Rounded.Backspace, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text("Clear")
        }
        OutlinedButton(
            onClick = onShuffleTiles,
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, colors.tileBorder),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = colors.playHeaderOnBg),
            modifier = Modifier
                .weight(1f)
                .height(48.dp)
                .testTag("shuffle_tiles_button")
        ) {
            Icon(Icons.Rounded.Shuffle, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text("Shuffle")
        }
    }
}

@Composable
private fun TrickyQuizBoard(
    puzzleState: ActivePuzzleState,
    useTwoColumns: Boolean,
    onSubmitOption: (String) -> Unit
) {
    val indexedOptions = remember(puzzleState.level.id, puzzleState.level.options) {
        puzzleState.level.options.mapIndexed { idx, option -> idx to option }
    }

    if (useTwoColumns) {
        Column(
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            indexedOptions.chunked(2).forEach { rowItems ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    rowItems.forEach { (idx, option) ->
                        QuizOptionCard(
                            idx = idx,
                            option = option,
                            eliminated = option in puzzleState.eliminatedOptions,
                            onClick = { onSubmitOption(option) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                    if (rowItems.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    } else {
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            indexedOptions.forEach { (idx, option) ->
                QuizOptionCard(
                    idx = idx,
                    option = option,
                    eliminated = option in puzzleState.eliminatedOptions,
                    onClick = { onSubmitOption(option) },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Composable
private fun QuizOptionCard(
    idx: Int,
    option: String,
    eliminated: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = WordRiddlesTheme.colors
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = if (eliminated) colors.tileEmptySlotBg.copy(alpha = 0.6f) else colors.tileSurface,
        border = BorderStroke(1.dp, if (eliminated) Color.Transparent else colors.tileBorder),
        shadowElevation = if (eliminated || colors.isDark) 0.dp else 3.dp,
        modifier = modifier
            .minimumInteractiveComponentSize()
            .clip(RoundedCornerShape(18.dp))
            .clickable(enabled = !eliminated, onClick = onClick)
            .testTag("quiz_option_$idx")
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp)
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(32.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(
                        if (eliminated) colors.tileEmptySlotBg
                        else MaterialTheme.colorScheme.primaryContainer
                    )
            ) {
                Text(
                    text = ('A' + idx).toString(),
                    style = MaterialTheme.typography.labelLarge,
                    color = if (eliminated) {
                        MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
                    } else {
                        MaterialTheme.colorScheme.onPrimaryContainer
                    }
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = option,
                style = MaterialTheme.typography.titleMedium.copy(
                    textDecoration = if (eliminated) TextDecoration.LineThrough else TextDecoration.None
                ),
                color = if (eliminated) {
                    colors.onTileSurface.copy(alpha = 0.45f)
                } else {
                    colors.onTileSurface
                }
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun BrainInteractiveBoard(
    puzzleState: ActivePuzzleState,
    onTapInteractive: (InteractiveOption) -> Unit
) {
    val colors = WordRiddlesTheme.colors
    val mechanic = puzzleState.level.interactiveMechanic

    if (mechanic == InteractiveMechanic.TAP_SEQUENCE) {
        Surface(
            color = colors.amberContainer,
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 14.dp)
        ) {
            Text(
                text = "Progress: ${puzzleState.sequenceCompletedIds.size} / ${puzzleState.level.interactiveOptions.size}",
                style = MaterialTheme.typography.labelLarge,
                color = colors.onAmberContainer,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(10.dp)
            )
        }
    }

    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        puzzleState.level.interactiveOptions.forEach { option ->
            val isEliminated = option.id in puzzleState.eliminatedOptions
            val isCompletedInSeq = option.id in puzzleState.sequenceCompletedIds
            val isDecoyWinBtn = mechanic == InteractiveMechanic.HIDDEN_WORD_TAP && option.id.startsWith("decoy")

            val cardBg = when {
                isCompletedInSeq -> colors.mintContainer
                isEliminated -> colors.tileEmptySlotBg.copy(alpha = 0.55f)
                isDecoyWinBtn -> colors.amberAccent
                else -> colors.tileSurface
            }

            val textColor = when {
                isCompletedInSeq -> colors.onMintContainer
                isEliminated -> colors.onTileSurface.copy(alpha = 0.4f)
                isDecoyWinBtn -> IndigoDeep
                option.visualTintHex != null -> Color(option.visualTintHex)
                else -> colors.onTileSurface
            }

            Surface(
                shape = RoundedCornerShape(20.dp),
                color = cardBg,
                shadowElevation = if (isEliminated || colors.isDark) 0.dp else 4.dp,
                modifier = Modifier
                    .widthIn(min = 135.dp)
                    .minimumInteractiveComponentSize()
                    .clip(RoundedCornerShape(20.dp))
                    .border(
                        width = if (isCompletedInSeq) 2.dp else 1.dp,
                        color = when {
                            isCompletedInSeq -> colors.mintAccent
                            isEliminated -> Color.Transparent
                            else -> colors.tileBorder
                        },
                        shape = RoundedCornerShape(20.dp)
                    )
                    .clickable(enabled = !isEliminated && !isCompletedInSeq) {
                        onTapInteractive(option)
                    }
                    .testTag("interactive_opt_${option.id}")
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier.padding(horizontal = 18.dp, vertical = 18.dp)
                ) {
                    if (isCompletedInSeq) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = "Selected",
                            tint = colors.mintAccent,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                    }
                    Text(
                        text = option.label,
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontSize = (20f * option.fontSizeScale).sp,
                            fontWeight = FontWeight.Bold
                        ),
                        color = textColor,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}

@Composable
private fun HintActionButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    subtitle: String,
    enabled: Boolean,
    onClick: () -> Unit,
    testTag: String,
    modifier: Modifier = Modifier
) {
    val colors = WordRiddlesTheme.colors
    FilledTonalButton(
        onClick = onClick,
        enabled = enabled,
        shape = RoundedCornerShape(16.dp),
        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
        colors = ButtonDefaults.filledTonalButtonColors(
            containerColor = colors.amberContainer,
            contentColor = colors.onAmberContainer,
            disabledContainerColor = colors.tileEmptySlotBg.copy(alpha = 0.6f),
            disabledContentColor = colors.onTileSurface.copy(alpha = 0.45f)
        ),
        modifier = modifier
            .height(52.dp)
            .testTag(testTag)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(icon, contentDescription = null, modifier = Modifier.size(15.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelLarge,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelSmall,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun VictoryDialog(
    solved: SolvedModalState,
    isCompactHeight: Boolean,
    onNextLevel: () -> Unit,
    onBackHome: () -> Unit
) {
    val colors = WordRiddlesTheme.colors
    AlertDialog(
        onDismissRequest = {},
        containerColor = MaterialTheme.colorScheme.surface,
        title = {
            if (isCompactHeight) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_genius_trophy),
                        contentDescription = "Genius trophy celebration",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(56.dp)
                            .clip(RoundedCornerShape(16.dp))
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = when {
                            solved.usedSkip -> "Answer Revealed"
                            solved.alreadySolved -> "Solved Again!"
                            else -> "Brilliant!"
                        },
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            } else {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_genius_trophy),
                        contentDescription = "Genius trophy celebration",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(110.dp)
                            .clip(RoundedCornerShape(24.dp))
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = when {
                            solved.usedSkip -> "Answer Revealed"
                            solved.alreadySolved -> "Solved Again!"
                            else -> "Brilliant!"
                        },
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Center
                    )
                }
            }
        },
        text = {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
            ) {
                Surface(
                    color = colors.mintContainer,
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = "Answer: ${solved.level.answer}",
                        style = MaterialTheme.typography.titleMedium,
                        color = colors.onMintContainer,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = solved.level.explanation,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(12.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    if (solved.alreadySolved) {
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("victory_already_solved_badge")
                        ) {
                            Text(
                                text = "Already Solved • +0 Coins",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                    } else {
                        if (solved.coinsEarned > 0) {
                            Surface(color = colors.amberContainer, shape = RoundedCornerShape(50)) {
                                Text(
                                    text = "+${solved.coinsEarned} Coins",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = colors.onAmberContainer,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }
                        }
                        if (solved.iqGained > 0) {
                            Surface(color = MaterialTheme.colorScheme.primaryContainer, shape = RoundedCornerShape(50)) {
                                Text(
                                    text = "+${solved.iqGained} IQ",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = onNextLevel,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.testTag("victory_next_button")
            ) {
                Text(if (solved.nextLevelId != null) "Next Level" else "Back to Hub")
            }
        },
        dismissButton = {
            TextButton(
                onClick = onBackHome,
                modifier = Modifier.testTag("victory_home_button")
            ) {
                Text("Chapters")
            }
        }
    )
}
