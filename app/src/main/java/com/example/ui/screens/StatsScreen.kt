package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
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
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.RiddleBank
import com.example.model.SolvedLevelRecord
import com.example.ui.components.AppScreenHeader
import com.example.ui.theme.WordRiddlesTheme
import com.example.ui.viewmodel.DashboardUiState

@Composable
fun StatsScreen(
    state: DashboardUiState,
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = WordRiddlesTheme.colors

    when (state) {
        is DashboardUiState.Loading -> {
            Box(contentAlignment = Alignment.Center, modifier = modifier.fillMaxSize()) {
                CircularProgressIndicator()
            }
        }

        is DashboardUiState.Error -> {
            Box(contentAlignment = Alignment.Center, modifier = modifier.fillMaxSize().padding(24.dp)) {
                Text(state.message, color = MaterialTheme.colorScheme.error)
            }
        }

        is DashboardUiState.Success -> {
            val profile = state.profile
            val iqRank = iqTitleFor(profile.iqScore)
            val totalLevels = RiddleBank.levels.size
            val solvedClassic = state.solvedIds.count { !it.startsWith("daily_") }
            val completionRatio = if (totalLevels > 0) solvedClassic.toFloat() / totalLevels else 0f

            BoxWithConstraints(
                contentAlignment = Alignment.TopCenter,
                modifier = modifier.fillMaxSize()
            ) {
                val isWide = maxWidth >= 680.dp

                LazyColumn(
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier
                        .widthIn(max = if (isWide) 1040.dp else 680.dp)
                        .fillMaxSize()
                ) {
                    item {
                        AppScreenHeader(
                            title = "Brain IQ & Mastery",
                            isDarkTheme = isDarkTheme,
                            onToggleTheme = onToggleTheme
                        )
                    }

                    if (isWide) {
                        item {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                IqRankCard(
                                    iqScore = profile.iqScore,
                                    iqRank = iqRank,
                                    solvedClassic = solvedClassic,
                                    totalLevels = totalLevels,
                                    completionRatio = completionRatio,
                                    modifier = Modifier.weight(1.25f)
                                )
                                QuickMetricsRow(
                                    solvedCount = profile.solvedCount,
                                    streakCount = profile.streakCount,
                                    hintsUsed = profile.hintsUsed,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    } else {
                        // IQ Rank Card
                        item {
                            IqRankCard(
                                iqScore = profile.iqScore,
                                iqRank = iqRank,
                                solvedClassic = solvedClassic,
                                totalLevels = totalLevels,
                                completionRatio = completionRatio,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }

                        // Quick Metrics Row
                        item {
                            QuickMetricsRow(
                                solvedCount = profile.solvedCount,
                                streakCount = profile.streakCount,
                                hintsUsed = profile.hintsUsed,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }

                    item {
                        Text(
                            text = "Solved Riddles Archive",
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }

                    if (state.solvedRecords.isEmpty()) {
                        item {
                            Card(
                                shape = RoundedCornerShape(20.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(24.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Psychology,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(40.dp)
                                    )
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Text(
                                        text = "No solved riddles yet",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "Solve your first riddle in the Play tab to unlock explanations here!",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    } else if (isWide) {
                        items(
                            items = state.solvedRecords.chunked(2),
                            key = { pair -> pair.joinToString("_") { it.levelId } }
                        ) { rowRecords ->
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(14.dp),
                                verticalAlignment = Alignment.Top,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                rowRecords.forEach { record ->
                                    SolvedArchiveCard(
                                        record = record,
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                                if (rowRecords.size == 1) {
                                    Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    } else {
                        items(state.solvedRecords, key = { it.levelId }) { record ->
                            SolvedArchiveCard(record = record)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun IqRankCard(
    iqScore: Long,
    iqRank: String,
    solvedClassic: Int,
    totalLevels: Int,
    completionRatio: Float,
    modifier: Modifier = Modifier
) {
    val colors = WordRiddlesTheme.colors
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = if (colors.isDark) 1.dp else 4.dp),
        modifier = modifier
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(18.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.img_genius_trophy),
                contentDescription = "Brain IQ trophy",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(84.dp)
                    .clip(RoundedCornerShape(20.dp))
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Surface(
                    color = colors.amberContainer,
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(
                        text = iqRank,
                        style = MaterialTheme.typography.labelLarge,
                        color = colors.onAmberContainer,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Brain IQ: $iqScore",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = { completionRatio },
                    strokeCap = StrokeCap.Round,
                    color = colors.mintAccent,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(4.dp))
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "$solvedClassic of $totalLevels chapter puzzles solved",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun QuickMetricsRow(
    solvedCount: Long,
    streakCount: Long,
    hintsUsed: Long,
    modifier: Modifier = Modifier
) {
    val colors = WordRiddlesTheme.colors
    Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        modifier = modifier
    ) {
        MetricTile(
            title = "Total Solved",
            value = solvedCount.toString(),
            bg = colors.mintContainer,
            fg = colors.onMintContainer,
            modifier = Modifier.weight(1f)
        )
        MetricTile(
            title = "Daily Streak",
            value = "${streakCount}d",
            bg = colors.amberContainer,
            fg = colors.onAmberContainer,
            modifier = Modifier.weight(1f)
        )
        MetricTile(
            title = "Hints Used",
            value = hintsUsed.toString(),
            bg = colors.skyContainer,
            fg = colors.onSkyContainer,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun MetricTile(
    title: String,
    value: String,
    bg: Color,
    fg: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        color = bg,
        shape = RoundedCornerShape(18.dp),
        modifier = modifier
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(vertical = 14.dp, horizontal = 8.dp)
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.headlineMedium,
                color = fg
            )
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium,
                color = fg.copy(alpha = 0.85f)
            )
        }
    }
}

@Composable
private fun SolvedArchiveCard(
    record: SolvedLevelRecord,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }
    val riddle = remember(record.levelId) { RiddleBank.findLevelById(record.levelId) }
    val colors = WordRiddlesTheme.colors

    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = if (colors.isDark) 1.dp else 2.dp),
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .clickable { expanded = !expanded }
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(
                    imageVector = Icons.Rounded.CheckCircle,
                    contentDescription = "Solved",
                    tint = colors.mintAccent,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = record.levelTitle,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "${record.category} • Attempts: ${record.attempts}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Icon(
                    imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                    contentDescription = if (expanded) "Collapse" else "Expand",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            AnimatedVisibility(visible = expanded && riddle != null) {
                if (riddle != null) {
                    Column(modifier = Modifier.padding(top = 12.dp)) {
                        Text(
                            text = riddle.prompt,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Answer: ${riddle.answer}",
                            style = MaterialTheme.typography.labelLarge,
                            color = colors.mintAccent
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = riddle.explanation,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

private fun iqTitleFor(iq: Long): String {
    return when {
        iq < 115 -> "Curious Spark"
        iq < 140 -> "Sharp Detective"
        iq < 175 -> "Riddle Tactician"
        iq < 220 -> "Lateral Master"
        else -> "Grand Puzzle Genius"
    }
}
