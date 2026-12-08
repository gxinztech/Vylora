package com.metrolist.shared.ui.theme

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp
import com.metrolist.shared.settings.Settings
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.HazeTint
import dev.chrisbanes.haze.hazeEffect
import dev.chrisbanes.haze.hazeSource

// Satu state buat seluruh app: konten halaman jadi sumber blur, bar bawah dan mini player yang memburamkannya
val GlassHazeState = HazeState()

val LocalGlassHaze = staticCompositionLocalOf { GlassHazeState }

// Tepi kaca: terang di sudut kiri atas, hampir hilang di tengah, terang tipis lagi di kanan bawah
private val GlassEdgeBrush =
    Brush.linearGradient(
        listOf(Color.White.copy(alpha = 0.55f), Color.White.copy(alpha = 0.06f), Color.White.copy(alpha = 0.24f)),
    )

val GlassBorder = BorderStroke(1.dp, GlassEdgeBrush)

/** Tandai konten ini sebagai bahan yang diburamkan oleh permukaan kaca. */
@Composable
fun Modifier.glassSource(): Modifier = hazeSource(LocalGlassHaze.current)

/** Border kaca; null saat Liquid Glass mati. */
@Composable
fun glassBorder(): BorderStroke? = if (Settings.shared.liquidGlass) GlassBorder else null

/** Isi kaca: blur isi di belakangnya, tint netral tipis, dan kilau di bagian atas. Mati = hitam polos. */
@Composable
fun Modifier.glassBackdrop(): Modifier {
    if (!Settings.shared.liquidGlass) return this.background(Color.Black)
    val surface = MaterialTheme.colorScheme.surface
    return this
        .hazeEffect(LocalGlassHaze.current) {
            blurRadius = 16.dp
            noiseFactor = 0.015f
            backgroundColor = surface
            tints = listOf(HazeTint(surface.copy(alpha = 0.1f)))
        }.background(Brush.verticalGradient(listOf(Color.White.copy(alpha = 0.08f), Color.Transparent)))
}

@Composable
fun Modifier.liquidGlass(shape: Shape): Modifier {
    val base = this.clip(shape).glassBackdrop()
    return if (Settings.shared.liquidGlass) base.border(GlassBorder, shape) else base
}
