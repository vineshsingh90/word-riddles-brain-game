package com.example.ui.screens

import android.app.Activity
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import com.example.R
import com.example.ui.theme.AmberGold
import com.example.ui.theme.AmberGoldDark
import com.example.ui.theme.CardWhite
import com.example.ui.theme.CoralSpark
import com.example.ui.theme.DarkBackground
import com.example.ui.theme.DarkPrimaryPeriwinkle
import com.example.ui.theme.FredokaFontFamily
import com.example.ui.theme.IndigoDeep
import com.example.ui.theme.IndigoElevated
import com.example.ui.theme.IndigoSoft
import com.example.ui.theme.IndigoSurface
import com.example.ui.theme.MintSuccess
import com.example.ui.theme.SkyCyan
import com.example.ui.theme.SplashIndigoDeep
import com.example.ui.theme.SplashIndigoIcon
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

private data class FloatingGlyphSpec(
    val glyph: String,
    val xFraction: Float,
    val yFraction: Float,
    val phaseOffset: Float,
    val sizeDp: Float,
    val baseTilt: Float,
    val accent: Color
)

private val FloatingGlyphs = listOf(
    FloatingGlyphSpec("?", 0.14f, 0.18f, 0.0f, 44f, -14f, AmberGold),
    FloatingGlyphSpec("W", 0.84f, 0.15f, 1.1f, 40f, 12f, CoralSpark),
    FloatingGlyphSpec("A", 0.12f, 0.44f, 2.2f, 36f, 10f, SkyCyan),
    FloatingGlyphSpec("R", 0.87f, 0.40f, 3.0f, 38f, -10f, MintSuccess),
    FloatingGlyphSpec("✦", 0.22f, 0.72f, 1.7f, 32f, 0f, DarkPrimaryPeriwinkle),
    FloatingGlyphSpec("Q", 0.81f, 0.68f, 4.1f, 42f, 15f, AmberGold),
    FloatingGlyphSpec("?", 0.18f, 0.86f, 5.0f, 34f, -8f, CoralSpark),
    FloatingGlyphSpec("Z", 0.78f, 0.85f, 2.7f, 36f, -12f, SkyCyan)
)

private val WordTileColors = listOf(
    AmberGold,
    CoralSpark,
    SkyCyan,
    MintSuccess
)

