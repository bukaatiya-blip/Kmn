package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp

private val StadiumDarkColorScheme = darkColorScheme(
    primary = ChampionshipGold,
    onPrimary = PitchAbyss,
    primaryContainer = ChampionshipGoldSoft,
    onPrimaryContainer = ChampionshipGold,
    secondary = PitchLime,
    onSecondary = PitchAbyss,
    secondaryContainer = PitchLimeSoft,
    onSecondaryContainer = PitchLime,
    tertiary = SkyCyan,
    onTertiary = PitchAbyss,
    tertiaryContainer = SkyCyanSoft,
    onTertiaryContainer = SkyCyan,
    error = CoralAlert,
    onError = PitchAbyss,
    errorContainer = CoralAlertSoft,
    onErrorContainer = CoralAlert,
    background = PitchAbyss,
    onBackground = FloodlightIvory,
    surface = PitchSurface,
    onSurface = FloodlightIvory,
    surfaceVariant = PitchElevated,
    onSurfaceVariant = FloodlightMuted,
    outline = PitchBorder,
    outlineVariant = PitchHighlight,
    surfaceContainerLowest = PitchAbyss,
    surfaceContainerLow = PitchSurface,
    surfaceContainer = PitchElevated,
    surfaceContainerHigh = PitchHighlight,
    surfaceContainerHighest = PitchBorder
)

private val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun GuessPlayerTheme(
    content: @Composable () -> Unit
) {
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        MaterialTheme(
            colorScheme = StadiumDarkColorScheme,
            typography = AppTypography,
            shapes = AppShapes,
            content = content
        )
    }
}
