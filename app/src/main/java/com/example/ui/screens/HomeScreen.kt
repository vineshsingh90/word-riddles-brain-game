package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CardGiftcard
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.RiddleBank
import com.example.model.ChapterId
import com.example.model.RiddleLevel
import com.example.ui.components.AppScreenHeader
import com.example.ui.components.ChapterLevelsSheet
import com.example.ui.components.ChapterPackCard
import com.example.ui.components.CoinPill
import com.example.ui.components.DifficultyChip
import com.example.ui.components.IqPill
import com.example.ui.components.StreakPill
import com.example.ui.components.chapterGradient
import com.example.ui.theme.IndigoDeep
import com.example.ui.theme.WordRiddlesTheme
import com.example.ui.viewmodel.DailyCheckInUiState
import com.example.ui.viewmodel.DashboardUiState

@Composable
fun HomeScreen(
    state: DashboardUiState,
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit,
    onPlayLevel: (levelId: String, isDaily: Boolean) -> Unit,
    dailyCheckInState: DailyCheckInUiState = DailyCheckInUiState(),
    onClaimDailyCheckIn: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    var selectedChapterForSheet by remember { mutableStateOf<ChapterId?>(null) }
    val colors = WordRiddlesTheme.colors

    when (state) {
        is DashboardUiState.Loading -> {
            Box(
                contentAlignment = Alignment.Center,
                modifier = modifier.fillMaxSize()
            ) {
                CircularProgressIndicator()
            }
        }

        is DashboardUiState.Error -> {
            Box(
                contentAlignment = Alignment.Center,
                modifier = modifier
                    .fillMaxSize()
                    .padding(24.dp)
            ) {
                Text(
                    text = state.message,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.error
                )
            }
        }

        is DashboardUiState.Success -> {
            val profile = state.profile
            val nextLevel = state.nextUnsolvedLevel

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = modifier.fillMaxSize()
            ) {
                BoxWithConstraints(
                    contentAlignment = Alignment.TopCenter,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                ) {
                    val isWide = maxWidth >= 640.dp
                    val isHeroSplit = maxWidth >= 600.dp

                LazyColumn(
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier
                        .widthIn(max = if (isWide) 1080.dp else 680.dp)
                        .fillMaxSize()
                        .testTag("home_feed_list")
                ) {
                    // Header with App Launcher Icon (Left), Player Name & Theme Toggle (Right)
                    item {
                        Column(modifier = Modifier.fillMaxWidth()) {
                            AppScreenHeader(
                                title = "Hello, ${profile.displayName.substringBefore(' ')}",
                                isDarkTheme = isDarkTheme,
                                onToggleTheme = onToggleTheme
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                CoinPill(coins = profile.coins)
                                StreakPill(streak = profile.streakCount)
                                IqPill(iqScore = profile.iqScore)
                            }
                        }
                    }

                    // Featured Continue Playing Hero Card
                    item {
                        FeaturedHeroCard(
                            nextLevel = nextLevel,
                            solvedClassicCount = state.solvedIds.count { !it.startsWith("daily_") },
                            totalClassicCount = RiddleBank.levels.size,
                            isSplitHorizontal = isHeroSplit,
                            onPlayNext = { onPlayLevel(nextLevel.id, false) }
                        )
                    }

                    // Daily Brain Challenge + Daily Check-In (side-by-side when wide)
                    if (isWide) {
                        item {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(16.dp),
                                verticalAlignment = Alignment.Top,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                DailyBrainChallengeCard(
                                    isDone = state.isDailyCompleted,
                                    streakCount = profile.streakCount,
                                    onClick = { onPlayLevel(state.dailyChallenge.id, true) },
                                    modifier = Modifier.weight(1f)
                                )
                                DailyCheckInCard(
                                    checkIn = dailyCheckInState,
                                    onClaim = onClaimDailyCheckIn,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    } else {
                        item {
                            DailyBrainChallengeCard(
                                isDone = state.isDailyCompleted,
                                streakCount = profile.streakCount,
                                onClick = { onPlayLevel(state.dailyChallenge.id, true) },
                                modifier = Modifier.fillMaxWidth()
                            )
                        }

                        item {
                            DailyCheckInCard(
                                checkIn = dailyCheckInState,
                                onClaim = onClaimDailyCheckIn,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }

                    // Chapter Packs Section Header
                    item {
                        Text(
                            text = "Riddle Chapters",
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }

                    if (isWide) {
                        items(
                            items = RiddleBank.chapters.chunked(2),
                            key = { pair -> pair.joinToString("_") { it.name } }
                        ) { rowChapters ->
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(14.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                rowChapters.forEach { chapter ->
                                    val chapterLevels = remember(chapter) { RiddleBank.levelsForChapter(chapter) }
                                    val solvedCount = chapterLevels.count { state.solvedIds.contains(it.id) }
                                    ChapterPackCard(
                                        chapter = chapter,
                                        solvedInChapter = solvedCount,
                                        totalInChapter = chapterLevels.size,
                                        accentGradient = chapterGradient(chapter),
                                        onClick = { selectedChapterForSheet = chapter },
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                                if (rowChapters.size == 1) {
                                    Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    } else {
                        items(RiddleBank.chapters, key = { it.name }) { chapter ->
                            val chapterLevels = remember(chapter) { RiddleBank.levelsForChapter(chapter) }
                            val solvedCount = chapterLevels.count { state.solvedIds.contains(it.id) }
                            ChapterPackCard(
                                chapter = chapter,
                                solvedInChapter = solvedCount,
                                totalInChapter = chapterLevels.size,
                                accentGradient = chapterGradient(chapter),
                                onClick = { selectedChapterForSheet = chapter }
                            )
                        }
                    }
                }
                }

                HomeBannerAdPlaceholder(
                    modifier = Modifier.fillMaxWidth()
                )
            }

            selectedChapterForSheet?.let { chapter ->
                val levels = remember(chapter) { RiddleBank.levelsForChapter(chapter) }
                ChapterLevelsSheet(
                    chapter = chapter,
                    levels = levels,
                    solvedIds = state.solvedIds,
                    onSelectLevel = { level ->
                        selectedChapterForSheet = null
                        onPlayLevel(level.id, false)
                    },
                    onDismiss = { selectedChapterForSheet = null }
                )
            }
        }
    }
}

@Composable
private fun FeaturedHeroCard(
    nextLevel: RiddleLevel,
    solvedClassicCount: Int,
    totalClassicCount: Int,
    isSplitHorizontal: Boolean,
    onPlayNext: () -> Unit
) {
    val colors = WordRiddlesTheme.colors
    Card(
        shape = RoundedCornerShape(26.dp),
        border = BorderStroke(1.dp, colors.heroBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = if (colors.isDark) 2.dp else 4.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("featured_hero_card")
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.linearGradient(colors.heroGradientColors))
        ) {
            if (isSplitHorizontal) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(18.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp)
                ) {
                    HeroArtworkBanner(
                        nextLevel = nextLevel,
                        solvedClassicCount = solvedClassicCount,
                        totalClassicCount = totalClassicCount,
                        modifier = Modifier
                            .weight(0.45f)
                            .height(164.dp)
                    )
                    Column(modifier = Modifier.weight(0.55f)) {
                        Text(
                            text = "LEVEL ${nextLevel.number} • ${nextLevel.type.label.uppercase()}",
                            style = MaterialTheme.typography.labelMedium,
                            color = colors.heroEyebrowColor
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = nextLevel.title,
                            style = MaterialTheme.typography.headlineMedium,
                            color = colors.heroTitleColor,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                        Button(
                            onClick = onPlayNext,
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = colors.heroButtonContainer,
                                contentColor = colors.heroButtonContent
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp)
                                .testTag("play_next_level_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.PlayArrow,
                                contentDescription = null,
                                modifier = Modifier.size(24.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Play Level ${nextLevel.number}",
                                style = MaterialTheme.typography.titleMedium
                            )
                        }
                    }
                }
            } else {
                Column(modifier = Modifier.padding(20.dp)) {
                    HeroArtworkBanner(
                        nextLevel = nextLevel,
                        solvedClassicCount = solvedClassicCount,
                        totalClassicCount = totalClassicCount,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(140.dp)
                    )

                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = "LEVEL ${nextLevel.number} • ${nextLevel.type.label.uppercase()}",
                        style = MaterialTheme.typography.labelMedium,
                        color = colors.heroEyebrowColor
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = nextLevel.title,
                        style = MaterialTheme.typography.headlineMedium,
                        color = colors.heroTitleColor
                    )
                    Spacer(modifier = Modifier.height(14.dp))

                    Button(
                        onClick = onPlayNext,
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = colors.heroButtonContainer,
                            contentColor = colors.heroButtonContent
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("play_next_level_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.PlayArrow,
                            contentDescription = null,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Play Level ${nextLevel.number}",
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun HeroArtworkBanner(
    nextLevel: RiddleLevel,
    solvedClassicCount: Int,
    totalClassicCount: Int,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.clip(RoundedCornerShape(18.dp))
    ) {
        Image(
            painter = painterResource(id = R.drawable.img_riddle_hero),
            contentDescription = "Puzzle adventure artwork",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(Color.Transparent, IndigoDeep.copy(alpha = 0.72f))
                    )
                )
        )
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .align(Alignment.BottomStart)
                .fillMaxWidth()
                .padding(12.dp)
        ) {
            DifficultyChip(difficulty = nextLevel.difficulty)
            Surface(
                color = Color.White.copy(alpha = 0.18f),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text(
                    text = "$solvedClassicCount/$totalClassicCount Solved",
                    style = MaterialTheme.typography.labelMedium,
                    color = Color(0xFFF4F1FA),
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }
        }
    }
}

@Composable
private fun DailyBrainChallengeCard(
    isDone: Boolean,
    streakCount: Long,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = WordRiddlesTheme.colors
    val bannerBg = if (isDone) colors.mintContainer else colors.amberContainer
    val bannerFg = if (isDone) colors.onMintContainer else colors.onAmberContainer
    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = bannerBg),
        modifier = modifier
            .clip(RoundedCornerShape(22.dp))
            .clickable(onClick = onClick)
            .testTag("daily_challenge_card")
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(16.dp)
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(if (isDone) colors.mintAccent else colors.amberAccent)
            ) {
                Icon(
                    imageVector = if (isDone) Icons.Rounded.CheckCircle else Icons.Rounded.Bolt,
                    contentDescription = "Daily Brain Challenge",
                    tint = if (isDone) Color.White else IndigoDeep,
                    modifier = Modifier.size(28.dp)
                )
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = if (isDone) "Daily Challenge Solved!" else "Daily Brain Challenge",
                    style = MaterialTheme.typography.titleMedium,
                    color = bannerFg
                )
                Text(
                    text = if (isDone) {
                        "Streak: $streakCount day(s) • Tap to replay"
                    } else {
                        "Win +50 bonus coins & extend your streak"
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = bannerFg.copy(alpha = 0.82f)
                )
            }
        }
    }
}

@Composable
private fun DailyCheckInCard(
    checkIn: DailyCheckInUiState,
    onClaim: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = WordRiddlesTheme.colors
    val claimed = checkIn.claimedToday
    val activeDayNumber = if (claimed) {
        checkIn.streakDays.coerceAtLeast(1)
    } else {
        (checkIn.streakDays + 1).coerceAtLeast(1)
    }
    val completedCycleDays = when {
        checkIn.streakDays <= 0 -> 0
        !claimed && checkIn.streakDays % 7 == 0 -> 0
        else -> ((checkIn.streakDays - 1) % 7) + 1
    }
    val todayCycleSlot = if (claimed) {
        completedCycleDays
    } else {
        (completedCycleDays % 7) + 1
    }

    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(
            width = 1.dp,
            color = if (claimed) colors.mintAccent.copy(alpha = 0.45f) else colors.amberAccent.copy(alpha = 0.65f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = if (colors.isDark) 1.dp else 3.dp),
        modifier = modifier
            .testTag("daily_check_in_card")
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(13.dp))
                        .background(if (claimed) colors.mintContainer else colors.amberContainer)
                ) {
                    Icon(
                        imageVector = if (claimed) Icons.Rounded.CheckCircle else Icons.Rounded.CardGiftcard,
                        contentDescription = "Daily Check-In Reward",
                        tint = if (claimed) colors.mintAccent else colors.amberAccent,
                        modifier = Modifier.size(24.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Daily Check-In • Day $activeDayNumber",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = if (claimed) {
                            "+${checkIn.rewardCoins} free coins added today"
                        } else {
                            "Open daily for +${checkIn.rewardCoins} free coins"
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                if (claimed) {
                    Surface(
                        color = colors.mintContainer,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.testTag("daily_check_in_claimed_badge")
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = "Checked in",
                                tint = colors.mintAccent,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "+${checkIn.rewardCoins}",
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                color = colors.onMintContainer
                            )
                        }
                    }
                } else {
                    Button(
                        onClick = onClaim,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = colors.amberAccent,
                            contentColor = IndigoDeep
                        ),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp),
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("daily_check_in_claim_button")
                    ) {
                        Text(
                            text = "Claim +${checkIn.rewardCoins}",
                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                for (day in 1..7) {
                    val isDayChecked = day <= completedCycleDays
                    val isTodayHighlight = day == todayCycleSlot
                    val chipBg = when {
                        isDayChecked -> colors.mintContainer
                        isTodayHighlight && !claimed -> colors.amberContainer
                        else -> MaterialTheme.colorScheme.surfaceVariant
                    }
                    val chipFg = when {
                        isDayChecked -> colors.onMintContainer
                        isTodayHighlight && !claimed -> colors.onAmberContainer
                        else -> MaterialTheme.colorScheme.onSurfaceVariant
                    }
                    Surface(
                        color = chipBg,
                        shape = RoundedCornerShape(10.dp),
                        border = if (isTodayHighlight) {
                            BorderStroke(
                                1.dp,
                                if (claimed) colors.mintAccent else colors.amberAccent
                            )
                        } else {
                            null
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.padding(vertical = 6.dp, horizontal = 2.dp)
                        ) {
                            Text(
                                text = "D$day",
                                style = MaterialTheme.typography.labelSmall,
                                color = chipFg.copy(alpha = 0.85f)
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            if (isDayChecked) {
                                Icon(
                                    imageVector = Icons.Rounded.CheckCircle,
                                    contentDescription = "Day $day claimed",
                                    tint = colors.mintAccent,
                                    modifier = Modifier.size(14.dp)
                                )
                            } else {
                                Text(
                                    text = "+${checkIn.rewardCoins}",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = chipFg
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Hint bank: Letter 15 • Clue 25 • Solve 50 coins",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun HomeBannerAdPlaceholder(
    modifier: Modifier = Modifier
) {
    val colors = WordRiddlesTheme.colors
    val bannerTitle = stringResource(id = R.string.home_banner_ad_placeholder)
    Surface(
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.72f),
        modifier = modifier
            .fillMaxWidth()
            .height(50.dp)
            .semantics { contentDescription = "Banner ad placeholder: $bannerTitle" }
            .testTag("home_banner_ad_placeholder")
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        listOf(
                            MaterialTheme.colorScheme.surface,
                            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.85f),
                            MaterialTheme.colorScheme.surface
                        )
                    )
                )
        ) {
            HorizontalDivider(
                thickness = 1.dp,
                color = MaterialTheme.colorScheme.outline.copy(alpha = 0.45f),
                modifier = Modifier.align(Alignment.TopCenter)
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(horizontal = 16.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.AutoAwesome,
                    contentDescription = null,
                    tint = colors.amberAccent,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = bannerTitle,
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.SemiBold),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
