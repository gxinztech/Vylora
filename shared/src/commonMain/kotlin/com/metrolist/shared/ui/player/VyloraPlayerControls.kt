/**
 * Metrolist Project (C) 2026
 * Licensed under GPL-3.0 | See git history for contributors
 */

package com.metrolist.shared.ui.player

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.metrolist.shared.generated.resources.Res
import com.metrolist.shared.generated.resources.action_like
import com.metrolist.shared.generated.resources.lyrics
import com.metrolist.shared.generated.resources.more_options
import com.metrolist.shared.generated.resources.now_playing
import com.metrolist.shared.generated.resources.queue
import com.metrolist.shared.generated.resources.share
import com.metrolist.shared.generated.resources.sleep_timer
import com.metrolist.shared.generated.resources.mute
import com.metrolist.shared.generated.resources.next
import com.metrolist.shared.generated.resources.pause
import com.metrolist.shared.generated.resources.play
import com.metrolist.shared.generated.resources.previous
import com.metrolist.shared.generated.resources.repeat
import com.metrolist.shared.generated.resources.shuffle
import com.metrolist.shared.generated.resources.unlike
import com.metrolist.shared.generated.resources.volume
import com.metrolist.shared.ui.components.images.AsyncImage
import com.metrolist.shared.ui.haptics.HapticEvent
import com.metrolist.shared.ui.haptics.rememberMetrolistHaptics
import com.metrolist.shared.ui.icons.MetrolistIcons
import com.metrolist.shared.ui.navigation.navigationPopupSource
import com.metrolist.shared.ui.theme.liquidGlass
import org.jetbrains.compose.resources.stringResource

@Composable
private fun GlassCircleButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    size: Dp = 44.dp,
    content: @Composable () -> Unit,
) {
    Box(
        modifier =
            modifier
                .size(size)
                .liquidGlass(CircleShape)
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = onClick,
                ),
        contentAlignment = Alignment.Center,
    ) {
        content()
    }
}

@Composable
internal fun VyloraTitleActions(
    isLiked: Boolean,
    onLikeClick: () -> Unit,
    onMoreClick: () -> Unit,
    contentColor: Color,
) {
    val haptics = rememberMetrolistHaptics()
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
        GlassCircleButton(onClick = {
            haptics.toggle(!isLiked)
            onLikeClick()
        }) {
            Icon(
                imageVector = if (isLiked) MetrolistIcons.Filled.Favorite else MetrolistIcons.Outlined.FavoriteBorder,
                contentDescription = stringResource(if (isLiked) Res.string.unlike else Res.string.action_like),
                tint = contentColor,
                modifier = Modifier.size(22.dp),
            )
        }
        GlassCircleButton(
            onClick = {
                haptics.perform(HapticEvent.PRESS)
                onMoreClick()
            },
            modifier = Modifier.navigationPopupSource(),
        ) {
            Icon(
                imageVector = MetrolistIcons.Default.MoreVert,
                contentDescription = stringResource(Res.string.more_options),
                tint = contentColor,
                modifier = Modifier.size(22.dp),
            )
        }
    }
}

@Composable
private fun BareIconButton(
    icon: ImageVector,
    description: String,
    tint: Color,
    iconSize: Dp,
    onClick: () -> Unit,
) {
    Box(
        modifier =
            Modifier
                .size(56.dp)
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = onClick,
                ),
        contentAlignment = Alignment.Center,
    ) {
        Icon(imageVector = icon, contentDescription = description, tint = tint, modifier = Modifier.size(iconSize))
    }
}

@Composable
internal fun VyloraTransportRow(
    isPlaying: Boolean,
    isLoading: Boolean,
    isShuffleOn: Boolean,
    repeatMode: Int,
    onToggleShuffle: () -> Unit,
    onToggleRepeat: () -> Unit,
    onSkipPrevious: () -> Unit,
    onTogglePlay: () -> Unit,
    onSkipNext: () -> Unit,
    contentColor: Color,
    modifier: Modifier = Modifier,
) {
    val haptics = rememberMetrolistHaptics()
    val dim = contentColor.copy(alpha = 0.55f)
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        BareIconButton(
            icon = MetrolistIcons.Rounded.Shuffle,
            description = stringResource(Res.string.shuffle),
            tint = if (isShuffleOn) contentColor else dim,
            iconSize = 24.dp,
            onClick = {
                haptics.toggle(!isShuffleOn)
                onToggleShuffle()
            },
        )
        BareIconButton(
            icon = MetrolistIcons.Rounded.SkipPrevious,
            description = stringResource(Res.string.previous),
            tint = contentColor,
            iconSize = 36.dp,
            onClick = {
                haptics.perform(HapticEvent.PRESS)
                onSkipPrevious()
            },
        )
        Box(modifier = Modifier.size(72.dp), contentAlignment = Alignment.Center) {
            if (isLoading) {
                CircularProgressIndicator(color = contentColor, strokeWidth = 3.dp, modifier = Modifier.size(40.dp))
            } else {
                BareIconButton(
                    icon = if (isPlaying) MetrolistIcons.Rounded.Pause else MetrolistIcons.Rounded.PlayArrow,
                    description = stringResource(if (isPlaying) Res.string.pause else Res.string.play),
                    tint = contentColor,
                    iconSize = 64.dp,
                    onClick = onTogglePlay,
                )
            }
        }
        BareIconButton(
            icon = MetrolistIcons.Rounded.SkipNext,
            description = stringResource(Res.string.next),
            tint = contentColor,
            iconSize = 36.dp,
            onClick = {
                haptics.perform(HapticEvent.PRESS)
                onSkipNext()
            },
        )
        BareIconButton(
            icon = if (repeatMode == 1) MetrolistIcons.Rounded.RepeatOne else MetrolistIcons.Rounded.Repeat,
            description = stringResource(Res.string.repeat),
            tint = if (repeatMode != 0) contentColor else dim,
            iconSize = 24.dp,
            onClick = {
                haptics.perform(HapticEvent.PRESS)
                onToggleRepeat()
            },
        )
    }
}

