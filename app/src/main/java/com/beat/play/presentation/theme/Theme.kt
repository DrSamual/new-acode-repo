package com.beat.play.presentation.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = PrimaryOrange,
    onPrimary = TextPrimary,
    primaryContainer = PrimaryOrangeDark,
    onPrimaryContainer = TextPrimary,
    secondary = SecondaryBlue,
    onSecondary = TextPrimary,
    secondaryContainer = SecondaryBlueLight,
    onSecondaryContainer = TextPrimary,
    tertiary = AccentTeal,
    onTertiary = TextPrimary,
    tertiaryContainer = AccentTeal.copy(alpha = 0.2f),
    onTertiaryContainer = AccentTeal,
    background = BackgroundDark,
    onBackground = TextPrimary,
    surface = BackgroundCard,
    onSurface = TextPrimary,
    surfaceVariant = BackgroundElevated,
    onSurfaceVariant = TextSecondary,
    error = Error,
    onError = TextPrimary,
    errorContainer = Error.copy(alpha = 0.2f),
    onErrorContainer = Error,
    outline = TextTertiary,
    outlineVariant = TextDisabled,
    scrim = Color.Black.copy(alpha = 0.5f),
    inverseSurface = TextPrimary,
    inverseOnSurface = BackgroundDark,
    inversePrimary = PrimaryOrangeLight,
    surfaceTint = PrimaryOrange.copy(alpha = 0.1f)
)

private val LightColorScheme = lightColorScheme(
    primary = PrimaryOrange,
    onPrimary = Color.White,
    primaryContainer = PrimaryOrangeLight,
    onPrimaryContainer = Color(0xFF2D1608),
    secondary = SecondaryBlue,
    onSecondary = Color.White,
    secondaryContainer = SecondaryBlueLight,
    onSecondaryContainer = Color(0xFF001D3D),
    tertiary = AccentTeal,
    onTertiary = Color.White,
    tertiaryContainer = AccentTeal.copy(alpha = 0.15f),
    onTertiaryContainer = Color(0xFF003D33),
    background = Color(0xFFF8F9FA),
    onBackground = Color(0xFF1A1A2E),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF1A1A2E),
    surfaceVariant = Color(0xFFF0F0F5),
    onSurfaceVariant = Color(0xFF4A4A5A),
    error = Error,
    onError = Color.White,
    errorContainer = Error.copy(alpha = 0.15f),
    onErrorContainer = Color(0xFF5C1212),
    outline = Color(0xFFB0B0C0),
    outlineVariant = Color(0xFFE0E0E8),
    scrim = Color.Black.copy(alpha = 0.4f),
    inverseSurface = Color(0xFF1A1A2E),
    inverseOnSurface = Color(0xFFF8F9FA),
    inversePrimary = PrimaryOrangeDark,
    surfaceTint = PrimaryOrange.copy(alpha = 0.08f)
)

@Composable
fun BeatPlayTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            window.navigationBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
            WindowCompat.getInsetsController(window, view).isAppearanceLightNavigationBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
