package com.metrolist.android

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@Composable
fun VyloraSplash(mulai: Boolean, onDone: () -> Unit) {
    val logo = remember { Animatable(0f) }
    val teks = remember { Animatable(0f) }
    val pudar = remember { Animatable(1f) }

    LaunchedEffect(mulai) {
        if (!mulai) return@LaunchedEffect
        logo.animateTo(1f, tween(900, easing = FastOutSlowInEasing))
        teks.animateTo(1f, tween(1600, easing = FastOutSlowInEasing))
        delay(700)
        pudar.animateTo(0f, tween(300))
        onDone()
    }

    Box(
        Modifier
            .fillMaxSize()
            .graphicsLayer { alpha = pudar.value }
            .background(Color.Black)
            // menahan sentuhan agar tidak tembus ke halaman di belakang
            .pointerInput(Unit) { detectTapGestures { } },
        contentAlignment = Alignment.Center,
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Image(
                painter = painterResource(R.drawable.ic_vylora_foreground),
                contentDescription = null,
                modifier = Modifier.size(270.dp).graphicsLayer {
                    // p 0 = kecil di bawah, p 1 = ukuran penuh di tengah
                    val p = logo.value
                    translationY = (1f - p) * 420.dp.toPx()
                    scaleX = 0.3f + 0.7f * p
                    scaleY = 0.3f + 0.7f * p
                },
            )
            Text(
                "Vylora",
                color = Color.White,
                fontSize = 34.sp,
                fontWeight = FontWeight.Bold,
                // offset buat nutup ruang kosong di gambar logo
                // teks udah di tengah dari awal, cuma dibuka pelan dari kiri
                modifier = Modifier.offset(y = (-52).dp).drawWithContent {
                    clipRect(right = size.width * teks.value) {
                        this@drawWithContent.drawContent()
                    }
                },
            )
        }
    }
}
