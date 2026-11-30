package com.example.ui.theme

import android.app.Activity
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
data class AiExtendedColors(
    val isDark: Boolean,
    val cardTop: Color,
    val cardBottom: Color,
    val cardHighlightTop: Color,
    val cardHighlightBottom: Color,
    val cardBorder: Color,
    val cardBevelBottom: Color,
    val specularRim: Color,
    val shadowTint: Color,
    val accentCyan: Color,
    val accentBlue: Color,
    val accentViolet: Color,
    val accentEmerald: Color,
    val accentAmber: Color,
    val accentRose: Color,
    val chipSurface: Color,
    val navDockColor: Color
)

private val LightAiColors = AiExtendedColors(
    isDark = false,
    cardTop = Color(0xFFFFFFFF),
    cardBottom = Color(0xFFF3F7FF),
    cardHighlightTop = Color(0xFFFFFFFF),
    cardHighlightBottom = Color(0xFFE6EFFF),
    cardBorder = Color(0xFFD5E1FA),
    cardBevelBottom = Color(0xFFBFD3F8),
    specularRim = Color.White,
    shadowTint = Color(0xFF2563EB),
    accentCyan = Color(0xFF0284C7),
    accentBlue = Color(0xFF2563EB),
    accentViolet = Color(0xFF7C3AED),
    accentEmerald = Color(0xFF059669),
    accentAmber = Color(0xFFD97706),
    accentRose = Color(0xFFE11D48),
    chipSurface = Color(0xFFEAF1FF),
    navDockColor = Color(0xF8FFFFFF)
)

private val DarkAiColors = AiExtendedColors(
    isDark = true,
    cardTop = NavyCardElevated,
    cardBottom = NavyCard,
    cardHighlightTop = Color(0xFF1B2B5C),
    cardHighlightBottom = Color(0xFF16133B),
    cardBorder = NavyBorder,
    cardBevelBottom = Color(0xFF050A18),
    specularRim = Color.White.copy(alpha = 0.16f),
    shadowTint = Color(0xFF000000),
    accentCyan = CyanBright,
    accentBlue = Color(0xFF60A5FA),
    accentViolet = Color(0xFFA78BFA),
    accentEmerald = EmeraldBright,
    accentAmber = Color(0xFFF59E0B),
    accentRose = Color(0xFFF43F5E),
    chipSurface = NavySurface,
    navDockColor = NavySurface.copy(alpha = 0.96f)
)

val LocalAiColors = staticCompositionLocalOf { LightAiColors }

val AiThemeColors: AiExtendedColors
    @Composable get() = LocalAiColors.current

private val FuturisticDarkColorScheme = darkColorScheme(
    primary = ElectricBlueBright,
    onPrimary = Color.White,
    primaryContainer = NavyCardElevated,
    onPrimaryContainer = Color(0xFF93C5FD),
    secondary = VioletPrimary,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFF281C4B),
    onSecondaryContainer = Color(0xFFC4B5FD),
    tertiary = CyanBright,
    onTertiary = NavyDeepest,
    tertiaryContainer = Color(0xFF102A3A),
    onTertiaryContainer = CyanBright,
    background = NavyDeepest,
    onBackground = TextPrimaryDark,
    surface = NavySurface,
    onSurface = TextPrimaryDark,
    surfaceVariant = NavyCard,
    onSurfaceVariant = TextSecondaryDark,
    surfaceContainerLowest = NavyDeepest,
    surfaceContainerLow = NavySurface,
    surfaceContainer = NavyCard,
    surfaceContainerHigh = NavyCardElevated,
    outline = NavyBorder,
    outlineVariant = Color(0xFF1C284D),
    error = Color(0xFFF43F5E),
    onError = Color.White
)

private val FuturisticLightColorScheme = lightColorScheme(
    primary = ElectricBlue,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFDBEAFE),
    onPrimaryContainer = Color(0xFF1E3A8A),
    secondary = VioletPrimary,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFEDE9FE),
    onSecondaryContainer = DeepPurpleAccent,
    tertiary = Color(0xFF0284C7),
    onTertiary = Color.White,
    background = LightBg,
    onBackground = LightTextPrimary,
    surface = LightSurface,
    onSurface = LightTextPrimary,
    surfaceVariant = LightCardElevated,
    onSurfaceVariant = LightTextSecondary,
    surfaceContainerLowest = LightBg,
    surfaceContainerLow = LightCard,
    surfaceContainer = LightSurface,
    surfaceContainerHigh = LightCardElevated,
    outline = LightBorder,
    outlineVariant = Color(0xFFE2E8F0),
    error = RoseAlert,
    onError = Color.White
)

val AppShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun PersonalAiTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) FuturisticDarkColorScheme else FuturisticLightColorScheme
    val extendedColors = if (darkTheme) DarkAiColors else LightAiColors

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window ?: return@SideEffect
            val insetsController = WindowCompat.getInsetsController(window, view)
            insetsController.isAppearanceLightStatusBars = !darkTheme
            insetsController.isAppearanceLightNavigationBars = !darkTheme
        }
    }

    CompositionLocalProvider(LocalAiColors provides extendedColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = AppTypography,
            shapes = AppShapes,
            content = content
        )
    }
}
