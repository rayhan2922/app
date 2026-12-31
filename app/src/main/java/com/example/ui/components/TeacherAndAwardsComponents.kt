package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.Backspace
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Eco
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.LocalFlorist
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.WaterDrop
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.content.CountingObjectKind
import com.example.data.content.ShapeKind
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.GoldOnContainer
import com.example.ui.theme.GoldSoft
import com.example.ui.theme.SageContainer
import com.example.ui.theme.SageDark
import com.example.ui.theme.SagePrimary
import com.example.ui.theme.Terracotta
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Custom illustrated portrait for Bu Guru Salma (friendly Indonesian Muslim female teacher).
 */
@Composable
fun TeacherSalmaAvatar(
    modifier: Modifier = Modifier,
    size: Dp = 56.dp,
) {
    Surface(
        modifier = modifier.size(size),
        shape = CircleShape,
        color = GoldSoft,
        border = BorderStroke(2.dp, GoldAccent.copy(alpha = 0.7f)),
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = this.size.width
            val h = this.size.height

            // Soft sage background halo
            drawCircle(color = Color(0xFFEAF2EA), radius = w * 0.48f, center = Offset(w / 2f, h / 2f))

            // Hijab drape (shoulders)
            val drapePath = Path().apply {
                moveTo(w * 0.14f, h * 0.98f)
                quadraticTo(w * 0.2f, h * 0.62f, w * 0.5f, h * 0.6f)
                quadraticTo(w * 0.8f, h * 0.62f, w * 0.86f, h * 0.98f)
                close()
            }
            drawPath(path = drapePath, color = Color(0xFF5F7D65))

            // Outer hijab head hood
            drawCircle(color = Color(0xFF5F7D65), radius = w * 0.30f, center = Offset(w * 0.5f, h * 0.43f))

            // Cream inner hijab band (ciput)
            drawCircle(color = Color(0xFFF6EFE1), radius = w * 0.235f, center = Offset(w * 0.5f, h * 0.44f))

            // Warm friendly face
            drawCircle(color = Color(0xFFF5D0B2), radius = w * 0.205f, center = Offset(w * 0.5f, h * 0.46f))

            // Subtle rosy cheeks
            drawCircle(color = Color(0xFFE89E96).copy(alpha = 0.45f), radius = w * 0.045f, center = Offset(w * 0.38f, h * 0.50f))
            drawCircle(color = Color(0xFFE89E96).copy(alpha = 0.45f), radius = w * 0.045f, center = Offset(w * 0.62f, h * 0.50f))

            // Kind smiling eyes
            drawCircle(color = Color(0xFF2B352D), radius = w * 0.025f, center = Offset(w * 0.425f, h * 0.44f))
            drawCircle(color = Color(0xFF2B352D), radius = w * 0.025f, center = Offset(w * 0.575f, h * 0.44f))
            drawCircle(color = Color.White, radius = w * 0.009f, center = Offset(w * 0.432f, h * 0.433f))
            drawCircle(color = Color.White, radius = w * 0.009f, center = Offset(w * 0.582f, h * 0.433f))

            // Gentle eyebrows
            drawArc(
                color = Color(0xFF4B3D32),
                startAngle = 200f,
                sweepAngle = 140f,
                useCenter = false,
                topLeft = Offset(w * 0.37f, h * 0.36f),
                size = Size(w * 0.10f, h * 0.05f),
                style = Stroke(width = w * 0.018f, cap = StrokeCap.Round),
            )
            drawArc(
                color = Color(0xFF4B3D32),
                startAngle = 200f,
                sweepAngle = 140f,
                useCenter = false,
                topLeft = Offset(w * 0.53f, h * 0.36f),
                size = Size(w * 0.10f, h * 0.05f),
                style = Stroke(width = w * 0.018f, cap = StrokeCap.Round),
            )

            // Warm happy smile
            drawArc(
                color = Color(0xFF8C4E46),
                startAngle = 15f,
                sweepAngle = 150f,
                useCenter = false,
                topLeft = Offset(w * 0.42f, h * 0.48f),
                size = Size(w * 0.16f, h * 0.09f),
                style = Stroke(width = w * 0.022f, cap = StrokeCap.Round),
            )

            // Cream scarf fold detail
            val foldPath = Path().apply {
                moveTo(w * 0.28f, h * 0.67f)
                quadraticTo(w * 0.5f, h * 0.78f, w * 0.72f, h * 0.67f)
            }
            drawPath(
                path = foldPath,
                color = Color(0xFFDCE8DC),
                style = Stroke(width = w * 0.03f, cap = StrokeCap.Round),
            )

            // Tiny gold brooch pin on hijab
            drawCircle(color = Color(0xFFD9A74A), radius = w * 0.038f, center = Offset(w * 0.65f, h * 0.72f))
            drawCircle(color = Color(0xFFF7E9CA), radius = w * 0.016f, center = Offset(w * 0.65f, h * 0.72f))
        }
    }
}

