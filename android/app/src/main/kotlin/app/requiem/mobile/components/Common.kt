package app.requiem.mobile.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.requiem.mobile.model.PresenceStatus
import app.requiem.mobile.theme.RequiemTheme

enum class RequiemIconKind {
    Hash, Home, Compass, Search, Bell, Help, Back, Plus, Gift, Gif,
    Sticker, Emoji, Send, Mic, Headphones, Settings, Voice, Members, Threads, More
}

@Composable
fun RequiemIcon(
    kind: RequiemIconKind,
    tint: Color,
    modifier: Modifier = Modifier
) {
    if (kind == RequiemIconKind.Gif) {
        Box(modifier, contentAlignment = Alignment.Center) {
            BasicText(
                text = "GIF",
                style = TextStyle(
                    color = tint,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold
                )
            )
        }
        return
    }

    Canvas(modifier) {
        val s = size.minDimension
        val stroke = 2.dp.toPx()
        val left = (size.width - s) / 2f
        val top = (size.height - s) / 2f
        val tl = Offset(left, top)

        fun line(x1: Float, y1: Float, x2: Float, y2: Float) {
            drawLine(
                color = tint,
                start = Offset(left + s * x1, top + s * y1),
                end = Offset(left + s * x2, top + s * y2),
                strokeWidth = stroke,
                cap = StrokeCap.Round
            )
        }

        when (kind) {
            RequiemIconKind.Hash -> {
                line(0.38f, 0.18f, 0.30f, 0.82f)
                line(0.70f, 0.18f, 0.62f, 0.82f)
                line(0.20f, 0.38f, 0.80f, 0.38f)
                line(0.17f, 0.66f, 0.77f, 0.66f)
            }

            RequiemIconKind.Home -> {
                val path = Path().apply {
                    moveTo(left + s * 0.15f, top + s * 0.48f)
                    lineTo(left + s * 0.50f, top + s * 0.18f)
                    lineTo(left + s * 0.85f, top + s * 0.48f)
                    lineTo(left + s * 0.85f, top + s * 0.84f)
                    lineTo(left + s * 0.15f, top + s * 0.84f)
                    close()
                }
                drawPath(path, tint, style = Stroke(stroke))
            }

            RequiemIconKind.Compass -> {
                drawCircle(tint, radius = s * 0.36f, center = tl + Offset(s / 2f, s / 2f), style = Stroke(stroke))
                val path = Path().apply {
                    moveTo(left + s * 0.62f, top + s * 0.38f)
                    lineTo(left + s * 0.58f, top + s * 0.58f)
                    lineTo(left + s * 0.38f, top + s * 0.62f)
                    lineTo(left + s * 0.42f, top + s * 0.42f)
                    close()
                }
                drawPath(path, tint)
            }

            RequiemIconKind.Search -> {
                drawCircle(tint, radius = s * 0.28f, center = tl + Offset(s * 0.44f, s * 0.44f), style = Stroke(stroke))
                line(0.64f, 0.64f, 0.86f, 0.86f)
            }

            RequiemIconKind.Bell -> {
                drawArc(
                    color = tint,
                    startAngle = 180f,
                    sweepAngle = 180f,
                    useCenter = false,
                    topLeft = tl + Offset(s * 0.24f, s * 0.18f),
                    size = Size(s * 0.52f, s * 0.52f),
                    style = Stroke(stroke)
                )
                line(0.24f, 0.44f, 0.24f, 0.68f)
                line(0.76f, 0.44f, 0.76f, 0.68f)
                line(0.18f, 0.68f, 0.82f, 0.68f)
                drawCircle(tint, radius = 2.dp.toPx(), center = tl + Offset(s * 0.5f, s * 0.80f))
            }

            RequiemIconKind.Help -> {
                drawCircle(tint, radius = s * 0.36f, center = tl + Offset(s / 2f, s / 2f), style = Stroke(stroke))
                drawArc(
                    color = tint,
                    startAngle = 200f,
                    sweepAngle = 140f,
                    useCenter = false,
                    topLeft = tl + Offset(s * 0.36f, s * 0.30f),
                    size = Size(s * 0.28f, s * 0.28f),
                    style = Stroke(stroke)
                )
                drawCircle(tint, radius = 1.6.dp.toPx(), center = tl + Offset(s * 0.5f, s * 0.70f))
            }

            RequiemIconKind.Back -> {
                line(0.62f, 0.18f, 0.34f, 0.5f)
                line(0.34f, 0.5f, 0.62f, 0.82f)
            }

            RequiemIconKind.Plus -> {
                line(0.5f, 0.22f, 0.5f, 0.78f)
                line(0.22f, 0.5f, 0.78f, 0.5f)
            }

            RequiemIconKind.Gift -> {
                drawRoundRect(
                    color = tint,
                    topLeft = tl + Offset(s * 0.18f, s * 0.38f),
                    size = Size(s * 0.64f, s * 0.44f),
                    cornerRadius = CornerRadius(2.dp.toPx()),
                    style = Stroke(stroke)
                )
                line(0.5f, 0.38f, 0.5f, 0.82f)
                line(0.18f, 0.54f, 0.82f, 0.54f)
                drawCircle(tint, radius = s * 0.10f, center = tl + Offset(s * 0.40f, s * 0.30f), style = Stroke(stroke))
                drawCircle(tint, radius = s * 0.10f, center = tl + Offset(s * 0.60f, s * 0.30f), style = Stroke(stroke))
            }

            RequiemIconKind.Sticker -> {
                drawRoundRect(
                    color = tint,
                    topLeft = tl + Offset(s * 0.18f, s * 0.18f),
                    size = Size(s * 0.64f, s * 0.64f),
                    cornerRadius = CornerRadius(3.dp.toPx()),
                    style = Stroke(stroke)
                )
                line(0.56f, 0.82f, 0.56f, 0.62f)
                line(0.56f, 0.62f, 0.82f, 0.62f)
            }

            RequiemIconKind.Emoji -> {
                drawCircle(tint, radius = s * 0.34f, center = tl + Offset(s / 2f, s / 2f), style = Stroke(stroke))
                drawCircle(tint, radius = 1.8.dp.toPx(), center = tl + Offset(s * 0.40f, s * 0.44f))
                drawCircle(tint, radius = 1.8.dp.toPx(), center = tl + Offset(s * 0.60f, s * 0.44f))
                drawArc(
                    color = tint,
                    startAngle = 20f,
                    sweepAngle = 140f,
                    useCenter = false,
                    topLeft = tl + Offset(s * 0.34f, s * 0.48f),
                    size = Size(s * 0.32f, s * 0.32f),
                    style = Stroke(stroke)
                )
            }

            RequiemIconKind.Send -> {
                val path = Path().apply {
                    moveTo(left + s * 0.16f, top + s * 0.50f)
                    lineTo(left + s * 0.84f, top + s * 0.20f)
                    lineTo(left + s * 0.66f, top + s * 0.80f)
                    lineTo(left + s * 0.48f, top + s * 0.60f)
                    close()
                }
                drawPath(path, tint)
            }

            RequiemIconKind.Mic -> {
                drawRoundRect(
                    color = tint,
                    topLeft = tl + Offset(s * 0.38f, s * 0.16f),
                    size = Size(s * 0.24f, s * 0.44f),
                    cornerRadius = CornerRadius(s * 0.12f),
                    style = Stroke(stroke)
                )
                drawArc(
                    color = tint,
                    startAngle = 0f,
                    sweepAngle = 180f,
                    useCenter = false,
                    topLeft = tl + Offset(s * 0.28f, s * 0.36f),
                    size = Size(s * 0.44f, s * 0.44f),
                    style = Stroke(stroke)
                )
                line(0.5f, 0.80f, 0.5f, 0.90f)
                line(0.34f, 0.90f, 0.66f, 0.90f)
            }

            RequiemIconKind.Headphones -> {
                drawArc(
                    color = tint,
                    startAngle = 180f,
                    sweepAngle = 180f,
                    useCenter = false,
                    topLeft = tl + Offset(s * 0.16f, s * 0.22f),
                    size = Size(s * 0.68f, s * 0.68f),
                    style = Stroke(stroke)
                )
                drawRoundRect(
                    color = tint,
                    topLeft = tl + Offset(s * 0.12f, s * 0.52f),
                    size = Size(s * 0.18f, s * 0.32f),
                    cornerRadius = CornerRadius(s * 0.06f)
                )
                drawRoundRect(
                    color = tint,
                    topLeft = tl + Offset(s * 0.70f, s * 0.52f),
                    size = Size(s * 0.18f, s * 0.32f),
                    cornerRadius = CornerRadius(s * 0.06f)
                )
            }

            RequiemIconKind.Settings -> {
                drawCircle(tint, radius = s * 0.16f, center = tl + Offset(s / 2f, s / 2f), style = Stroke(stroke))
                for (i in 0..7) {
                    val angle = i * Math.PI / 4
                    val dx = kotlin.math.cos(angle).toFloat()
                    val dy = kotlin.math.sin(angle).toFloat()
                    line(
                        0.5f + dx * 0.24f, 0.5f + dy * 0.24f,
                        0.5f + dx * 0.40f, 0.5f + dy * 0.40f
                    )
                }
            }

            RequiemIconKind.Voice -> {
                drawRoundRect(
                    color = tint,
                    topLeft = tl + Offset(s * 0.14f, s * 0.30f),
                    size = Size(s * 0.46f, s * 0.40f),
                    cornerRadius = CornerRadius(3.dp.toPx()),
                    style = Stroke(stroke)
                )
                val path = Path().apply {
                    moveTo(left + s * 0.64f, top + s * 0.44f)
                    lineTo(left + s * 0.86f, top + s * 0.26f)
                    lineTo(left + s * 0.86f, top + s * 0.74f)
                    close()
                }
                drawPath(path, tint)
            }

            RequiemIconKind.Members -> {
                drawCircle(tint, radius = s * 0.17f, center = tl + Offset(s * 0.38f, s * 0.40f), style = Stroke(stroke))
                drawCircle(tint, radius = s * 0.13f, center = tl + Offset(s * 0.68f, s * 0.42f), style = Stroke(stroke))
                drawArc(
                    color = tint,
                    startAngle = 180f,
                    sweepAngle = 180f,
                    useCenter = false,
                    topLeft = tl + Offset(s * 0.14f, s * 0.54f),
                    size = Size(s * 0.48f, s * 0.48f),
                    style = Stroke(stroke)
                )
            }

            RequiemIconKind.Threads -> {
                drawRoundRect(
                    color = tint,
                    topLeft = tl + Offset(s * 0.16f, s * 0.18f),
                    size = Size(s * 0.68f, s * 0.54f),
                    cornerRadius = CornerRadius(3.dp.toPx()),
                    style = Stroke(stroke)
                )
                line(0.30f, 0.42f, 0.70f, 0.42f)
                line(0.30f, 0.56f, 0.58f, 0.56f)
                line(0.30f, 0.82f, 0.24f, 0.92f)
            }

            RequiemIconKind.More -> {
                repeat(3) { index ->
                    drawCircle(
                        tint,
                        radius = 2.dp.toPx(),
                        center = tl + Offset(s * (0.28f + index * 0.22f), s * 0.5f)
                    )
                }
            }

            RequiemIconKind.Gif -> Unit
        }
    }
}

