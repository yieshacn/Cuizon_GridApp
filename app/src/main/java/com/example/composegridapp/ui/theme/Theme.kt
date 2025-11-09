package com.example.composegridapp.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

// Main colors
private val LightColorScheme = lightColorScheme(
    primary = PurplePrimary,
    onPrimary = PurpleOnPrimary,
    secondary = PurpleSecondary,
    onSecondary = PurpleOnSecondary,
    primaryContainer = PurplePrimaryContainer,
    onPrimaryContainer = PurpleOnPrimaryContainer,
    surface = PurpleSurface,
    onSurface = PurpleOnSurface
)

private val DarkColorScheme = darkColorScheme(
    primary = PurplePrimaryVariant,
    onPrimary = PurpleOnPrimary,
    secondary = PurpleSecondary,
    onSecondary = PurpleOnSecondary,
    primaryContainer = PurplePrimaryContainer,
    onPrimaryContainer = PurpleOnPrimaryContainer,
    surface = PurpleSurface,
    onSurface = PurpleOnSurface
)

@Composable
fun ComposeGridAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}