package com.example.appmibancosem2.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val MiBancoColorScheme = lightColorScheme(
    primary = NavyPrimary,
    secondary = GoldAccent,
    background = GrayLight,
    surface = Color.White,
    error = RedNegative,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = Color.Black,
    onSurface = Color.Black
)

@Composable
fun AppMiBancoSem2Theme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = MiBancoColorScheme,
        typography = Typography,
        content = content
    )
}
