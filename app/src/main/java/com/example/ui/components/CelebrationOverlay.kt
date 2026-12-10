package com.example.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.rotate
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

private data class ParticleSpec(
    val xFrac: Float,
    val vx: Float,
    val startYFrac: Float,
    val speed: Float,
    val size: Float,
    val color: Color,
    val kind: Int // 0 = confetti, 1 = star, 2 = balloon
)

/**
 * Full-screen particle celebration burst (stars, balloons, and confetti) triggered on wins/completions.
 */
@Composable
fun CelebrationOverlay(
    triggerId: Int,
    onFinished: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (triggerId <= 0) return

    val progress = remember(triggerId) { Animatable(0f) }
    val particles = remember(triggerId) {
        val rand = Random(triggerId * 997)
        val palette = listOf(
            Color(0xFFFF5252),
            Color(0xFFFFCA28),
            Color(0xFF29B6F6),
            Color(0xFF34C759),
            Color(0xFFFF4D8D),
            Color(0xFF7C4DFF),
            Color(0xFF00E5FF)
        )
        List(44) { idx ->
            val kind = when {
                idx < 8 -> 2 // Rising balloons
                idx < 22 -> 1 // Stars
                else -> 0 // Confetti
            }
            ParticleSpec(
                xFrac = rand.nextFloat().coerceIn(0.06f, 0.94f),
                vx = (rand.nextFloat() - 0.5f) * 220f,
                startYFrac = if (kind == 2) 1.05f + rand.nextFloat() * 0.25f else 0.15f + rand.nextFloat() * 0.35f,
                speed = 0.7f + rand.nextFloat() * 0.9f,
                size = if (kind == 2) 26f + rand.nextFloat() * 14f else 10f + rand.nextFloat() * 10f,
                color = palette[idx % palette.size],
                kind = kind
            )
        }
    }

    LaunchedEffect(triggerId) {
        progress.snapTo(0f)
        progress.animateTo(1f, animationSpec = tween(1900, easing = LinearEasing))
        onFinished()
    }

    val p = progress.value
    val fade = if (p > 0.75f) ((1f - p) / 0.25f).coerceIn(0f, 1f) else 1f

    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        particles.forEachIndexed { idx, spec ->
            val alpha = fade
            when (spec.kind) {
                2 -> {
                    // Rising glossy balloon
                    val bx = w * spec.xFrac + sin(p * 8f + idx) * 24f
                    val by = h * spec.startYFrac - p * h * 1.35f * spec.speed
                    drawLine(
                        color = Color.White.copy(alpha = 0.75f * alpha),
                        start = Offset(bx, by + spec.size),
                        end = Offset(bx + sin(p * 10f + idx) * 10f, by + spec.size + 42f),
                        strokeWidth = 2.5f
                    )
                    drawOval(
                        color = spec.color.copy(alpha = alpha),
                        topLeft = Offset(bx - spec.size * 0.8f, by - spec.size),
                        size = Size(spec.size * 1.6f, spec.size * 2.0f)
                    )
                    drawCircle(
                        color = Color.White.copy(alpha = 0.45f * alpha),
                        radius = spec.size * 0.24f,
                        center = Offset(bx - spec.size * 0.28f, by - spec.size * 0.35f)
                    )
                }
                1 -> {
                    // Spinning bursting star
                    val sx = w * 0.5f + spec.vx * p * 2.4f + (spec.xFrac - 0.5f) * w * 0.6f
                    val sy = h * spec.startYFrac - sin(p * PI).toFloat() * 210f + p * p * 340f
                    rotate(p * 360f * spec.speed, pivot = Offset(sx, sy)) {
                        val path = Path()
                        for (i in 0 until 10) {
                            val r = if (i % 2 == 0) spec.size else spec.size * 0.45f
                            val angle = (-90.0 + i * 36.0) * PI / 180.0
                            val x = sx + (r * cos(angle)).toFloat()
                            val y = sy + (r * sin(angle)).toFloat()
                            if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
                        }
                        path.close()
                        drawPath(path, color = spec.color.copy(alpha = alpha))
                    }
                }
                else -> {
                    // Tumbling confetti ribbon
                    val cx = w * spec.xFrac + spec.vx * p * 0.8f
                    val cy = h * 0.05f + p * h * 1.1f * spec.speed
                    rotate(p * 540f + idx * 35f, pivot = Offset(cx, cy)) {
                        drawRect(
                            color = spec.color.copy(alpha = alpha),
                            topLeft = Offset(cx - spec.size * 0.5f, cy - spec.size * 0.3f),
                            size = Size(spec.size, spec.size * 0.55f)
                        )
                    }
                }
            }
        }
    }
}
