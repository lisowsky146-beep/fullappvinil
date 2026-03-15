package com.example.vinylcollection.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val VinylScheme = lightColorScheme(
    primary = VinylGold,
    secondary = VinylBrown,
    background = VinylCream,
    surface = VinylCream,
    onBackground = VinylText,
    onSurface = VinylText
)

@Composable
fun VinylCollectionTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = VinylScheme,
        typography = Typography,
        content = content
    )
}