@Composable
fun TeacherGuideCard(
    message: String,
    onSpeak: (() -> Unit)? = null,
    isPlaying: Boolean = false,
    onReplay: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        color = GoldSoft,
        border = BorderStroke(1.dp, GoldAccent.copy(alpha = if (isPlaying) 0.9f else 0.45f)),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .then(
                    if (onSpeak != null && onReplay == null) {
                        Modifier.clickable(onClick = onSpeak)
                    } else {
                        Modifier
                    },
                )
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .then(
                        if (onSpeak != null && onReplay != null) {
                            Modifier.clickable(onClick = onSpeak)
                        } else {
                            Modifier
                        },
                    ),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                TeacherSalmaAvatar(size = 50.dp)
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(2.dp),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Text(
                            text = "Bu Guru Salma",
                            style = MaterialTheme.typography.labelMedium,
                            color = GoldOnContainer,
                        )
                        Icon(
                            imageVector = Icons.Rounded.AutoAwesome,
                            contentDescription = null,
                            tint = GoldAccent,
                            modifier = Modifier.size(13.dp),
                        )
                    }
                    Text(
                        text = if (isPlaying) stringResource(R.string.salma_greeting_playing) else message,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF3E3524),
                    )
                }
                if (onSpeak != null && onReplay == null) {
                    IconButton(onClick = onSpeak) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                            contentDescription = stringResource(R.string.cd_salma_play),
                            tint = GoldOnContainer,
                            modifier = Modifier.size(20.dp),
                        )
                    }
                }
            }

            if (onSpeak != null && onReplay != null) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Button(
                        onClick = onSpeak,
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isPlaying) Terracotta else SagePrimary,
                            contentColor = Color.White,
                        ),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp),
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp)
                            .testTag("salma_greeting_play_button"),
                    ) {
                        Icon(
                            imageVector = if (isPlaying) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                            contentDescription = if (isPlaying) {
                                stringResource(R.string.cd_salma_stop)
                            } else {
                                stringResource(R.string.cd_salma_play)
                            },
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (isPlaying) {
                                stringResource(R.string.salma_greeting_stop)
                            } else {
                                stringResource(R.string.salma_greeting_play)
                            },
                            style = MaterialTheme.typography.labelLarge,
                            maxLines = 1,
                        )
                    }

                    OutlinedButton(
                        onClick = onReplay,
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.2.dp, GoldAccent),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = Color.White.copy(alpha = 0.72f),
                            contentColor = GoldOnContainer,
                        ),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp),
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp)
                            .testTag("salma_greeting_replay_button"),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Replay,
                            contentDescription = stringResource(R.string.cd_salma_replay),
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = stringResource(R.string.salma_greeting_replay),
                            style = MaterialTheme.typography.labelLarge,
                            maxLines = 1,
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ModuleHeaderBar(
    title: String,
    subtitle: String,
    stars: Int,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f),
        ) {
            IconButton(
                onClick = onBack,
                modifier = Modifier.testTag("module_back_button"),
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = stringResource(R.string.cd_back),
                    tint = SageDark,
                )
            }
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineSmall,
                    color = SageDark,
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        StarCounterPill(
            stars = stars,
            modifier = Modifier.padding(end = 8.dp),
        )
    }
}

