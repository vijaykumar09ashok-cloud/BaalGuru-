package com.example.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.model.ArtType
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Rich, multi-layered custom vector illustration component for every flashcard, rhyme, GK card,
 * and sticker — with live bounce, wiggle, spin, and floating animations when active/tapped!
 */
@Composable
fun VectorArtIllustration(
    art: ArtType,
    size: Dp = 72.dp,
    isActive: Boolean = false,
    modifier: Modifier = Modifier
) {
    val infinite = rememberInfiniteTransition(label = "art_anim")
    val floatPhase by infinite.animateFloat(
        initialValue = 0f,
        targetValue = (2f * PI).toFloat(),
        animationSpec = infiniteRepeatable(tween(2400, easing = LinearEasing)),
        label = "float"
    )
    val spinDeg by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(tween(4200, easing = LinearEasing)),
        label = "spin"
    )
    val wiggle by infinite.animateFloat(
        initialValue = -7f,
        targetValue = 7f,
        animationSpec = infiniteRepeatable(tween(340), RepeatMode.Reverse),
        label = "wiggle"
    )
    val activeScale by animateFloatAsState(
        targetValue = if (isActive) 1.13f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "activeScale"
    )

    Canvas(modifier = modifier.size(size)) {
        val bobY = sin(floatPhase) * (this.size.height * if (isActive) 0.06f else 0.025f)
        val rot = if (isActive) wiggle else 0f

        translate(top = bobY) {
            rotate(degrees = rot) {
                scale(activeScale) {
                    drawArtContent(art = art, spinDeg = spinDeg, floatPhase = floatPhase)
                }
            }
        }
    }
}

