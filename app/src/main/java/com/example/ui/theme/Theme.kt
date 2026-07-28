package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val LightColorScheme = lightColorScheme(
    primary = GenzPrimary,
    onPrimary = Color.White,
    primaryContainer = GenzPrimaryContainer,
    onPrimaryContainer = GenzOnPrimaryContainer,
    secondary = GenzSecondary,
    secondaryContainer = GenzSecondaryContainer,
    onSecondaryContainer = GenzOnSecondaryContainer,
    tertiary = GenzTertiary,
    tertiaryContainer = GenzTertiaryContainer,
    onTertiaryContainer = GenzOnTertiaryContainer,
    background = GenzBackground,
    onBackground = Color(0xFF1B1B1F),
    surface = GenzSurface,
    onSurface = Color(0xFF1B1B1F),
    surfaceVariant = GenzSurfaceVariant,
    onSurfaceVariant = Color(0xFF44474E),
    outline = GenzOutline
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF9ECBFF),
    onPrimary = Color(0xFF00325A),
    primaryContainer = Color(0xFF00497D),
    onPrimaryContainer = Color(0xFFD1E4FF),
    secondary = Color(0xFF80D5D4),
    secondaryContainer = Color(0xFF004F4F),
    background = DarkBackground,
    surface = DarkSurface,
    surfaceVariant = DarkSurfaceVariant,
    outline = Color(0xFF8E9099)
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // Keep consistent enterprise theme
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

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