@Composable
fun ShapeCanvasView(
    kind: ShapeKind,
    color: Color,
    modifier: Modifier = Modifier,
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val cx = w / 2f
        val cy = h / 2f
        val r = minOf(w, h) * 0.42f

        when (kind) {
            ShapeKind.CIRCLE -> drawCircle(color = color, radius = r, center = Offset(cx, cy))
            ShapeKind.SQUARE -> drawRoundRect(
                color = color,
                topLeft = Offset(cx - r * 0.88f, cy - r * 0.88f),
                size = Size(r * 1.76f, r * 1.76f),
                cornerRadius = CornerRadius(r * 0.16f),
            )
            ShapeKind.RECTANGLE -> drawRoundRect(
                color = color,
                topLeft = Offset(cx - r * 1.05f, cy - r * 0.65f),
                size = Size(r * 2.1f, r * 1.3f),
                cornerRadius = CornerRadius(r * 0.14f),
            )
            ShapeKind.OVAL -> drawOval(
                color = color,
                topLeft = Offset(cx - r * 1.02f, cy - r * 0.68f),
                size = Size(r * 2.04f, r * 1.36f),
            )
            ShapeKind.TRIANGLE -> {
                val p = Path().apply {
                    moveTo(cx, cy - r * 0.92f)
                    lineTo(cx + r * 0.95f, cy + r * 0.78f)
                    lineTo(cx - r * 0.95f, cy + r * 0.78f)
                    close()
                }
                drawPath(p, color = color)
            }
            ShapeKind.STAR -> {
                val p = Path()
                for (i in 0 until 10) {
                    val angle = (-90.0 + i * 36.0) * PI / 180.0
                    val rad = if (i % 2 == 0) r else r * 0.46f
                    val px = cx + rad * cos(angle).toFloat()
                    val py = cy + rad * sin(angle).toFloat()
                    if (i == 0) p.moveTo(px, py) else p.lineTo(px, py)
                }
                p.close()
                drawPath(p, color = color)
            }
            ShapeKind.HEART -> {
                val p = Path().apply {
                    moveTo(cx, cy + r * 0.85f)
                    cubicTo(cx - r * 1.25f, cy + r * 0.1f, cx - r * 0.95f, cy - r * 0.95f, cx, cy - r * 0.28f)
                    cubicTo(cx + r * 0.95f, cy - r * 0.95f, cx + r * 1.25f, cy + r * 0.1f, cx, cy + r * 0.85f)
                    close()
                }
                drawPath(p, color = color)
            }
            ShapeKind.CRESCENT -> {
                val outer = Path().apply {
                    addOval(
                        androidx.compose.ui.geometry.Rect(
                            left = cx - r,
                            top = cy - r,
                            right = cx + r,
                            bottom = cy + r,
                        ),
                    )
                }
                val cutout = Path().apply {
                    addOval(
                        androidx.compose.ui.geometry.Rect(
                            left = cx - r * 0.48f,
                            top = cy - r * 1.05f,
                            right = cx + r * 1.25f,
                            bottom = cy + r * 0.82f,
                        ),
                    )
                }
                val moon = Path.combine(androidx.compose.ui.graphics.PathOperation.Difference, outer, cutout)
                drawPath(moon, color = color)
            }
        }
    }
}

fun countingKindIcon(kind: CountingObjectKind): ImageVector = when (kind) {
    CountingObjectKind.STAR -> Icons.Rounded.Star
    CountingObjectKind.HEART -> Icons.Rounded.Favorite
    CountingObjectKind.LEAF -> Icons.Rounded.Eco
    CountingObjectKind.FLOWER -> Icons.Rounded.LocalFlorist
    CountingObjectKind.DROP -> Icons.Rounded.WaterDrop
    CountingObjectKind.BOOK -> Icons.Rounded.MenuBook
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CountingObjectsGroup(
    kind: CountingObjectKind,
    count: Int,
    iconSize: Dp = 28.dp,
    modifier: Modifier = Modifier,
) {
    val icon = countingKindIcon(kind)
    val tint = Color(kind.accentHex)
    FlowRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(4.dp, Alignment.CenterHorizontally),
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        repeat(count.coerceIn(0, 12)) {
            Icon(
                imageVector = icon,
                contentDescription = kind.label,
                tint = tint,
                modifier = Modifier.size(iconSize),
            )
        }
    }
}

