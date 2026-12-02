package com.example.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

@Immutable
data class WordRiddlesExtendedColors(
    val isDark: Boolean,
    val mintContainer: Color,
    val onMintContainer: Color,
    val mintAccent: Color,
    val amberContainer: Color,
    val onAmberContainer: Color,
    val amberAccent: Color,
    val skyContainer: Color,
    val onSkyContainer: Color,
    val skyAccent: Color,
    val coralContainer: Color,
    val onCoralContainer: Color,
    val coralAccent: Color,
    val heroGradientColors: List<Color>,
    val heroBorder: Color,
    val heroEyebrowColor: Color,
    val heroTitleColor: Color,
    val heroButtonContainer: Color,
    val heroButtonContent: Color,
    val playGradientColors: List<Color>,
    val tileSurface: Color,
    val onTileSurface: Color,
    val tileBorder: Color,
    val tileEmptySlotBg: Color,
    val playHeaderOnBg: Color,
    val playControlBg: Color
)

private val LightExtendedColors = WordRiddlesExtendedColors(
    isDark = false,
    mintContainer = MintContainer,
    onMintContainer = MintInkLight,
    mintAccent = MintSuccess,
    amberContainer = AmberLightContainer,
    onAmberContainer = AmberInkLight,
    amberAccent = AmberGold,
    skyContainer = SkyContainer,
    onSkyContainer = SkyInkLight,
    skyAccent = SkyCyan,
    coralContainer = CoralSoft,
    onCoralContainer = CoralInkLight,
    coralAccent = CoralSpark,
    heroGradientColors = listOf(HeroLightStart, HeroLightMid, HeroLightEnd),
    heroBorder = LightOutline,
    heroEyebrowColor = IndigoSoft,
    heroTitleColor = InkPrimary,
    heroButtonContainer = AmberGold,
    heroButtonContent = IndigoDeep,
    playGradientColors = listOf(SoftLavender, CreamBackground),
    tileSurface = CardWhite,
    onTileSurface = InkPrimary,
    tileBorder = Color(0xFFCFC8E6),
    tileEmptySlotBg = Color(0xFFE3DEF0),
    playHeaderOnBg = InkPrimary,
    playControlBg = Color(0x1A1E1A33)
)

private val DarkExtendedColors = WordRiddlesExtendedColors(
    isDark = true,
    mintContainer = MintDarkContainer,
    onMintContainer = MintInkDark,
    mintAccent = MintDarkAccent,
    amberContainer = AmberDarkContainer,
    onAmberContainer = AmberInkDark,
    amberAccent = AmberGold,
    skyContainer = SkyDarkContainer,
    onSkyContainer = SkyInkDark,
    skyAccent = SkyDarkAccent,
    coralContainer = CoralDarkContainer,
    onCoralContainer = CoralInkDark,
    coralAccent = CoralDarkAccent,
    heroGradientColors = listOf(HeroDarkStart, HeroDarkMid, HeroDarkEnd),
    heroBorder = DarkOutline.copy(alpha = 0.7f),
    heroEyebrowColor = AmberGold,
    heroTitleColor = Color(0xFFF6F4EE),
    heroButtonContainer = AmberGold,
    heroButtonContent = IndigoDeep,
    playGradientColors = listOf(DarkBackground, DarkSurface),
    tileSurface = Color(0xFF272C47),
    onTileSurface = DarkTextPrimary,
    tileBorder = Color(0xFF454D78),
    tileEmptySlotBg = Color(0xFF20253D),
    playHeaderOnBg = DarkTextPrimary,
    playControlBg = Color(0x24ECEAE4)
)

val LocalWordRiddlesColors = staticCompositionLocalOf { LightExtendedColors }

private val LightColorScheme = lightColorScheme(
    primary = IndigoSoft,
    onPrimary = CardWhite,
    primaryContainer = Color(0xFFE5E0FA),
    onPrimaryContainer = IndigoDeep,
    secondary = AmberGold,
    onSecondary = InkPrimary,
    secondaryContainer = AmberLightContainer,
    onSecondaryContainer = AmberInkLight,
    tertiary = CoralSpark,
    onTertiary = CardWhite,
    tertiaryContainer = CoralSoft,
    onTertiaryContainer = CoralInkLight,
    background = CreamBackground,
    onBackground = InkPrimary,
    surface = CardWhite,
    onSurface = InkPrimary,
    surfaceVariant = SoftLavender,
    onSurfaceVariant = InkMuted,
    outline = LightOutline,
    error = CoralSpark,
    onError = CardWhite
)

private val DarkColorScheme = darkColorScheme(
    primary = DarkPrimaryPeriwinkle,
    onPrimary = Color(0xFF121528),
    primaryContainer = Color(0xFF2C335E),
    onPrimaryContainer = DarkTextPrimary,
    secondary = AmberGold,
    onSecondary = Color(0xFF181409),
    secondaryContainer = AmberDarkContainer,
    onSecondaryContainer = AmberInkDark,
    tertiary = CoralDarkAccent,
    onTertiary = Color(0xFF291114),
    tertiaryContainer = CoralDarkContainer,
    onTertiaryContainer = CoralInkDark,
    background = DarkBackground,
    onBackground = DarkTextPrimary,
    surface = DarkSurface,
    onSurface = DarkTextPrimary,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkTextMuted,
    outline = DarkOutline,
    error = CoralDarkAccent,
    onError = Color(0xFF291114)
)

val AppShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(28.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

object WordRiddlesTheme {
    val colors: WordRiddlesExtendedColors
        @Composable
        get() = LocalWordRiddlesColors.current
}

@Composable
fun WordRiddlesTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val extendedColors = if (darkTheme) DarkExtendedColors else LightExtendedColors

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                val controller = WindowCompat.getInsetsController(window, view)
                controller.isAppearanceLightStatusBars = !darkTheme
                controller.isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    CompositionLocalProvider(LocalWordRiddlesColors provides extendedColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = AppTypography,
            shapes = AppShapes,
            content = content
        )
    }
}
