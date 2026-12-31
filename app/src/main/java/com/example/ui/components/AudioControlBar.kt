package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeMute
import androidx.compose.material.icons.automirrored.rounded.VolumeOff
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.audio.AudioPlaybackUiState
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.GoldOnContainer
import com.example.ui.theme.GoldSoft
import com.example.ui.theme.SageContainer
import com.example.ui.theme.SageDark
import com.example.ui.theme.SagePrimary
import com.example.ui.theme.Terracotta
import kotlin.math.roundToInt

/**
 * Animated mini equalizer bars providing clear visual feedback while audio is playing.
 */
@Composable
fun AudioPlayingBars(
    isPlaying: Boolean,
    tint: Color = SagePrimary,
    modifier: Modifier = Modifier,
) {
    val transition = rememberInfiniteTransition(label = "audio_bars")
    val bar1 by transition.animateFloat(
        initialValue = 0.35f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(420), RepeatMode.Reverse),
        label = "b1",
    )
    val bar2 by transition.animateFloat(
        initialValue = 0.85f,
        targetValue = 0.25f,
        animationSpec = infiniteRepeatable(tween(340), RepeatMode.Reverse),
        label = "b2",
    )
    val bar3 by transition.animateFloat(
        initialValue = 0.45f,
        targetValue = 0.95f,
        animationSpec = infiniteRepeatable(tween(500), RepeatMode.Reverse),
        label = "b3",
    )

    Row(
        modifier = modifier.height(20.dp),
        horizontalArrangement = Arrangement.spacedBy(3.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        val h1 = if (isPlaying) (18f * bar1).dp else 6.dp
        val h2 = if (isPlaying) (18f * bar2).dp else 10.dp
        val h3 = if (isPlaying) (18f * bar3).dp else 6.dp
        listOf(h1, h2, h3).forEach { barHeight ->
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(barHeight)
                    .clip(RoundedCornerShape(50))
                    .background(tint),
            )
        }
    }
}

/**
 * Docked centralized audio control bar shared across all 12 learning modules.
 * Provides Play/Pause, Replay, Stop, live visual playing indicator, source badge, and Volume slider.
 */
@Composable
fun GlobalAudioControlBar(
    audioState: AudioPlaybackUiState,
    onTogglePlayPause: () -> Unit,
    onReplay: () -> Unit,
    onStop: () -> Unit,
    onVolumeChange: (Float) -> Unit,
    onToggleMute: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var showVolumeSlider by remember { mutableStateOf(false) }

    AnimatedVisibility(
        visible = audioState.hasLastRequest || audioState.isPlaying || audioState.isPaused,
        enter = expandVertically() + fadeIn(),
        exit = shrinkVertically() + fadeOut(),
        modifier = modifier,
    ) {
        Surface(
            color = if (audioState.isPlaying) GoldSoft else MaterialTheme.colorScheme.surface,
            border = BorderStroke(
                width = if (audioState.isPlaying) 1.5.dp else 1.dp,
                color = if (audioState.isPlaying) GoldAccent else SagePrimary.copy(alpha = 0.25f),
            ),
            shadowElevation = 4.dp,
            shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("global_audio_bar"),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp, vertical = 6.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Surface(
                        shape = CircleShape,
                        color = if (audioState.isPlaying) SageContainer else MaterialTheme.colorScheme.surfaceVariant,
                        modifier = Modifier.size(38.dp),
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            AudioPlayingBars(
                                isPlaying = audioState.isPlaying,
                                tint = if (audioState.isPlaying) SageDark else MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }

                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(horizontal = 6.dp),
                    ) {
                        Text(
                            text = audioState.activeLabel.ifBlank { "Bu Guru Salma" },
                            style = MaterialTheme.typography.labelLarge,
                            color = SageDark,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            val statusText = when {
                                audioState.isPlaying -> stringResource(R.string.audio_state_playing)
                                audioState.isPaused -> stringResource(R.string.audio_state_paused)
                                else -> stringResource(R.string.audio_state_ready)
                            }
                            Text(
                                text = statusText,
                                style = MaterialTheme.typography.labelSmall,
                                color = if (audioState.isPlaying) GoldOnContainer else MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = if (audioState.isCurrentRecorded) SageContainer else GoldContainer,
                            ) {
                                Text(
                                    text = if (audioState.isCurrentRecorded) {
                                        stringResource(R.string.audio_badge_recorded)
                                    } else {
                                        stringResource(R.string.audio_badge_offline)
                                    },
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (audioState.isCurrentRecorded) SageDark else GoldOnContainer,
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 1.dp),
                                )
                            }
                        }
                    }

                    IconButton(
                        onClick = onTogglePlayPause,
                        modifier = Modifier.testTag("audio_bar_play_pause"),
                    ) {
                        Icon(
                            imageVector = if (audioState.isPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                            contentDescription = if (audioState.isPlaying) {
                                stringResource(R.string.cd_audio_pause)
                            } else {
                                stringResource(R.string.cd_audio_play)
                            },
                            tint = SageDark,
                        )
                    }

                    IconButton(
                        onClick = onReplay,
                        modifier = Modifier.testTag("audio_bar_replay"),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Replay,
                            contentDescription = stringResource(R.string.cd_audio_replay),
                            tint = GoldOnContainer,
                        )
                    }

                    IconButton(
                        onClick = onStop,
                        modifier = Modifier.testTag("audio_bar_stop"),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Stop,
                            contentDescription = stringResource(R.string.cd_audio_stop),
                            tint = Terracotta,
                        )
                    }

                    IconButton(
                        onClick = { showVolumeSlider = !showVolumeSlider },
                        modifier = Modifier.testTag("audio_bar_volume_toggle"),
                    ) {
                        val volIcon = when {
                            audioState.isMuted || audioState.volume == 0f -> Icons.AutoMirrored.Rounded.VolumeOff
                            audioState.volume < 0.5f -> Icons.AutoMirrored.Rounded.VolumeMute
                            else -> Icons.AutoMirrored.Rounded.VolumeUp
                        }
                        Icon(
                            imageVector = volIcon,
                            contentDescription = stringResource(R.string.cd_audio_volume),
                            tint = if (showVolumeSlider) SagePrimary else SageDark,
                        )
                    }
                }

                AnimatedVisibility(visible = showVolumeSlider) {
                    AudioVolumeSliderRow(
                        volume = audioState.volume,
                        isMuted = audioState.isMuted,
                        onVolumeChange = onVolumeChange,
                        onToggleMute = onToggleMute,
                    )
                }
            }
        }
    }
}

