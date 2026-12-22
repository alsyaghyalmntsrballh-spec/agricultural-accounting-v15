package com.qahim.agricultural.v15.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val AgriculturalColors = lightColorScheme(
    primary = Color(0xFF0D5B46),
    onPrimary = Color.White,
    secondary = Color(0xFFB38A3E),
    background = Color(0xFFF7F5ED),
    surface = Color.White
)

@Composable
fun V15Theme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = AgriculturalColors, content = content)
}