private fun DrawScope.drawArtContent(art: ArtType, spinDeg: Float, floatPhase: Float) {
    val w = size.width
    val h = size.height
    val cx = w * 0.5f
    val cy = h * 0.5f

    when (art) {
        ArtType.APPLE -> {
            // Stem & Leaf
            drawLine(Color(0xFF6D4C41), Offset(cx, h * 0.24f), Offset(cx + w * 0.05f, h * 0.11f), strokeWidth = w * 0.06f, cap = StrokeCap.Round)
            drawOval(Color(0xFF43A047), topLeft = Offset(cx + w * 0.02f, h * 0.10f), size = Size(w * 0.24f, h * 0.14f))
            // Two plump lobes of shiny red apple
            drawCircle(
                Brush.radialGradient(listOf(Color(0xFFFF5252), Color(0xFFD50000))),
                radius = w * 0.29f,
                center = Offset(cx - w * 0.11f, cy + h * 0.08f)
            )
            drawCircle(
                Brush.radialGradient(listOf(Color(0xFFFF5252), Color(0xFFC62828))),
                radius = w * 0.29f,
                center = Offset(cx + w * 0.11f, cy + h * 0.08f)
            )
            // Glossy highlight
            drawOval(Color.White.copy(alpha = 0.45f), topLeft = Offset(cx - w * 0.26f, cy - h * 0.10f), size = Size(w * 0.13f, h * 0.22f))
        }

        ArtType.LION -> {
            // Fluffy scalloped mane
            val maneR = w * 0.38f
            for (i in 0 until 12) {
                val a = (i * 30.0) * PI / 180.0
                drawCircle(
                    color = Color(0xFFE65100),
                    radius = w * 0.13f,
                    center = Offset(cx + cos(a).toFloat() * maneR * 0.72f, cy + sin(a).toFloat() * maneR * 0.72f)
                )
            }
            // Ears
            drawCircle(Color(0xFFFFB300), radius = w * 0.10f, center = Offset(cx - w * 0.22f, cy - h * 0.22f))
            drawCircle(Color(0xFFFFB300), radius = w * 0.10f, center = Offset(cx + w * 0.22f, cy - h * 0.22f))
            // Golden face
            drawCircle(Color(0xFFFFCA28), radius = w * 0.27f, center = Offset(cx, cy + h * 0.02f))
            // Eyes
            drawCircle(Color(0xFF212121), radius = w * 0.045f, center = Offset(cx - w * 0.10f, cy - h * 0.03f))
            drawCircle(Color(0xFF212121), radius = w * 0.045f, center = Offset(cx + w * 0.10f, cy - h * 0.03f))
            // Snout & nose
            drawOval(Color(0xFFFFF8E1), topLeft = Offset(cx - w * 0.13f, cy + h * 0.05f), size = Size(w * 0.26f, h * 0.16f))
            drawCircle(Color(0xFF5D4037), radius = w * 0.055f, center = Offset(cx, cy + h * 0.08f))
            // Cute roar mouth
            drawArc(Color(0xFF4E342E), 15f, 150f, false, Offset(cx - w * 0.08f, cy + h * 0.10f), Size(w * 0.16f, h * 0.10f), style = Stroke(3.5f, cap = StrokeCap.Round))
        }

        ArtType.SCHOOL_BUS -> {
            // Bus body (vibrant red-orange or yellow school bus)
            drawRoundRect(
                Brush.verticalGradient(listOf(Color(0xFFFF5252), Color(0xFFD32F2F))),
                topLeft = Offset(w * 0.08f, h * 0.25f),
                size = Size(w * 0.84f, h * 0.46f),
                cornerRadius = CornerRadius(w * 0.12f, w * 0.12f)
            )
            // Roof stripe
            drawRoundRect(Color(0xFFFFCA28), Offset(w * 0.10f, h * 0.51f), Size(w * 0.80f, h * 0.07f), CornerRadius(6f, 6f))
            // Windows
            for (i in 0..2) {
                drawRoundRect(
                    Color(0xFFB3E5FC),
                    topLeft = Offset(w * (0.14f + i * 0.24f), h * 0.31f),
                    size = Size(w * 0.19f, h * 0.16f),
                    cornerRadius = CornerRadius(6f, 6f)
                )
            }
            // Spinning Wheels
            listOf(w * 0.27f, w * 0.73f).forEach { wx ->
                val wheelCenter = Offset(wx, h * 0.72f)
                drawCircle(Color(0xFF263238), radius = w * 0.12f, center = wheelCenter)
                rotate(spinDeg, pivot = wheelCenter) {
                    drawCircle(Color(0xFFCFD8DC), radius = w * 0.06f, center = wheelCenter)
                    drawLine(Color(0xFF455A64), wheelCenter - Offset(w * 0.05f, 0f), wheelCenter + Offset(w * 0.05f, 0f), strokeWidth = 3f)
                    drawLine(Color(0xFF455A64), wheelCenter - Offset(0f, w * 0.05f), wheelCenter + Offset(0f, w * 0.05f), strokeWidth = 3f)
                }
            }
        }

        ArtType.LOTUS -> {
            // Green lily pad
            drawOval(Color(0xFF43A047), Offset(w * 0.10f, h * 0.64f), Size(w * 0.80f, h * 0.22f))
            // Outer petals
            for (angle in listOf(-48f, -24f, 0f, 24f, 48f)) {
                rotate(angle, pivot = Offset(cx, h * 0.68f)) {
                    drawOval(
                        Brush.verticalGradient(listOf(Color(0xFFFF80AB), Color(0xFFE91E63))),
                        topLeft = Offset(cx - w * 0.12f, h * 0.20f),
                        size = Size(w * 0.24f, h * 0.48f)
                    )
                }
            }
            drawCircle(Color(0xFFFFD54F), radius = w * 0.09f, center = Offset(cx, h * 0.56f))
        }

        ArtType.ROCKET -> {
            // Flickering flame
            val flameH = h * (0.16f + 0.05f * sin(floatPhase * 3f))
            val flamePath = Path().apply {
                moveTo(cx - w * 0.11f, h * 0.72f)
                lineTo(cx, h * 0.72f + flameH)
                lineTo(cx + w * 0.11f, h * 0.72f)
                close()
            }
            drawPath(flamePath, Color(0xFFFF9100))
            // Side fins
            val leftFin = Path().apply {
                moveTo(cx - w * 0.16f, h * 0.55f)
                lineTo(cx - w * 0.34f, h * 0.74f)
                lineTo(cx - w * 0.14f, h * 0.72f)
                close()
            }
            val rightFin = Path().apply {
                moveTo(cx + w * 0.16f, h * 0.55f)
                lineTo(cx + w * 0.34f, h * 0.74f)
                lineTo(cx + w * 0.14f, h * 0.72f)
                close()
            }
            drawPath(leftFin, Color(0xFFFF1744))
            drawPath(rightFin, Color(0xFFFF1744))
            // Rocket body
            drawOval(Brush.verticalGradient(listOf(Color.White, Color(0xFFE3F2FD))), Offset(cx - w * 0.19f, h * 0.12f), Size(w * 0.38f, h * 0.62f))
            // Nose cone
            val nose = Path().apply {
                moveTo(cx, h * 0.08f)
                lineTo(cx + w * 0.15f, h * 0.28f)
                lineTo(cx - w * 0.15f, h * 0.28f)
                close()
            }
            drawPath(nose, Color(0xFFFF1744))
            // Porthole window
            drawCircle(Color(0xFF0288D1), radius = w * 0.11f, center = Offset(cx, h * 0.42f))
            drawCircle(Color(0xFF81D4FA), radius = w * 0.075f, center = Offset(cx, h * 0.42f))
        }

        ArtType.RAINBOW -> {
            val colors = listOf(Color(0xFFFF5252), Color(0xFFFF9800), Color(0xFFFFEB3B), Color(0xFF4CAF50), Color(0xFF2196F3), Color(0xFF7C4DFF))
            colors.forEachIndexed { idx, col ->
                val inset = idx * (w * 0.055f)
                drawArc(
                    color = col,
                    startAngle = 180f,
                    sweepAngle = 180f,
                    useCenter = false,
                    topLeft = Offset(w * 0.08f + inset, h * 0.22f + inset),
                    size = Size(w * 0.84f - inset * 2f, h * 0.84f - inset * 2f),
                    style = Stroke(width = w * 0.06f, cap = StrokeCap.Round)
                )
            }
            // Fluffy base clouds
            drawCircle(Color.White, radius = w * 0.14f, center = Offset(w * 0.20f, h * 0.72f))
            drawCircle(Color.White, radius = w * 0.11f, center = Offset(w * 0.32f, h * 0.74f))
            drawCircle(Color.White, radius = w * 0.14f, center = Offset(w * 0.80f, h * 0.72f))
            drawCircle(Color.White, radius = w * 0.11f, center = Offset(w * 0.68f, h * 0.74f))
        }

        ArtType.FISH -> {
            // Tail fin
            val tail = Path().apply {
                moveTo(w * 0.28f, cy)
                lineTo(w * 0.08f, cy - h * 0.22f)
                lineTo(w * 0.08f, cy + h * 0.22f)
                close()
            }
            drawPath(tail, Color(0xFFFF7043))
            // Body
            drawOval(Brush.horizontalGradient(listOf(Color(0xFFFFAB40), Color(0xFFFF5252))), Offset(w * 0.22f, cy - h * 0.24f), Size(w * 0.64f, h * 0.48f))
            // Stripes
            drawArc(Color(0xFFFFE082), 110f, 140f, false, Offset(w * 0.40f, cy - h * 0.20f), Size(w * 0.20f, h * 0.40f), style = Stroke(5f))
            // Cute eye
            drawCircle(Color.White, radius = w * 0.08f, center = Offset(w * 0.70f, cy - h * 0.05f))
            drawCircle(Color(0xFF1A237E), radius = w * 0.045f, center = Offset(w * 0.72f, cy - h * 0.05f))
            // Water bubbles
            drawCircle(Color(0xFF81D4FA), radius = w * 0.045f, center = Offset(w * 0.90f, cy - h * 0.22f))
            drawCircle(Color(0xFFB3E5FC), radius = w * 0.03f, center = Offset(w * 0.85f, cy - h * 0.34f))
        }

        ArtType.SUN -> {
            rotate(spinDeg) {
                for (i in 0 until 10) {
                    val a = (i * 36.0) * PI / 180.0
                    drawLine(
                        Color(0xFFFFB300),
                        Offset(cx + cos(a).toFloat() * w * 0.30f, cy + sin(a).toFloat() * h * 0.30f),
                        Offset(cx + cos(a).toFloat() * w * 0.45f, cy + sin(a).toFloat() * h * 0.45f),
                        strokeWidth = w * 0.06f,
                        cap = StrokeCap.Round
                    )
                }
            }
            drawCircle(Brush.radialGradient(listOf(Color(0xFFFFF176), Color(0xFFFFA000))), radius = w * 0.28f, center = Offset(cx, cy))
            drawCircle(Color(0xFF4E342E), radius = w * 0.035f, center = Offset(cx - w * 0.09f, cy - h * 0.04f))
            drawCircle(Color(0xFF4E342E), radius = w * 0.035f, center = Offset(cx + w * 0.09f, cy - h * 0.04f))
            drawArc(Color(0xFF4E342E), 15f, 150f, false, Offset(cx - w * 0.09f, cy), Size(w * 0.18f, h * 0.12f), style = Stroke(3.5f, cap = StrokeCap.Round))
        }

        ArtType.MOON -> {
            drawCircle(Color(0xFFFFF176), radius = w * 0.34f, center = Offset(cx, cy))
            drawCircle(Color(0xFF1A237E), radius = w * 0.28f, center = Offset(cx + w * 0.15f, cy - h * 0.08f))
            drawStarPolygon(Offset(w * 0.78f, h * 0.26f), w * 0.10f, Color(0xFFFFD54F))
        }

        ArtType.STAR -> {
            drawStarPolygon(Offset(cx, cy), w * 0.42f, Color(0xFFFFCA28))
            drawStarPolygon(Offset(cx, cy), w * 0.28f, Color(0xFFFFF176))
            drawCircle(Color(0xFF4E342E), radius = w * 0.035f, center = Offset(cx - w * 0.09f, cy - h * 0.03f))
            drawCircle(Color(0xFF4E342E), radius = w * 0.035f, center = Offset(cx + w * 0.09f, cy - h * 0.03f))
        }

        ArtType.BALL -> {
            drawCircle(Brush.radialGradient(listOf(Color(0xFFFF5252), Color(0xFFC62828))), radius = w * 0.38f, center = Offset(cx, cy))
            drawArc(Color(0xFFFFEB3B), -30f, 120f, false, Offset(w * 0.18f, h * 0.18f), Size(w * 0.64f, h * 0.64f), style = Stroke(w * 0.09f))
            drawCircle(Color.White.copy(alpha = 0.45f), radius = w * 0.10f, center = Offset(cx - w * 0.14f, cy - h * 0.14f))
        }

        ArtType.CAT -> {
            // Pointy ears
            val leftEar = Path().apply { moveTo(cx - w * 0.28f, cy - h * 0.08f); lineTo(cx - w * 0.30f, cy - h * 0.38f); lineTo(cx - w * 0.05f, cy - h * 0.24f); close() }
            val rightEar = Path().apply { moveTo(cx + w * 0.28f, cy - h * 0.08f); lineTo(cx + w * 0.30f, cy - h * 0.38f); lineTo(cx + w * 0.05f, cy - h * 0.24f); close() }
            drawPath(leftEar, Color(0xFFFF9800))
            drawPath(rightEar, Color(0xFFFF9800))
            drawCircle(Color(0xFFFFB74D), radius = w * 0.30f, center = Offset(cx, cy + h * 0.04f))
            drawCircle(Color(0xFF212121), radius = w * 0.045f, center = Offset(cx - w * 0.11f, cy))
            drawCircle(Color(0xFF212121), radius = w * 0.045f, center = Offset(cx + w * 0.11f, cy))
            drawCircle(Color(0xFFFF80AB), radius = w * 0.045f, center = Offset(cx, cy + h * 0.09f))
            // Whiskers
            drawLine(Color(0xFF5D4037), Offset(cx - w * 0.16f, cy + h * 0.10f), Offset(cx - w * 0.38f, cy + h * 0.06f), 3f)
            drawLine(Color(0xFF5D4037), Offset(cx - w * 0.16f, cy + h * 0.15f), Offset(cx - w * 0.38f, cy + h * 0.18f), 3f)
            drawLine(Color(0xFF5D4037), Offset(cx + w * 0.16f, cy + h * 0.10f), Offset(cx + w * 0.38f, cy + h * 0.06f), 3f)
            drawLine(Color(0xFF5D4037), Offset(cx + w * 0.16f, cy + h * 0.15f), Offset(cx + w * 0.38f, cy + h * 0.18f), 3f)
        }

        ArtType.DOG -> {
            // Floppy ears
            drawOval(Color(0xFF6D4C41), Offset(cx - w * 0.42f, cy - h * 0.15f), Size(w * 0.22f, h * 0.42f))
            drawOval(Color(0xFF6D4C41), Offset(cx + w * 0.20f, cy - h * 0.15f), Size(w * 0.22f, h * 0.42f))
            // Head
            drawCircle(Color(0xFFD7A86E), radius = w * 0.28f, center = Offset(cx, cy))
            drawOval(Color(0xFFFFF3E0), Offset(cx - w * 0.15f, cy + h * 0.04f), Size(w * 0.30f, h * 0.22f))
            drawCircle(Color(0xFF212121), radius = w * 0.045f, center = Offset(cx - w * 0.10f, cy - h * 0.05f))
            drawCircle(Color(0xFF212121), radius = w * 0.045f, center = Offset(cx + w * 0.10f, cy - h * 0.05f))
            drawCircle(Color(0xFF3E2723), radius = w * 0.06f, center = Offset(cx, cy + h * 0.09f))
            drawOval(Color(0xFFFF5252), Offset(cx - w * 0.05f, cy + h * 0.17f), Size(w * 0.10f, h * 0.12f))
        }

        ArtType.ELEPHANT -> {
            // Big ears
            drawCircle(Color(0xFF90A4AE), radius = w * 0.22f, center = Offset(cx - w * 0.28f, cy))
            drawCircle(Color(0xFF90A4AE), radius = w * 0.22f, center = Offset(cx + w * 0.28f, cy))
            drawCircle(Color(0xFFF8BBD0), radius = w * 0.13f, center = Offset(cx - w * 0.28f, cy + h * 0.02f))
            drawCircle(Color(0xFFF8BBD0), radius = w * 0.13f, center = Offset(cx + w * 0.28f, cy + h * 0.02f))
            // Head
            drawCircle(Color(0xFFB0BEC5), radius = w * 0.26f, center = Offset(cx, cy - h * 0.02f))
            // Trunk
            drawRoundRect(Color(0xFF90A4AE), Offset(cx - w * 0.07f, cy + h * 0.08f), Size(w * 0.14f, h * 0.34f), CornerRadius(14f, 14f))
            drawCircle(Color(0xFF212121), radius = w * 0.04f, center = Offset(cx - w * 0.10f, cy - h * 0.06f))
            drawCircle(Color(0xFF212121), radius = w * 0.04f, center = Offset(cx + w * 0.10f, cy - h * 0.06f))
        }

        ArtType.GRAPES -> {
            drawLine(Color(0xFF43A047), Offset(cx, h * 0.12f), Offset(cx, h * 0.26f), strokeWidth = 5f, cap = StrokeCap.Round)
            drawOval(Color(0xFF66BB6A), Offset(cx, h * 0.10f), Size(w * 0.20f, h * 0.12f))
            val coords = listOf(
                0.35f to 0.34f, 0.50f to 0.34f, 0.65f to 0.34f,
                0.42f to 0.50f, 0.58f to 0.50f,
                0.50f to 0.66f, 0.50f to 0.80f
            )
            coords.forEach { (gx, gy) ->
                drawCircle(Color(0xFF7B1FA2), radius = w * 0.11f, center = Offset(w * gx, h * gy))
                drawCircle(Color(0xFFCE93D8).copy(alpha = 0.6f), radius = w * 0.035f, center = Offset(w * gx - 3f, h * gy - 3f))
            }
        }

        ArtType.HOUSE -> {
            val roof = Path().apply {
                moveTo(cx, h * 0.12f)
                lineTo(w * 0.88f, h * 0.45f)
                lineTo(w * 0.12f, h * 0.45f)
                close()
            }
            drawPath(roof, Color(0xFFFF5252))
            drawRoundRect(Color(0xFFFFF59D), Offset(w * 0.20f, h * 0.44f), Size(w * 0.60f, h * 0.42f), CornerRadius(8f, 8f))
            drawRoundRect(Color(0xFF8D6E63), Offset(cx - w * 0.10f, h * 0.60f), Size(w * 0.20f, h * 0.26f), CornerRadius(6f, 6f))
            drawRoundRect(Color(0xFF4FC3F7), Offset(w * 0.26f, h * 0.52f), Size(w * 0.12f, h * 0.12f), CornerRadius(4f, 4f))
            drawRoundRect(Color(0xFF4FC3F7), Offset(w * 0.62f, h * 0.52f), Size(w * 0.12f, h * 0.12f), CornerRadius(4f, 4f))
        }

        ArtType.ICECREAM -> {
            val cone = Path().apply {
                moveTo(cx - w * 0.20f, h * 0.46f)
                lineTo(cx, h * 0.90f)
                lineTo(cx + w * 0.20f, h * 0.46f)
                close()
            }
            drawPath(cone, Color(0xFFFFB74D))
            drawCircle(Color(0xFFFF80AB), radius = w * 0.18f, center = Offset(cx - w * 0.10f, h * 0.38f))
            drawCircle(Color(0xFF80DEEA), radius = w * 0.18f, center = Offset(cx + w * 0.10f, h * 0.38f))
            drawCircle(Color(0xFFFFF59D), radius = w * 0.18f, center = Offset(cx, h * 0.25f))
            drawCircle(Color(0xFFD50000), radius = w * 0.06f, center = Offset(cx, h * 0.12f))
        }

        ArtType.KITE -> {
            val kite = Path().apply {
                moveTo(cx, h * 0.08f)
                lineTo(w * 0.80f, h * 0.42f)
                lineTo(cx, h * 0.76f)
                lineTo(w * 0.20f, h * 0.42f)
                close()
            }
            drawPath(kite, Brush.linearGradient(listOf(Color(0xFFFF4081), Color(0xFFFFCA28))))
            drawLine(Color.White, Offset(cx, h * 0.08f), Offset(cx, h * 0.76f), strokeWidth = 3f)
            drawLine(Color.White, Offset(w * 0.20f, h * 0.42f), Offset(w * 0.80f, h * 0.42f), strokeWidth = 3f)
            drawLine(Color(0xFF7C4DFF), Offset(cx, h * 0.76f), Offset(cx + w * 0.12f, h * 0.94f), strokeWidth = 4f, cap = StrokeCap.Round)
        }

        ArtType.MANGO -> {
            drawLine(Color(0xFF5D4037), Offset(cx, h * 0.14f), Offset(cx + w * 0.06f, h * 0.22f), strokeWidth = 5f, cap = StrokeCap.Round)
            drawOval(Color(0xFF43A047), Offset(cx + w * 0.04f, h * 0.12f), Size(w * 0.24f, h * 0.12f))
            rotate(-18f, pivot = Offset(cx, cy + h * 0.05f)) {
                drawOval(
                    Brush.verticalGradient(listOf(Color(0xFFFFEB3B), Color(0xFFFF9800))),
                    topLeft = Offset(cx - w * 0.26f, h * 0.22f),
                    size = Size(w * 0.52f, h * 0.64f)
                )
            }
            drawOval(Color.White.copy(alpha = 0.4f), Offset(cx - w * 0.16f, h * 0.34f), Size(w * 0.10f, h * 0.20f))
        }

        ArtType.ORANGE -> {
            drawOval(Color(0xFF43A047), Offset(cx, h * 0.10f), Size(w * 0.22f, h * 0.12f))
            drawCircle(Brush.radialGradient(listOf(Color(0xFFFFB74D), Color(0xFFEF6C00))), radius = w * 0.34f, center = Offset(cx, cy + h * 0.06f))
            drawCircle(Color.White.copy(alpha = 0.38f), radius = w * 0.08f, center = Offset(cx - w * 0.12f, cy - h * 0.06f))
        }

        ArtType.PEACOCK -> {
            // Tail feathers fan
            val fanColors = listOf(Color(0xFF00BFA5), Color(0xFF0091EA), Color(0xFF00C853))
            for (i in -3..3) {
                rotate(i * 22f, pivot = Offset(cx, h * 0.62f)) {
                    drawOval(fanColors[(i + 3) % fanColors.size], Offset(cx - w * 0.07f, h * 0.14f), Size(w * 0.14f, h * 0.48f))
                    drawCircle(Color(0xFFFFD600), radius = w * 0.045f, center = Offset(cx, h * 0.24f))
                    drawCircle(Color(0xFF1A237E), radius = w * 0.025f, center = Offset(cx, h * 0.24f))
                }
            }
            drawOval(Color(0xFF1565C0), Offset(cx - w * 0.14f, h * 0.44f), Size(w * 0.28f, h * 0.38f))
            drawCircle(Color(0xFF1976D2), radius = w * 0.11f, center = Offset(cx, h * 0.42f))
            drawCircle(Color.White, radius = w * 0.028f, center = Offset(cx + w * 0.03f, h * 0.40f))
            val beak = Path().apply { moveTo(cx + w * 0.09f, h * 0.42f); lineTo(cx + w * 0.19f, h * 0.45f); lineTo(cx + w * 0.09f, h * 0.48f); close() }
            drawPath(beak, Color(0xFFFFC107))
        }

        ArtType.SHEEP -> {
            // Fluffy black wool puffs
            val wool = Color(0xFF37474F)
            drawCircle(wool, w * 0.18f, Offset(cx - w * 0.18f, cy))
            drawCircle(wool, w * 0.18f, Offset(cx + w * 0.18f, cy))
            drawCircle(wool, w * 0.20f, Offset(cx, cy - h * 0.12f))
            drawCircle(wool, w * 0.20f, Offset(cx, cy + h * 0.08f))
            // Cute face
            drawOval(Color(0xFFFFCCBC), Offset(cx - w * 0.14f, cy - h * 0.08f), Size(w * 0.28f, h * 0.26f))
            drawCircle(Color(0xFF212121), w * 0.035f, Offset(cx - w * 0.06f, cy + h * 0.02f))
            drawCircle(Color(0xFF212121), w * 0.035f, Offset(cx + w * 0.06f, cy + h * 0.02f))
            // Legs
            drawLine(Color(0xFF263238), Offset(cx - w * 0.14f, cy + h * 0.24f), Offset(cx - w * 0.14f, h * 0.86f), 7f, cap = StrokeCap.Round)
            drawLine(Color(0xFF263238), Offset(cx + w * 0.14f, cy + h * 0.24f), Offset(cx + w * 0.14f, h * 0.86f), 7f, cap = StrokeCap.Round)
        }

        ArtType.HUMPTY -> {
            // Brick wall
            drawRect(Color(0xFFD84315), Offset(w * 0.12f, h * 0.68f), Size(w * 0.76f, h * 0.22f))
            drawLine(Color(0xFFFFCCBC), Offset(w * 0.12f, h * 0.79f), Offset(w * 0.88f, h * 0.79f), 3f)
            // Egg body
            drawOval(Color(0xFFFFF8E1), Offset(cx - w * 0.22f, h * 0.18f), Size(w * 0.44f, h * 0.54f))
            // Trousers & bowtie
            drawArc(Color(0xFF29B6F6), 0f, 180f, true, Offset(cx - w * 0.22f, h * 0.44f), Size(w * 0.44f, h * 0.28f))
            drawCircle(Color(0xFF212121), w * 0.035f, Offset(cx - w * 0.08f, h * 0.36f))
            drawCircle(Color(0xFF212121), w * 0.035f, Offset(cx + w * 0.08f, h * 0.36f))
            drawArc(Color(0xFFD50000), 15f, 150f, false, Offset(cx - w * 0.08f, h * 0.40f), Size(w * 0.16f, h * 0.10f), style = Stroke(3.5f, cap = StrokeCap.Round))
        }

        ArtType.UMBRELLA -> {
            drawArc(Color(0xFFFF4081), 180f, 180f, true, Offset(w * 0.10f, h * 0.16f), Size(w * 0.80f, h * 0.58f))
            drawArc(Color(0xFFFFCA28), 220f, 100f, true, Offset(w * 0.10f, h * 0.16f), Size(w * 0.80f, h * 0.58f))
            drawLine(Color(0xFF5D4037), Offset(cx, h * 0.45f), Offset(cx, h * 0.82f), 6f, cap = StrokeCap.Round)
            drawArc(Color(0xFF5D4037), 0f, 180f, false, Offset(cx, h * 0.74f), Size(w * 0.16f, h * 0.14f), style = Stroke(6f, cap = StrokeCap.Round))
        }

        ArtType.WATERMELON -> {
            drawArc(Color(0xFF2E7D32), 0f, 180f, true, Offset(w * 0.10f, h * 0.22f), Size(w * 0.80f, h * 0.62f))
            drawArc(Color(0xFFFF5252), 0f, 180f, true, Offset(w * 0.17f, h * 0.26f), Size(w * 0.66f, h * 0.50f))
            listOf(0.36f to 0.56f, 0.50f to 0.62f, 0.64f to 0.56f).forEach { (sx, sy) ->
                drawCircle(Color(0xFF212121), w * 0.03f, Offset(w * sx, h * sy))
            }
        }

        ArtType.CARROT -> {
            val body = Path().apply {
                moveTo(w * 0.30f, h * 0.26f)
                lineTo(w * 0.70f, h * 0.26f)
                lineTo(cx, h * 0.88f)
                close()
            }
            drawPath(body, Color(0xFFFF6D00))
            drawOval(Color(0xFF43A047), Offset(cx - w * 0.14f, h * 0.08f), Size(w * 0.14f, h * 0.20f))
            drawOval(Color(0xFF66BB6A), Offset(cx, h * 0.08f), Size(w * 0.14f, h * 0.20f))
        }

        ArtType.BANANA -> {
            drawArc(
                color = Color(0xFFFFEB3B),
                startAngle = 20f,
                sweepAngle = 145f,
                useCenter = false,
                topLeft = Offset(w * 0.12f, h * 0.12f),
                size = Size(w * 0.76f, h * 0.66f),
                style = Stroke(width = w * 0.16f, cap = StrokeCap.Round)
            )
            drawCircle(Color(0xFF6D4C41), w * 0.045f, Offset(w * 0.16f, h * 0.50f))
        }

        ArtType.TOMATO -> {
            drawCircle(Brush.radialGradient(listOf(Color(0xFFFF5252), Color(0xFFD50000))), w * 0.34f, Offset(cx, cy + h * 0.06f))
            drawStarPolygon(Offset(cx, h * 0.22f), w * 0.16f, Color(0xFF43A047))
            drawCircle(Color.White.copy(alpha = 0.42f), w * 0.08f, Offset(cx - w * 0.13f, cy - h * 0.04f))
        }

        ArtType.PANDA -> {
            drawCircle(Color(0xFF212121), w * 0.12f, Offset(cx - w * 0.24f, cy - h * 0.24f))
            drawCircle(Color(0xFF212121), w * 0.12f, Offset(cx + w * 0.24f, cy - h * 0.24f))
            drawCircle(Color.White, w * 0.32f, Offset(cx, cy + h * 0.04f))
            drawCircle(Color(0xFF212121), w * 0.10f, Offset(cx - w * 0.13f, cy))
            drawCircle(Color(0xFF212121), w * 0.10f, Offset(cx + w * 0.13f, cy))
            drawCircle(Color.White, w * 0.035f, Offset(cx - w * 0.12f, cy - h * 0.02f))
            drawCircle(Color.White, w * 0.035f, Offset(cx + w * 0.12f, cy - h * 0.02f))
            drawCircle(Color(0xFF212121), w * 0.05f, Offset(cx, cy + h * 0.12f))
        }

        ArtType.PENGUIN -> {
            drawOval(Color(0xFF263238), Offset(cx - w * 0.28f, h * 0.14f), Size(w * 0.56f, h * 0.72f))
            drawOval(Color.White, Offset(cx - w * 0.19f, h * 0.28f), Size(w * 0.38f, h * 0.52f))
            drawCircle(Color(0xFF212121), w * 0.04f, Offset(cx - w * 0.08f, h * 0.34f))
            drawCircle(Color(0xFF212121), w * 0.04f, Offset(cx + w * 0.08f, h * 0.34f))
            val beak = Path().apply { moveTo(cx - w * 0.07f, h * 0.40f); lineTo(cx + w * 0.07f, h * 0.40f); lineTo(cx, h * 0.49f); close() }
            drawPath(beak, Color(0xFFFF9800))
            drawOval(Color(0xFFFF9800), Offset(cx - w * 0.20f, h * 0.80f), Size(w * 0.16f, h * 0.09f))
            drawOval(Color(0xFFFF9800), Offset(cx + w * 0.04f, h * 0.80f), Size(w * 0.16f, h * 0.09f))
        }

        ArtType.ASTRONAUT -> {
            drawRoundRect(Color.White, Offset(cx - w * 0.20f, h * 0.54f), Size(w * 0.40f, h * 0.34f), CornerRadius(14f, 14f))
            drawCircle(Color.White, w * 0.27f, Offset(cx, h * 0.36f))
            drawOval(Brush.linearGradient(listOf(Color(0xFF29B6F6), Color(0xFF1A237E))), Offset(cx - w * 0.18f, h * 0.24f), Size(w * 0.36f, h * 0.24f))
            drawOval(Color.White.copy(alpha = 0.5f), Offset(cx - w * 0.12f, h * 0.27f), Size(w * 0.10f, h * 0.07f))
            drawCircle(Color(0xFFFF5252), w * 0.055f, Offset(cx, h * 0.68f))
        }

        ArtType.PLANET -> {
            drawCircle(Brush.radialGradient(listOf(Color(0xFFBA68C8), Color(0xFF4A148C))), w * 0.28f, Offset(cx, cy))
            rotate(-22f, pivot = Offset(cx, cy)) {
                drawOval(Color(0xFFFFD54F), Offset(w * 0.06f, cy - h * 0.09f), Size(w * 0.88f, h * 0.18f), style = Stroke(w * 0.065f))
            }
        }

        ArtType.UFO -> {
            drawArc(Color(0xFF80DEEA), 180f, 180f, true, Offset(cx - w * 0.22f, h * 0.20f), Size(w * 0.44f, h * 0.38f))
            drawOval(Brush.horizontalGradient(listOf(Color(0xFF7C4DFF), Color(0xFF00E5FF))), Offset(w * 0.08f, h * 0.40f), Size(w * 0.84f, h * 0.26f))
            listOf(0.28f, 0.50f, 0.72f).forEach { lx ->
                drawCircle(Color(0xFFFFEB3B), w * 0.045f, Offset(w * lx, h * 0.53f))
            }
        }

        ArtType.BUTTERFLY -> {
            drawCircle(Color(0xFFFF4081), w * 0.20f, Offset(cx - w * 0.22f, cy - h * 0.12f))
            drawCircle(Color(0xFFFF4081), w * 0.20f, Offset(cx + w * 0.22f, cy - h * 0.12f))
            drawCircle(Color(0xFFFFCA28), w * 0.15f, Offset(cx - w * 0.18f, cy + h * 0.14f))
            drawCircle(Color(0xFFFFCA28), w * 0.15f, Offset(cx + w * 0.18f, cy + h * 0.14f))
            drawRoundRect(Color(0xFF3E2723), Offset(cx - w * 0.05f, cy - h * 0.24f), Size(w * 0.10f, h * 0.52f), CornerRadius(8f, 8f))
        }

        ArtType.BOOK -> {
            drawRoundRect(Color(0xFF29B6F6), Offset(w * 0.12f, h * 0.22f), Size(w * 0.37f, h * 0.56f), CornerRadius(8f, 8f))
            drawRoundRect(Color(0xFFFF7043), Offset(w * 0.51f, h * 0.22f), Size(w * 0.37f, h * 0.56f), CornerRadius(8f, 8f))
            drawRoundRect(Color.White, Offset(w * 0.17f, h * 0.27f), Size(w * 0.28f, h * 0.46f), CornerRadius(4f, 4f))
            drawRoundRect(Color.White, Offset(w * 0.55f, h * 0.27f), Size(w * 0.28f, h * 0.46f), CornerRadius(4f, 4f))
            drawLine(Color(0xFF90A4AE), Offset(w * 0.22f, h * 0.40f), Offset(w * 0.40f, h * 0.40f), 4f)
            drawLine(Color(0xFF90A4AE), Offset(w * 0.60f, h * 0.40f), Offset(w * 0.78f, h * 0.40f), 4f)
        }

        ArtType.HORSE -> {
            drawRoundRect(Color(0xFF8D6E63), Offset(w * 0.22f, h * 0.42f), Size(w * 0.52f, h * 0.26f), CornerRadius(14f, 14f))
            drawRoundRect(Color(0xFFA1887F), Offset(w * 0.58f, h * 0.18f), Size(w * 0.22f, h * 0.32f), CornerRadius(12f, 12f))
            drawCircle(Color(0xFF212121), w * 0.035f, Offset(w * 0.72f, h * 0.28f))
            drawLine(Color(0xFF5D4037), Offset(w * 0.28f, h * 0.66f), Offset(w * 0.28f, h * 0.88f), 7f, cap = StrokeCap.Round)
            drawLine(Color(0xFF5D4037), Offset(w * 0.66f, h * 0.66f), Offset(w * 0.66f, h * 0.88f), 7f, cap = StrokeCap.Round)
        }

        ArtType.POTATO -> {
            drawOval(Brush.radialGradient(listOf(Color(0xFFD7A86E), Color(0xFF8D6E63))), Offset(w * 0.16f, h * 0.22f), Size(w * 0.68f, h * 0.56f))
            drawCircle(Color(0xFF212121), w * 0.038f, Offset(cx - w * 0.11f, cy - h * 0.02f))
            drawCircle(Color(0xFF212121), w * 0.038f, Offset(cx + w * 0.11f, cy - h * 0.02f))
            drawArc(Color(0xFF4E342E), 15f, 150f, false, Offset(cx - w * 0.10f, cy + h * 0.04f), Size(w * 0.20f, h * 0.12f), style = Stroke(3.5f, cap = StrokeCap.Round))
        }

        ArtType.XYLOPHONE -> {
            val barColors = listOf(Color(0xFFFF5252), Color(0xFFFF9800), Color(0xFFFFEB3B), Color(0xFF4CAF50), Color(0xFF29B6F6))
            barColors.forEachIndexed { idx, c ->
                val bx = w * (0.14f + idx * 0.15f)
                val barH = h * (0.64f - idx * 0.06f)
                drawRoundRect(c, Offset(bx, cy - barH / 2f), Size(w * 0.12f, barH), CornerRadius(6f, 6f))
            }
        }

        ArtType.CLOUD_RAIN -> {
            drawCircle(Color(0xFF90CAF9), w * 0.16f, Offset(cx - w * 0.18f, h * 0.36f))
            drawCircle(Color(0xFF64B5F6), w * 0.22f, Offset(cx, h * 0.32f))
            drawCircle(Color(0xFF90CAF9), w * 0.16f, Offset(cx + w * 0.18f, h * 0.36f))
            listOf(0.32f, 0.50f, 0.68f).forEach { rx ->
                drawLine(Color(0xFF29B6F6), Offset(w * rx, h * 0.58f), Offset(w * rx - 5f, h * 0.78f), 5f, cap = StrokeCap.Round)
            }
        }

        ArtType.FLOWER -> {
            for (i in 0 until 6) {
                val a = (i * 60.0) * PI / 180.0
                drawCircle(Color(0xFFFF80AB), w * 0.16f, Offset(cx + cos(a).toFloat() * w * 0.22f, cy + sin(a).toFloat() * h * 0.22f))
            }
            drawCircle(Color(0xFFFFD54F), w * 0.16f, Offset(cx, cy))
        }

        ArtType.HEART -> {
            drawCircle(Color(0xFFFF4081), w * 0.22f, Offset(cx - w * 0.16f, cy - h * 0.08f))
            drawCircle(Color(0xFFFF4081), w * 0.22f, Offset(cx + w * 0.16f, cy - h * 0.08f))
            val tri = Path().apply {
                moveTo(cx - w * 0.36f, cy)
                lineTo(cx, h * 0.84f)
                lineTo(cx + w * 0.36f, cy)
                close()
            }
            drawPath(tri, Color(0xFFFF4081))
        }

        ArtType.EYE -> {
            drawOval(Color.White, Offset(w * 0.10f, cy - h * 0.20f), Size(w * 0.80f, h * 0.40f))
            drawCircle(Color(0xFF29B6F6), w * 0.15f, Offset(cx, cy))
            drawCircle(Color(0xFF212121), w * 0.08f, Offset(cx, cy))
            drawCircle(Color.White, w * 0.035f, Offset(cx + 4f, cy - 4f))
        }

        ArtType.HAND, ArtType.HANDWASH -> {
            drawRoundRect(Color(0xFFFFCC80), Offset(cx - w * 0.20f, cy), Size(w * 0.40f, h * 0.34f), CornerRadius(14f, 14f))
            for (i in 0..3) {
                drawRoundRect(Color(0xFFFFCC80), Offset(cx - w * 0.20f + i * w * 0.11f, h * 0.20f), Size(w * 0.085f, h * 0.34f), CornerRadius(8f, 8f))
            }
            if (art == ArtType.HANDWASH) {
                drawCircle(Color(0xFF81D4FA).copy(alpha = 0.85f), w * 0.09f, Offset(cx - w * 0.24f, h * 0.28f))
                drawCircle(Color(0xFFB3E5FC).copy(alpha = 0.85f), w * 0.07f, Offset(cx + w * 0.26f, h * 0.36f))
            }
        }

        ArtType.TOOTHBRUSH -> {
            rotate(-35f, pivot = Offset(cx, cy)) {
                drawRoundRect(Color(0xFF29B6F6), Offset(w * 0.10f, cy - h * 0.06f), Size(w * 0.78f, h * 0.12f), CornerRadius(8f, 8f))
                drawRoundRect(Color.White, Offset(w * 0.64f, cy - h * 0.20f), Size(w * 0.22f, h * 0.15f), CornerRadius(4f, 4f))
                drawOval(Color(0xFF80DEEA), Offset(w * 0.62f, cy - h * 0.26f), Size(w * 0.24f, h * 0.10f))
            }
        }

        else -> {
            // Colorful fallback vector badge for remaining letters (JUG, NEST, QUEEN, VAN, WATCH, YACHT, ZEBRA, EAR, NOSE)
            val badgeColor = when (art) {
                ArtType.JUG -> Color(0xFF29B6F6)
                ArtType.NEST -> Color(0xFF8D6E63)
                ArtType.QUEEN -> Color(0xFFFFCA28)
                ArtType.VAN -> Color(0xFF26A69A)
                ArtType.WATCH -> Color(0xFF7C4DFF)
                ArtType.YACHT -> Color(0xFF039BE5)
                ArtType.ZEBRA -> Color(0xFF455A64)
                ArtType.EAR, ArtType.NOSE -> Color(0xFFFFAB91)
                else -> Color(0xFFFF7043)
            }
            drawCircle(
                Brush.radialGradient(listOf(badgeColor.copy(alpha = 0.9f), badgeColor)),
                radius = w * 0.38f,
                center = Offset(cx, cy)
            )
            when (art) {
                ArtType.QUEEN -> {
                    val crown = Path().apply {
                        moveTo(w * 0.22f, h * 0.64f)
                        lineTo(w * 0.26f, h * 0.30f)
                        lineTo(w * 0.42f, h * 0.48f)
                        lineTo(cx, h * 0.24f)
                        lineTo(w * 0.58f, h * 0.48f)
                        lineTo(w * 0.74f, h * 0.30f)
                        lineTo(w * 0.78f, h * 0.64f)
                        close()
                    }
                    drawPath(crown, Color(0xFFFFF59D))
                }
                ArtType.YACHT -> {
                    val sail = Path().apply {
                        moveTo(cx, h * 0.18f)
                        lineTo(w * 0.76f, h * 0.58f)
                        lineTo(cx, h * 0.58f)
                        close()
                    }
                    drawPath(sail, Color.White)
                    drawArc(Color(0xFFFF5252), 0f, 180f, true, Offset(w * 0.20f, h * 0.52f), Size(w * 0.60f, h * 0.26f))
                }
                ArtType.WATCH -> {
                    drawCircle(Color.White, w * 0.24f, Offset(cx, cy))
                    drawLine(Color(0xFF212121), Offset(cx, cy), Offset(cx, cy - h * 0.15f), 4f, cap = StrokeCap.Round)
                    drawLine(Color(0xFFFF5252), Offset(cx, cy), Offset(cx + w * 0.13f, cy), 4f, cap = StrokeCap.Round)
                }
                ArtType.ZEBRA -> {
                    for (i in -2..2) {
                        drawLine(Color.White, Offset(cx + i * w * 0.11f, h * 0.24f), Offset(cx + i * w * 0.11f, h * 0.76f), 6f)
                    }
                }
                else -> {
                    drawStarPolygon(Offset(cx, cy), w * 0.22f, Color.White.copy(alpha = 0.85f))
                }
            }
        }
    }
}

private fun DrawScope.drawStarPolygon(center: Offset, radius: Float, color: Color) {
    val path = Path()
    val innerRadius = radius * 0.45f
    for (i in 0 until 10) {
        val r = if (i % 2 == 0) radius else innerRadius
        val angle = (-90.0 + i * 36.0) * PI / 180.0
        val x = center.x + (r * cos(angle)).toFloat()
        val y = center.y + (r * sin(angle)).toFloat()
        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
    }
    path.close()
    drawPath(path, color = color)
}
