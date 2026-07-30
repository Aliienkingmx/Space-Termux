package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val GameSpaceColorScheme = darkColorScheme(
    primary = CyberCyan,
    onPrimary = DarkObsidian,
    primaryContainer = Color(0xFF003640),
    onPrimaryContainer = CyberCyan,
    secondary = NeonPurple,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFF38105B),
    onSecondaryContainer = NeonPurple,
    tertiary = LaserGreen,
    onTertiary = DarkObsidian,
    tertiaryContainer = Color(0xFF00381C),
    onTertiaryContainer = LaserGreen,
    background = DarkObsidian,
    onBackground = TextPrimary,
    surface = DarkCardSurface,
    onSurface = TextPrimary,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = TextSecondary,
    outline = DarkCardBorder,
    error = DangerRed,
    onError = Color.White
)

@Composable
fun GameSpaceTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = GameSpaceColorScheme,
        typography = Typography,
        content = content
    )
}

// Keep backward compatibility wrapper
@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = true,
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    GameSpaceTheme(content = content)
}