@Composable
internal fun VyloraVolumeRow(
    volume: Float,
    onVolumeChange: (Float) -> Unit,
    contentColor: Color,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = MetrolistIcons.AutoMirrored.Filled.VolumeOff,
            contentDescription = stringResource(Res.string.mute),
            tint = contentColor.copy(alpha = 0.7f),
            modifier = Modifier.size(20.dp).clickable { onVolumeChange(0f) },
        )
        Slider(
            value = volume.coerceIn(0f, 1f),
            onValueChange = onVolumeChange,
            modifier = Modifier.weight(1f),
            colors =
                SliderDefaults.colors(
                    thumbColor = contentColor,
                    activeTrackColor = contentColor,
                    inactiveTrackColor = contentColor.copy(alpha = 0.25f),
                ),
        )
        Icon(
            imageVector = MetrolistIcons.AutoMirrored.Filled.VolumeUp,
            contentDescription = stringResource(Res.string.volume),
            tint = contentColor.copy(alpha = 0.7f),
            modifier = Modifier.size(20.dp).clickable { onVolumeChange(1f) },
        )
    }
}

internal val VyloraBleedBlue = Color(0xFF5C8DC4)
private val VyloraBleedBlueDeep = Color(0xFF4A78AE)

@Composable
internal fun VyloraBleedBackground(
    artworkUrl: String,
    modifier: Modifier = Modifier,
) {
    Box(modifier = modifier.fillMaxSize().background(Brush.verticalGradient(listOf(VyloraBleedBlue, VyloraBleedBlueDeep)))) {
        Box(modifier = Modifier.fillMaxWidth().fillMaxHeight(0.62f)) {
            AsyncImage(
                url = artworkUrl,
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop,
            )
            Box(
                modifier =
                    Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                0.55f to Color.Transparent,
                                1f to VyloraBleedBlue,
                            ),
                        ),
            )
        }
    }
}

@Composable
internal fun VyloraPlayerHeader(
    title: String,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = stringResource(Res.string.now_playing),
            style = MaterialTheme.typography.labelLarge,
            color = Color.White.copy(alpha = 0.85f),
            maxLines = 1,
        )
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = Color.White,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            textAlign = TextAlign.Center,
        )
    }
}

@Composable
internal fun VyloraBottomActions(
    isLyricsVisible: Boolean,
    isSleepTimerActive: Boolean,
    onLyricsClick: () -> Unit,
    onQueueClick: () -> Unit,
    onShareClick: () -> Unit,
    onSleepTimerClick: (() -> Unit)?,
    modifier: Modifier = Modifier,
) {
    val haptics = rememberMetrolistHaptics()
    val on = Color.White
    val off = Color.White.copy(alpha = 0.75f)
    Row(
        modifier = modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        BareIconButton(
            icon = MetrolistIcons.Default.Lyrics,
            description = stringResource(Res.string.lyrics),
            tint = if (isLyricsVisible) on else off,
            iconSize = 24.dp,
            onClick = {
                haptics.toggle(!isLyricsVisible)
                onLyricsClick()
            },
        )
        BareIconButton(
            icon = MetrolistIcons.AutoMirrored.Filled.QueueMusic,
            description = stringResource(Res.string.queue),
            tint = off,
            iconSize = 24.dp,
            onClick = {
                haptics.perform(HapticEvent.PRESS)
                onQueueClick()
            },
        )
        BareIconButton(
            icon = MetrolistIcons.Default.Share,
            description = stringResource(Res.string.share),
            tint = off,
            iconSize = 24.dp,
            onClick = {
                haptics.perform(HapticEvent.PRESS)
                onShareClick()
            },
        )
        BareIconButton(
            icon = MetrolistIcons.Default.Bedtime,
            description = stringResource(Res.string.sleep_timer),
            tint = if (isSleepTimerActive) on else off,
            iconSize = 24.dp,
            onClick = {
                haptics.perform(HapticEvent.PRESS)
                onSleepTimerClick?.invoke()
            },
        )
    }
}
