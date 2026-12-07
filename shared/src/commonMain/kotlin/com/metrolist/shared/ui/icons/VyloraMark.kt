package com.metrolist.shared.ui.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathBuilder
import androidx.compose.ui.graphics.vector.group
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

/** Logo Vylora versi garis saja (lingkaran + gelombang), tanpa isi warna. */
val VyloraMark: ImageVector by lazy {
    ImageVector
        .Builder(
            name = "VyloraMark",
            defaultWidth = 56.dp,
            defaultHeight = 56.dp,
            viewportWidth = 56f,
            viewportHeight = 56f,
        ).apply {
            // koordinat asli logo di kanvas 108, digeser supaya pas di kanvas 56
            group(translationX = -26f, translationY = -26f) {
                path(
                    stroke = SolidColor(Color.Black),
                    strokeLineWidth = 2.2f,
                ) {
                    moveTo(54f, 30f)
                    arcToRelative(24f, 24f, 0f, true, true, 0f, 48f)
                    arcToRelative(24f, 24f, 0f, true, true, 0f, -48f)
                    close()
                }
                path(
                    stroke = SolidColor(Color.Black),
                    strokeLineWidth = 2.8f,
                    strokeLineCap = StrokeCap.Round,
                ) {
                    bar(38.8f, 53.3f, 54.8f)
                    bar(43.1f, 52.4f, 55.9f)
                    bar(47.5f, 46.9f, 61.3f)
                    bar(51.8f, 41.5f, 66.7f)
                    bar(56.1f, 48.5f, 59.7f)
                    bar(60.5f, 44.4f, 63.7f)
                    bar(64.8f, 51.2f, 57.1f)
                    bar(69.1f, 53.3f, 54.8f)
                }
            }
        }.build()
}

private fun PathBuilder.bar(
    x: Float,
    top: Float,
    bottom: Float,
) {
    moveTo(x, top)
    verticalLineTo(bottom)
}

/** Pensil garis buat sampul bawaan playlist; warnanya ikut tint Icon. */
val VyloraPencil: ImageVector by lazy {
    ImageVector
        .Builder(
            name = "VyloraPencil",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = androidx.compose.ui.graphics.StrokeJoin.Round,
            ) {
                moveTo(4f, 20f)
                horizontalLineToRelative(4f)
                lineToRelative(10.5f, -10.5f)
                arcToRelative(2.828f, 2.828f, 0f, true, false, -4f, -4f)
                lineToRelative(-10.5f, 10.5f)
                verticalLineToRelative(4f)
                moveTo(13.5f, 6.5f)
                lineToRelative(4f, 4f)
            }
        }.build()
}

/** Panah ke bawah (garis); dipakai buat arah urutan, diputar kalau naik. */
val VyloraArrowDown: ImageVector by lazy {
    ImageVector
        .Builder(
            name = "VyloraArrowDown",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = androidx.compose.ui.graphics.StrokeJoin.Round,
            ) {
                moveTo(12f, 5f)
                verticalLineTo(19f)
                moveTo(6f, 13f)
                lineTo(12f, 19f)
                lineTo(18f, 13f)
            }
        }.build()
}

/** Ikon podcast (garis): titik siaran dengan gelombang di kiri dan kanan, plus gagang di bawah. */
val VyloraPodcast: ImageVector by lazy {
    ImageVector
        .Builder(
            name = "VyloraPodcast",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = androidx.compose.ui.graphics.StrokeJoin.Round,
            ) {
                moveTo(10.4f, 12.2f)
                arcToRelative(1.6f, 1.6f, 0f, true, true, 3.2f, 0f)
                arcToRelative(1.6f, 1.6f, 0f, true, true, -3.2f, 0f)
                moveTo(12f, 13.8f)
                lineTo(12f, 20f)
                moveTo(9f, 20f)
                lineTo(15f, 20f)
                moveTo(8.9f, 9.1f)
                arcTo(4.4f, 4.4f, 0f, false, false, 8.9f, 15.3f)
                moveTo(15.1f, 9.1f)
                arcTo(4.4f, 4.4f, 0f, false, true, 15.1f, 15.3f)
                moveTo(6.6f, 6.8f)
                arcTo(7.6f, 7.6f, 0f, false, false, 6.6f, 17.6f)
                moveTo(17.4f, 6.8f)
                arcTo(7.6f, 7.6f, 0f, false, true, 17.4f, 17.6f)
            }
        }.build()
}

/** Ikon daftar episode: tiga baris dengan titik di kiri, seperti di tampilan referensi. */
val VyloraEpisodeList: ImageVector by lazy {
    ImageVector
        .Builder(
            name = "VyloraEpisodeList",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round,
            ) {
                moveTo(4f, 7f)
                lineTo(4.01f, 7f)
                moveTo(4f, 12f)
                lineTo(4.01f, 12f)
                moveTo(4f, 17f)
                lineTo(4.01f, 17f)
                moveTo(9f, 7f)
                lineTo(20f, 7f)
                moveTo(9f, 12f)
                lineTo(20f, 12f)
                moveTo(9f, 17f)
                lineTo(20f, 17f)
            }
        }.build()
}