@Composable
fun MasteryChipButton(
    isMastered: Boolean,
    labelActive: String = "Sudah Bisa!",
    labelInactive: String = "Tandai Bisa",
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(50),
        color = if (isMastered) GoldContainer else SageContainer,
        border = BorderStroke(1.dp, if (isMastered) GoldAccent else SagePrimary.copy(alpha = 0.4f)),
        modifier = modifier.height(48.dp),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Icon(
                imageVector = if (isMastered) Icons.Rounded.CheckCircle else Icons.Rounded.Star,
                contentDescription = null,
                tint = if (isMastered) GoldAccent else SagePrimary,
                modifier = Modifier.size(18.dp),
            )
            Text(
                text = if (isMastered) labelActive else labelInactive,
                style = MaterialTheme.typography.labelLarge,
                color = if (isMastered) GoldOnContainer else SageDark,
            )
        }
    }
}

@Composable
fun ParentPinDialog(
    title: String = "Area Orang Tua",
    subtitle: String = "Masukkan 4 digit PIN (awal: 1234)",
    errorMessage: String? = null,
    onDismiss: () -> Unit,
    onPinComplete: (String) -> Unit,
) {
    var digits by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        icon = {
            Surface(shape = CircleShape, color = SageContainer, modifier = Modifier.size(48.dp)) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(Icons.Rounded.Lock, contentDescription = null, tint = SageDark)
                }
            }
        },
        title = { Text(text = title, textAlign = TextAlign.Center) },
        text = {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(
                    text = errorMessage ?: subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = if (errorMessage != null) Terracotta else MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                )

                Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                    repeat(4) { idx ->
                        val filled = idx < digits.length
                        Box(
                            modifier = Modifier
                                .size(18.dp)
                                .clip(CircleShape)
                                .background(if (filled) SagePrimary else Color.Transparent)
                                .border(2.dp, if (errorMessage != null) Terracotta else SagePrimary, CircleShape),
                        )
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                val keypad = listOf(
                    listOf("1", "2", "3"),
                    listOf("4", "5", "6"),
                    listOf("7", "8", "9"),
                    listOf("", "0", "DEL"),
                )
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    keypad.forEach { row ->
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            row.forEach { key ->
                                when (key) {
                                    "" -> Spacer(modifier = Modifier.size(56.dp))
                                    "DEL" -> Surface(
                                        onClick = { if (digits.isNotEmpty()) digits = digits.dropLast(1) },
                                        shape = CircleShape,
                                        color = MaterialTheme.colorScheme.surfaceVariant,
                                        modifier = Modifier
                                            .size(56.dp)
                                            .testTag("pin_backspace"),
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Icon(
                                                imageVector = Icons.AutoMirrored.Rounded.Backspace,
                                                contentDescription = "Hapus angka",
                                                tint = SageDark,
                                                modifier = Modifier.size(22.dp),
                                            )
                                        }
                                    }
                                    else -> Surface(
                                        onClick = {
                                            if (digits.length < 4) {
                                                val next = digits + key
                                                digits = next
                                                if (next.length == 4) {
                                                    onPinComplete(next)
                                                    digits = ""
                                                }
                                            }
                                        },
                                        shape = CircleShape,
                                        color = SageContainer.copy(alpha = 0.65f),
                                        modifier = Modifier
                                            .size(56.dp)
                                            .testTag("pin_key_$key"),
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text(
                                                text = key,
                                                style = MaterialTheme.typography.titleLarge,
                                                fontWeight = FontWeight.Bold,
                                                color = SageDark,
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {},
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Batal")
            }
        },
    )
}
