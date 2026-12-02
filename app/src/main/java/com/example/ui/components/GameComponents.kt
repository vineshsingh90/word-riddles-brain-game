package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.MonetizationOn
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.ChapterId
import com.example.model.Difficulty
import com.example.model.RiddleLevel
import com.example.ui.theme.WordRiddlesTheme

@Composable
fun AppLauncherHeaderIcon(
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = Color(0xFF241759),
        shadowElevation = 2.dp,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)),
        modifier = modifier
            .size(44.dp)
            .testTag("header_app_launcher_icon")
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_launcher_fg_art),
            contentDescription = stringResource(id = R.string.app_name),
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    scaleX = 1.18f
                    scaleY = 1.18f
                }
        )
    }
}

@Composable
fun AppScreenHeader(
    title: String,
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier.fillMaxWidth()
    ) {
        AppLauncherHeaderIcon()
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.onBackground,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f)
        )
        Spacer(modifier = Modifier.width(8.dp))
        ThemeToggleIconButton(
            isDarkTheme = isDarkTheme,
            onToggle = onToggleTheme
        )
    }
}

@Composable
fun ThemeToggleIconButton(
    isDarkTheme: Boolean,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier,
    containerColor: Color = MaterialTheme.colorScheme.surfaceVariant,
    iconTint: Color = if (isDarkTheme) WordRiddlesTheme.colors.amberAccent else MaterialTheme.colorScheme.primary
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = containerColor,
        modifier = modifier
            .minimumInteractiveComponentSize()
            .clip(RoundedCornerShape(14.dp))
    ) {
        IconButton(
            onClick = onToggle,
            modifier = Modifier
                .minimumInteractiveComponentSize()
                .testTag("theme_toggle_button")
        ) {
            Icon(
                imageVector = if (isDarkTheme) Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
                contentDescription = if (isDarkTheme) "Switch to eye-safe light theme" else "Switch to eye-safe dark theme",
                tint = iconTint
            )
        }
    }
}

@Composable
fun StatPill(
    icon: ImageVector,
    value: String,
    tint: Color,
    containerColor: Color,
    textColor: Color,
    contentDescription: String,
    modifier: Modifier = Modifier
) {
    Surface(
        color = containerColor,
        shape = RoundedCornerShape(50),
        modifier = modifier
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = contentDescription,
                tint = tint,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.labelLarge,
                color = textColor
            )
        }
    }
}

@Composable
fun CoinPill(coins: Long, modifier: Modifier = Modifier) {
    val colors = WordRiddlesTheme.colors
    StatPill(
        icon = Icons.Rounded.MonetizationOn,
        value = coins.toString(),
        tint = colors.amberAccent,
        containerColor = colors.amberContainer,
        textColor = colors.onAmberContainer,
        contentDescription = "Coins balance",
        modifier = modifier.testTag("coin_balance_pill")
    )
}

@Composable
fun StreakPill(streak: Long, modifier: Modifier = Modifier) {
    val colors = WordRiddlesTheme.colors
    StatPill(
        icon = Icons.Rounded.LocalFireDepartment,
        value = "${streak}d",
        tint = colors.coralAccent,
        containerColor = colors.coralContainer,
        textColor = colors.onCoralContainer,
        contentDescription = "Daily streak",
        modifier = modifier.testTag("streak_pill")
    )
}

@Composable
fun IqPill(iqScore: Long, modifier: Modifier = Modifier) {
    val colors = WordRiddlesTheme.colors
    StatPill(
        icon = Icons.Rounded.Psychology,
        value = "IQ $iqScore",
        tint = colors.skyAccent,
        containerColor = colors.skyContainer,
        textColor = colors.onSkyContainer,
        contentDescription = "Brain IQ score",
        modifier = modifier.testTag("iq_pill")
    )
}