@Composable
fun StatusDot(
    status: PresenceStatus,
    modifier: Modifier = Modifier,
    size: Dp = 12.dp,
    borderColor: Color = RequiemTheme.Colors.ChatBackgroundDefault
) {
    val fill = when (status) {
        PresenceStatus.Online -> RequiemTheme.Colors.StatusDotOnline
        PresenceStatus.Idle -> RequiemTheme.Colors.StatusDotIdle
        PresenceStatus.Dnd -> RequiemTheme.Colors.StatusDotDnd
        PresenceStatus.Offline -> RequiemTheme.Colors.StatusDotOffline
    }
    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(borderColor)
            .padding(2.dp),
        contentAlignment = Alignment.Center
    ) {
        Box(Modifier.fillMaxSize().clip(CircleShape).background(fill))
    }
}

@Composable
fun Avatar(
    label: String,
    background: Color,
    modifier: Modifier = Modifier,
    size: Dp = RequiemTheme.AvatarSize,
    status: PresenceStatus? = null,
    borderColor: Color = RequiemTheme.Colors.BackgroundBaseLower
) {
    Box(modifier = modifier.size(size)) {
        Box(
            modifier = Modifier
                .size(size)
                .clip(RoundedCornerShape(size / 2))
                .background(background),
            contentAlignment = Alignment.Center
        ) {
            BasicText(
                text = label.take(1).uppercase(),
                style = TextStyle(
                    color = RequiemTheme.Colors.White,
                    fontSize = (size.value * 0.42f).sp,
                    fontWeight = FontWeight.Bold
                )
            )
        }
        if (status != null) {
            Box(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .offset(x = 2.dp, y = 2.dp)
            ) {
                StatusDot(status = status, size = 14.dp, borderColor = borderColor)
            }
        }
    }
}

@Composable
fun HorizontalRule(
    color: Color,
    modifier: Modifier = Modifier,
    thickness: Dp = 1.dp
) {
    Box(modifier = modifier.height(thickness).background(color))
}
