package com.metrolist.shared.ui.theme

import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.material3.MotionScheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import com.metrolist.shared.ui.haptics.MetrolistHapticsProvider

private val LightColors =
    lightColorScheme(
        primary = Color(0xFF5E35B1),
        onPrimary = Color.White,
        secondary = Color(0xFF7C4DFF),
        onSecondary = Color.White,
        background = Color(0xFFF6F2FF),
        onBackground = Color(0xFF1C1826),
        surface = Color.White,
        onSurface = Color(0xFF1C1826),
        error = Color(0xFFB00020),
        onError = Color.White,
    )

private val DarkColors =
    darkColorScheme(
        primary = Color(0xFFB39DFF),
        onPrimary = Color(0xFF1D0A4F),
        secondary = Color(0xFFCDBDFF),
        onSecondary = Color(0xFF1D0A4F),
        background = Color(0xFF0E0B16),
        onBackground = Color(0xFFEDE8F7),
        surface = Color(0xFF13101D),
        onSurface = Color(0xFFEDE8F7),
        error = Color(0xFFCF6679),
        onError = Color.Black,
    )

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun MetrolistTheme(
    useDarkTheme: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colors = if (useDarkTheme) DarkColors else LightColors

    val motionScheme = remember { MotionScheme.expressive() }
    MaterialExpressiveTheme(
        colorScheme = animateColorScheme(colors, motionScheme),
        motionScheme = motionScheme,
        typography = Typography(),
        content = { MetrolistHapticsProvider(content) },
    )
}