@Composable
fun DifficultyChip(difficulty: Difficulty, modifier: Modifier = Modifier) {
    val colors = WordRiddlesTheme.colors
    val (bg, fg) = when (difficulty) {
        Difficulty.EASY -> colors.mintContainer to colors.onMintContainer
        Difficulty.MEDIUM -> colors.skyContainer to colors.onSkyContainer
        Difficulty.TRICKY -> colors.amberContainer to colors.onAmberContainer
        Difficulty.GENIUS -> colors.coralContainer to colors.onCoralContainer
    }
    Surface(
        color = bg,
        shape = RoundedCornerShape(10.dp),
        modifier = modifier
    ) {
        Text(
            text = difficulty.label,
            style = MaterialTheme.typography.labelMedium,
            color = fg,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}

@Composable
fun ChapterPackCard(
    chapter: ChapterId,
    solvedInChapter: Int,
    totalInChapter: Int,
    accentGradient: Brush,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val progress = if (totalInChapter > 0) solvedInChapter.toFloat() / totalInChapter else 0f
    val colors = WordRiddlesTheme.colors
    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = if (colors.isDark) 1.dp else 3.dp),
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
            .clickable(onClick = onClick)
            .testTag("chapter_card_${chapter.name.lowercase()}")
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(16.dp)
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(54.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(accentGradient)
            ) {
                Icon(
                    imageVector = Icons.Rounded.AutoAwesome,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(28.dp)
                )
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = chapter.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "$solvedInChapter/$totalInChapter",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = chapter.subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(10.dp))
                LinearProgressIndicator(
                    progress = { progress },
                    strokeCap = StrokeCap.Round,
                    color = if (progress >= 1f) colors.mintAccent else colors.amberAccent,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(4.dp))
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChapterLevelsSheet(
    chapter: ChapterId,
    levels: List<RiddleLevel>,
    solvedIds: Set<String>,
    onSelectLevel: (RiddleLevel) -> Unit,
    onDismiss: () -> Unit
) {
    val colors = WordRiddlesTheme.colors
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = MaterialTheme.colorScheme.surface,
        sheetMaxWidth = 760.dp
    ) {
        BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
            val maxGridHeight = (maxHeight * 0.58f).coerceIn(180.dp, 460.dp)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 24.dp)
            ) {
                Text(
                    text = chapter.title,
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = chapter.subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(14.dp))

                LazyVerticalGrid(
                    columns = GridCells.Adaptive(minSize = 96.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = maxGridHeight)
                ) {
                items(levels, key = { it.id }) { level ->
                    val isSolved = solvedIds.contains(level.id)
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = if (isSolved) colors.mintContainer else MaterialTheme.colorScheme.surfaceVariant,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(18.dp))
                            .border(
                                width = if (isSolved) 1.5.dp else 1.dp,
                                color = if (isSolved) colors.mintAccent else MaterialTheme.colorScheme.outline,
                                shape = RoundedCornerShape(18.dp)
                            )
                            .clickable { onSelectLevel(level) }
                            .testTag("level_tile_${level.id}")
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center,
                            modifier = Modifier.padding(vertical = 14.dp, horizontal = 8.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = "#${level.number}",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isSolved) colors.onMintContainer else MaterialTheme.colorScheme.onSurface
                                )
                                if (isSolved) {
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Icon(
                                        imageVector = Icons.Rounded.CheckCircle,
                                        contentDescription = "Solved",
                                        tint = colors.mintAccent,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = level.type.label,
                                style = MaterialTheme.typography.labelSmall,
                                color = if (isSolved) colors.onMintContainer.copy(alpha = 0.85f) else MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }
    }
}
}

fun chapterGradient(chapter: ChapterId): Brush {
    return when (chapter) {
        ChapterId.CLASSIC_RIDDLES -> Brush.linearGradient(listOf(Color(0xFF5A5FE0), Color(0xFF3E38AC)))
        ChapterId.TRICKY_TEASERS -> Brush.linearGradient(listOf(Color(0xFFE56A6E), Color(0xFFC23656)))
        ChapterId.LOGIC_TRAPS -> Brush.linearGradient(listOf(Color(0xFF2896CE), Color(0xFF126596)))
        ChapterId.WORDPLAY_LAB -> Brush.linearGradient(listOf(Color(0xFFDF9B2C), Color(0xFFB57212)))
        ChapterId.MASTER_GENIUS -> Brush.linearGradient(listOf(Color(0xFF22A076), Color(0xFF107352)))
    }
}