@Composable
fun AudioVolumeSliderRow(
    volume: Float,
    isMuted: Boolean,
    onVolumeChange: (Float) -> Unit,
    onToggleMute: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val percent = if (isMuted) 0 else (volume * 100f).roundToInt()
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp, vertical = 2.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        IconButton(
            onClick = onToggleMute,
            modifier = Modifier.testTag("audio_volume_mute_button"),
        ) {
            Icon(
                imageVector = if (isMuted || volume == 0f) {
                    Icons.AutoMirrored.Rounded.VolumeOff
                } else {
                    Icons.AutoMirrored.Rounded.VolumeUp
                },
                contentDescription = stringResource(R.string.cd_audio_mute),
                tint = if (isMuted) Terracotta else SageDark,
            )
        }
        Slider(
            value = if (isMuted) 0f else volume,
            onValueChange = onVolumeChange,
            valueRange = 0f..1f,
            colors = SliderDefaults.colors(
                thumbColor = GoldAccent,
                activeTrackColor = SagePrimary,
                inactiveTrackColor = SageContainer,
            ),
            modifier = Modifier
                .weight(1f)
                .testTag("audio_volume_slider"),
        )
        Text(
            text = "$percent%",
            style = MaterialTheme.typography.labelLarge,
            color = SageDark,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.width(44.dp),
        )
    }
}

@Composable
fun AudioVolumeDialog(
    audioState: AudioPlaybackUiState,
    onVolumeChange: (Float) -> Unit,
    onToggleMute: () -> Unit,
    onDismiss: () -> Unit,
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = stringResource(R.string.audio_volume_title),
                style = MaterialTheme.typography.titleLarge,
                color = SageDark,
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                AudioVolumeSliderRow(
                    volume = audioState.volume,
                    isMuted = audioState.isMuted,
                    onVolumeChange = onVolumeChange,
                    onToggleMute = onToggleMute,
                )
                Text(
                    text = if (audioState.isMuted) {
                        stringResource(R.string.audio_volume_muted)
                    } else {
                        "Volume berlaku untuk seluruh rekaman dan panduan audio di 12 menu belajar."
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Selesai", color = SagePrimary)
            }
        },
    )
}
