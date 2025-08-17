package com.example.cleannote.feature_note.presentation.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = androidColors.White,
    background = DarkGray,
    onBackground = androidColors.White,
    surface = LightBlue,
    onSurface = DarkGray
)


@Composable
fun CleanNoteTheme(
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = Typography,
        content = content
    )
}