package com.metrolist.shared.ui.theme

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp

// Tepi kaca: terang di sudut kiri atas, hampir hilang di tengah, terang tipis lagi di kanan bawah
private val GlassEdgeBrush =
    Brush.linearGradient(
        listOf(Color.White.copy(alpha = 0.55f), Color.White.copy(alpha = 0.06f), Color.White.copy(alpha = 0.24f)),
    )

val GlassBorder = BorderStroke(1.dp, GlassEdgeBrush)

/** Permukaan kaca: dasar ungu tembus pandang, kilau di bagian atas, dan tepi bercahaya. */
@Composable
fun Modifier.liquidGlass(shape: Shape): Modifier {
    val scheme = MaterialTheme.colorScheme
    return this
        .clip(shape)
        .background(scheme.surfaceContainerHigh.copy(alpha = 0.6f))
        .background(Brush.verticalGradient(listOf(scheme.primary.copy(alpha = 0.26f), scheme.primary.copy(alpha = 0.08f))))
        .drawBehind {
            drawRect(Brush.verticalGradient(listOf(Color.White.copy(alpha = 0.16f), Color.Transparent), endY = size.height * 0.5f))
        }.border(GlassBorder, shape)
}