@Composable
fun AnimatedSplashScreen(
    onSplashFinished: () -> Unit,
    modifier: Modifier = Modifier,
    splashDurationMs: Long = 1850L
) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                val controller = WindowCompat.getInsetsController(window, view)
                controller.isAppearanceLightStatusBars = false
                controller.isAppearanceLightNavigationBars = false
            }
        }
    }

    val emblemScale = remember { Animatable(0.45f) }
    val emblemRotation = remember { Animatable(-8f) }
    val emblemAlpha = remember { Animatable(0f) }

    val tileScales = remember { List(4) { Animatable(0f) } }
    val tileOffsets = remember { List(4) { Animatable(-24f) } }

    val riddlesTitleAlpha = remember { Animatable(0f) }
    val riddlesTitleOffset = remember { Animatable(22f) }
    val taglineAlpha = remember { Animatable(0f) }
    val progressFill = remember { Animatable(0f) }

    val infiniteTransition = rememberInfiniteTransition(label = "splash_ambient")
    val ambientPhase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = (2.0 * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 4200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "ambient_phase"
    )
    val rippleProgress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "ripple_progress"
    )
    val shimmerX by infiniteTransition.animateFloat(
        initialValue = -0.6f,
        targetValue = 1.6f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "shimmer_sweep"
    )

    LaunchedEffect(Unit) {
        launch {
            emblemAlpha.animateTo(1f, tween(240))
        }
        launch {
            emblemScale.animateTo(
                targetValue = 1f,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessMediumLow
                )
            )
        }
        launch {
            emblemRotation.animateTo(
                targetValue = 0f,
                animationSpec = spring(
                    dampingRatio = 0.6f,
                    stiffness = Spring.StiffnessMediumLow
                )
            )
        }

        // Staggered W-O-R-D tile cascade
        tileScales.forEachIndexed { index, scaleAnim ->
            launch {
                delay(180L + index * 75L)
                launch {
                    scaleAnim.animateTo(
                        targetValue = 1f,
                        animationSpec = spring(
                            dampingRatio = Spring.DampingRatioMediumBouncy,
                            stiffness = Spring.StiffnessMedium
                        )
                    )
                }
                launch {
                    tileOffsets[index].animateTo(
                        targetValue = 0f,
                        animationSpec = spring(
                            dampingRatio = Spring.DampingRatioMediumBouncy,
                            stiffness = Spring.StiffnessMedium
                        )
                    )
                }
            }
        }

        // RIDDLES display text reveal
        launch {
            delay(480L)
            launch { riddlesTitleAlpha.animateTo(1f, tween(340, easing = FastOutSlowInEasing)) }
            launch {
                riddlesTitleOffset.animateTo(
                    targetValue = 0f,
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioLowBouncy,
                        stiffness = Spring.StiffnessMediumLow
                    )
                )
            }
        }

        // Tagline pill reveal
        launch {
            delay(640L)
            taglineAlpha.animateTo(1f, tween(360))
        }

        // Progress bar momentum
        launch {
            progressFill.animateTo(
                targetValue = 1f,
                animationSpec = tween(
                    durationMillis = (splashDurationMs - 180L).coerceAtLeast(400L).toInt(),
                    easing = FastOutSlowInEasing
                )
            )
        }

        delay(splashDurationMs)
        onSplashFinished()
    }

    val floatBobDp = (sin(ambientPhase.toDouble()) * 5.0).toFloat()
    val glowAlpha = 0.22f + 0.10f * ((cos(ambientPhase.toDouble()).toFloat() + 1f) * 0.5f)

    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(SplashIndigoDeep, IndigoDeep, DarkBackground)
                )
            )
            .testTag("animated_splash_screen")
    ) {
        val screenWidth = maxWidth
        val screenHeight = maxHeight
        val isLandscapeCompact = screenWidth > screenHeight && screenHeight < 520.dp

        // Full-screen tap-to-skip surface without merging hero semantic nodes
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClickLabel = stringResource(id = R.string.app_name),
                    onClick = onSplashFinished
                )
        )

        // Atmospheric canvas: warm radial glow + concentric expanding rings + starfield dots
        Canvas(modifier = Modifier.fillMaxSize()) {
            val center = Offset(
                x = size.width / 2f,
                y = size.height * if (size.width > size.height) 0.46f else 0.41f
            )
            val maxGlowRadius = size.minDimension * 0.52f

            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        AmberGold.copy(alpha = glowAlpha),
                        IndigoSoft.copy(alpha = 0.16f),
                        Color.Transparent
                    ),
                    center = center,
                    radius = maxGlowRadius
                ),
                center = center,
                radius = maxGlowRadius
            )

            // Dual phase-shifted concentric ripple rings
            listOf(rippleProgress, (rippleProgress + 0.5f) % 1f).forEach { phase ->
                val ringRadius = (size.minDimension * 0.14f) + (size.minDimension * 0.28f * phase)
                val ringAlpha = (1f - phase).coerceIn(0f, 1f) * 0.28f
                drawCircle(
                    color = AmberGold.copy(alpha = ringAlpha),
                    radius = ringRadius,
                    center = center,
                    style = Stroke(width = 2.5.dp.toPx())
                )
            }
        }

        // Floating ambient riddle letter tiles
        FloatingGlyphs.forEach { spec ->
            val driftY = (sin((ambientPhase + spec.phaseOffset).toDouble()) * 9.0).toFloat()
            val driftX = (cos((ambientPhase * 0.7f + spec.phaseOffset).toDouble()) * 5.0).toFloat()
            val tilt = spec.baseTilt + (sin((ambientPhase + spec.phaseOffset).toDouble()) * 4.5).toFloat()

            Surface(
                shape = RoundedCornerShape(12.dp),
                color = IndigoSurface.copy(alpha = 0.52f),
                border = BorderStroke(1.dp, spec.accent.copy(alpha = 0.24f)),
                modifier = Modifier
                    .offset(
                        x = screenWidth * spec.xFraction - (spec.sizeDp / 2f).dp + driftX.dp,
                        y = screenHeight * spec.yFraction - (spec.sizeDp / 2f).dp + driftY.dp
                    )
                    .size(spec.sizeDp.dp)
                    .graphicsLayer {
                        rotationZ = tilt
                        alpha = 0.75f
                    }
                    .clearAndSetSemantics {}
            ) {
                Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                    Text(
                        text = spec.glyph,
                        fontFamily = FredokaFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = (spec.sizeDp * 0.45f).sp,
                        color = spec.accent.copy(alpha = 0.55f)
                    )
                }
            }
        }

        val emblemBlock: @Composable () -> Unit = {
            val haloSize = if (isLandscapeCompact) 114.dp else 136.dp
            val cardSize = if (isLandscapeCompact) 98.dp else 116.dp
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .offset { IntOffset(0, floatBobDp.dp.roundToPx()) }
                    .graphicsLayer {
                        scaleX = emblemScale.value
                        scaleY = emblemScale.value
                        rotationZ = emblemRotation.value
                        alpha = emblemAlpha.value
                    }
                    .testTag("splash_emblem")
            ) {
                Box(
                    modifier = Modifier
                        .size(haloSize)
                        .clip(CircleShape)
                        .background(
                            Brush.radialGradient(
                                colors = listOf(
                                    AmberGold.copy(alpha = 0.35f),
                                    Color.Transparent
                                )
                            )
                        )
                )

                Surface(
                    shape = RoundedCornerShape(if (isLandscapeCompact) 26.dp else 32.dp),
                    color = SplashIndigoIcon,
                    shadowElevation = 18.dp,
                    border = BorderStroke(
                        width = 2.dp,
                        brush = Brush.linearGradient(
                            colors = listOf(
                                AmberGold.copy(alpha = 0.85f),
                                DarkPrimaryPeriwinkle.copy(alpha = 0.65f),
                                CoralSpark.copy(alpha = 0.80f)
                            )
                        )
                    ),
                    modifier = Modifier.size(cardSize)
                ) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        Image(
                            painter = painterResource(id = R.drawable.ic_launcher_fg_art),
                            contentDescription = stringResource(id = R.string.app_name),
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxSize()
                                .graphicsLayer {
                                    scaleX = 1.15f
                                    scaleY = 1.15f
                                }
                        )
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val startX = size.width * shimmerX
                            drawRect(
                                brush = Brush.linearGradient(
                                    colors = listOf(
                                        Color.Transparent,
                                        CardWhite.copy(alpha = 0.22f),
                                        Color.Transparent
                                    ),
                                    start = Offset(startX - size.width * 0.35f, 0f),
                                    end = Offset(startX + size.width * 0.35f, size.height)
                                )
                            )
                        }
                    }
                }
            }
        }

        val brandTextBlock: @Composable () -> Unit = {
            val tileSize = if (isLandscapeCompact) 42.dp else 48.dp
            val tileGap = if (isLandscapeCompact) 8.dp else 10.dp
            val titleSize = if (isLandscapeCompact) 32.sp else 38.sp
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(tileGap),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.testTag("splash_word_tiles")
                ) {
                    val letters = listOf("W", "O", "R", "D")
                    letters.forEachIndexed { index, letter ->
                        val accent = WordTileColors[index]
                        Box(
                            modifier = Modifier
                                .offset { IntOffset(0, tileOffsets[index].value.dp.roundToPx()) }
                                .graphicsLayer {
                                    scaleX = tileScales[index].value
                                    scaleY = tileScales[index].value
                                    alpha = tileScales[index].value.coerceIn(0f, 1f)
                                }
                        ) {
                            Box(
                                modifier = Modifier
                                    .padding(top = 4.dp)
                                    .size(width = tileSize, height = tileSize + 2.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(accent.copy(alpha = 0.55f))
                            )
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = CardWhite,
                                border = BorderStroke(1.5.dp, accent),
                                shadowElevation = 4.dp,
                                modifier = Modifier.size(width = tileSize, height = tileSize)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = letter,
                                        fontFamily = FredokaFontFamily,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = if (isLandscapeCompact) 20.sp else 24.sp,
                                        color = IndigoDeep
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(if (isLandscapeCompact) 10.dp else 14.dp))

                Text(
                    text = stringResource(id = R.string.splash_title_riddles),
                    style = MaterialTheme.typography.displayLarge.copy(
                        fontSize = titleSize,
                        letterSpacing = 6.sp
                    ),
                    color = CardWhite,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .offset { IntOffset(0, riddlesTitleOffset.value.dp.roundToPx()) }
                        .alpha(riddlesTitleAlpha.value)
                        .testTag("splash_title")
                )

                Spacer(modifier = Modifier.height(if (isLandscapeCompact) 8.dp else 12.dp))

                Surface(
                    shape = RoundedCornerShape(50),
                    color = IndigoSurface.copy(alpha = 0.85f),
                    border = BorderStroke(1.dp, AmberGold.copy(alpha = 0.45f)),
                    modifier = Modifier.alpha(taglineAlpha.value)
                ) {
                    Text(
                        text = stringResource(id = R.string.splash_tagline),
                        style = MaterialTheme.typography.labelLarge.copy(letterSpacing = 0.8.sp),
                        color = AmberGold,
                        modifier = Modifier.padding(horizontal = 18.dp, vertical = 7.dp)
                    )
                }
            }
        }

        // Main centered hero lockup (switches to horizontal lockup in compact landscape)
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(horizontal = 24.dp)
        ) {
            Spacer(modifier = Modifier.weight(1f))

            if (isLandscapeCompact) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(28.dp)
                ) {
                    emblemBlock()
                    brandTextBlock()
                }
            } else {
                emblemBlock()
                Spacer(modifier = Modifier.height(28.dp))
                brandTextBlock()
            }

            Spacer(modifier = Modifier.weight(1f))

            // Smooth animated loading track at bottom
            Box(
                modifier = Modifier
                    .width(if (isLandscapeCompact) 200.dp else 156.dp)
                    .height(5.dp)
                    .clip(RoundedCornerShape(50))
                    .background(IndigoElevated.copy(alpha = 0.65f))
                    .testTag("splash_progress_bar")
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .fillMaxWidth(fraction = progressFill.value.coerceIn(0.05f, 1f))
                        .clip(RoundedCornerShape(50))
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(AmberGoldDark, AmberGold, CardWhite)
                            )
                        )
                )
            }

            Spacer(modifier = Modifier.height(if (isLandscapeCompact) 16.dp else 32.dp))
        }
    }
}
