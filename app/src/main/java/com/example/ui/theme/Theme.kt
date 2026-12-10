package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DayColorScheme = lightColorScheme(
    primary = SunnyOrange,
    onPrimary = SoftWhite,
    primaryContainer = MangoYellow,
    onPrimaryContainer = InkDark,
    secondary = SkyBlue,
    onSecondary = SoftWhite,
    secondaryContainer = DaySkyBottom,
    onSecondaryContainer = InkDark,
    tertiary = MeadowGreen,
    onTertiary = SoftWhite,
    background = CreamSurface,
    onBackground = InkDark,
    surface = SoftWhite,
    onSurface = InkDark,
    surfaceVariant = CreamSurface,
    onSurfaceVariant = InkMuted,
    error = CoralRed,
    onError = SoftWhite
)

private val NightColorScheme = darkColorScheme(
    primary = MangoYellow,
    onPrimary = InkDark,
    primaryContainer = RoyalPurple,
    onPrimaryContainer = NightInkLight,
    secondary = SkyBlue,
    onSecondary = InkDark,
    secondaryContainer = NightCardSurface,
    onSecondaryContainer = NightInkLight,
    tertiary = TurquoiseTeal,
    onTertiary = InkDark,
    background = NightSkyTop,
    onBackground = NightInkLight,
    surface = NightCardSurface,
    onSurface = NightInkLight,
    surfaceVariant = NightSkyMid,
    onSurfaceVariant = NightInkMuted,
    error = CoralRed,
    onError = SoftWhite
)

@Composable
fun BaalGuruTheme(
    isNightMode: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (isNightMode) NightColorScheme else DayColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
