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

/** Pensil garis buat sampul bawaan playlist, dibuat kecil di tengah supaya ada ruang kosong di sekelilingnya. */
fun vyloraPencil(tint: Color): ImageVector =
    ImageVector
        .Builder(
            name = "VyloraPencil",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            group(scaleX = 0.5f, scaleY = 0.5f, pivotX = 12f, pivotY = 12f) {
                path(
                    stroke = SolidColor(tint),
                    strokeLineWidth = 2.6f,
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
            }
        }.build()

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
