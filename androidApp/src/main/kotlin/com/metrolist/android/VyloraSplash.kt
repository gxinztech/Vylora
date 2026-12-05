package com.metrolist.android

import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.*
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
        teks.animateTo(1f, tween(700, easing = FastOutSlowInEasing))
        delay(500)
        pudar.animateTo(0f, tween(300))
        onDone()
        }

    Box(
        Modifier.fillMaxSize()
            .graphicsLayer { alpha = pudar.value }
            .background(Color.Black)
            .pointerInput(Unit) { detectTapGestures { } }, // biar ga tembus ke belakang
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Image(
                painter = painterResource(R.drawable.ic_vylora_foreground),
                contentDescription = null,
                modifier = Modifier.size(270.dp).graphicsLayer {
                    val p = logo.value
                    translationY = (1f - p) * 420.dp.toPx() // mulai dari bawah
                    scaleX = 0.3f + 0.7f * p
                    scaleY = 0.3f + 0.7f * p
                }
            )
            Text(
                "Vylora",
                color = Color.White,
                fontSize = 34.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.offset(y = (-52).dp).drawWithContent {
                    clipRect(right = size.width * teks.value) {
                        this@drawWithContent.drawContent()
                    }
                }
            )
        }
    }
}
