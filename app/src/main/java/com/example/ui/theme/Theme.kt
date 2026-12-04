package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection

private val WahaColorScheme = lightColorScheme(
    primary = OasisPrimary,
    onPrimary = OasisTextLight,
    primaryContainer = OasisAccent,
    onPrimaryContainer = OasisAccentText,
    secondary = OasisPrimaryLight,
    onSecondary = OasisTextLight,
    background = OasisBackground,
    onBackground = OasisTextPrimary,
    surface = OasisSurface,
    onSurface = OasisTextPrimary,
    surfaceVariant = OasisCardSoft,
    onSurfaceVariant = OasisTextSecondary,
    outline = OasisBorder,
    error = OasisError,
    onError = OasisTextLight
)

@Composable
fun MyApplicationTheme(
    content: @Composable () -> Unit
) {
    // RTL Arabic support is enforced for authentic Libyan oasis experience
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        MaterialTheme(
            colorScheme = WahaColorScheme,
            typography = Typography,
            content = content
        )
    }
}
