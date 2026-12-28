package com.example.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.GoldOnContainer
import com.example.ui.theme.SagePrimary
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Draws a subtle decorative 8-point Islamic geometric star pattern behind header areas.
 */
fun Modifier.islamicPatternBackground(
    patternColor: Color,
    stepDp: Dp = 64.dp,
): Modifier = this.drawBehind {
    val step = stepDp.toPx()
    val radius = step * 0.24f
    var y = step * 0.4f
    var rowIndex = 0
    while (y < size.height + step) {
        var x = if (rowIndex % 2 == 0) step * 0.4f else step * 0.9f
        while (x < size.width + step) {
            val path = Path()
            for (i in 0 until 8) {
                val outerAngle = (i * 45.0) * PI / 180.0
                val innerAngle = (i * 45.0 + 22.5) * PI / 180.0
                val ox = x + radius * cos(outerAngle).toFloat()
                val oy = y + radius * sin(outerAngle).toFloat()
                val ix = x + (radius * 0.48f) * cos(innerAngle).toFloat()
                val iy = y + (radius * 0.48f) * sin(innerAngle).toFloat()
                if (i == 0) path.moveTo(ox, oy) else path.lineTo(ox, oy)
                path.lineTo(ix, iy)
            }
            path.close()
            drawPath(
                path = path,
                color = patternColor,
                style = Stroke(width = 1.2.dp.toPx()),
            )
            x += step
        }
        y += step * 0.85f
        rowIndex++
    }
}

@Composable
fun LocalArtworkImage(
    @DrawableRes resId: Int,
    contentDescription: String,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop,
) {
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(resId)
    } else {
        null
    }
    AsyncImage(
        model = resId,
        contentDescription = contentDescription,
        placeholder = previewPainter,
        error = previewPainter,
        contentScale = contentScale,
        modifier = modifier,
    )
}

@Composable
fun BuddyAvatarChip(
    @DrawableRes imageRes: Int,
    name: String,
    contentDescription: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    avatarSize: Dp = 44.dp,
) {
    val borderColor = if (isSelected) GoldAccent else MaterialTheme.colorScheme.outlineVariant
    val bgColor = if (isSelected) GoldContainer.copy(alpha = 0.7f) else MaterialTheme.colorScheme.surface
    val borderWidth = if (isSelected) 2.5.dp else 1.dp

    Row(
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(bgColor)
            .border(BorderStroke(borderWidth, borderColor), RoundedCornerShape(50))
            .clickable(role = Role.Button, onClick = onClick)
            .padding(start = 4.dp, end = 12.dp, top = 4.dp, bottom = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        LocalArtworkImage(
            resId = imageRes,
            contentDescription = contentDescription,
            modifier = Modifier
                .size(avatarSize)
                .clip(CircleShape)
                .border(1.5.dp, Color.White, CircleShape),
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = name,
            style = MaterialTheme.typography.labelLarge,
            color = if (isSelected) GoldOnContainer else MaterialTheme.colorScheme.onSurfaceVariant,
            fontWeight = FontWeight.Bold,
        )
    }
}

@Composable
fun StarCounterPill(
    stars: Int,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(50),
        color = GoldContainer,
        border = BorderStroke(1.dp, GoldAccent.copy(alpha = 0.5f)),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Icon(
                imageVector = Icons.Rounded.Star,
                contentDescription = "Bintang terkumpul",
                tint = GoldAccent,
                modifier = Modifier.size(18.dp),
            )
            Text(
                text = stars.toString(),
                style = MaterialTheme.typography.labelLarge,
                color = GoldOnContainer,
            )
        }
    }
}

@Composable
fun PulsingSpeakerRing(
    isSpeaking: Boolean,
    size: Dp = 56.dp,
    tint: Color = SagePrimary,
    content: @Composable () -> Unit,
) {
    val transition = rememberInfiniteTransition(label = "speaker_pulse")
    val pulseScale by transition.animateFloat(
        initialValue = 1f,
        targetValue = if (isSpeaking) 1.18f else 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 550, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "pulse_scale",
    )

    Box(
        modifier = Modifier.size(size),
        contentAlignment = Alignment.Center,
    ) {
        if (isSpeaking) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .scale(pulseScale)
                    .clip(CircleShape)
                    .background(tint.copy(alpha = 0.22f)),
            )
        }
        content()
    }
}

@Composable
fun CircularMasteryRing(
    progress: Float,
    modifier: Modifier = Modifier,
    trackColor: Color = MaterialTheme.colorScheme.primaryContainer,
    activeColor: Color = SagePrimary,
    highlightColor: Color = GoldAccent,
    strokeWidth: Dp = 12.dp,
    centerContent: @Composable () -> Unit,
) {
    val clamped = progress.coerceIn(0f, 1f)
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val stroke = strokeWidth.toPx()
            val inset = stroke / 2f
            val arcSize = size.copy(
                width = size.width - stroke,
                height = size.height - stroke,
            )
            drawArc(
                color = trackColor,
                startAngle = 0f,
                sweepAngle = 360f,
                useCenter = false,
                topLeft = Offset(inset, inset),
                size = arcSize,
                style = Stroke(width = stroke, cap = StrokeCap.Round),
            )
            if (clamped > 0f) {
                drawArc(
                    color = if (clamped >= 1f) highlightColor else activeColor,
                    startAngle = -90f,
                    sweepAngle = clamped * 360f,
                    useCenter = false,
                    topLeft = Offset(inset, inset),
                    size = arcSize,
                    style = Stroke(width = stroke, cap = StrokeCap.Round),
                )
            }
        }
        centerContent()
    }
}
