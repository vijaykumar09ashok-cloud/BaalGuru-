package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import com.example.ui.theme.DayHillBack
import com.example.ui.theme.DayHillFront
import com.example.ui.theme.DaySkyBottom
import com.example.ui.theme.DaySkyMid
import com.example.ui.theme.DaySkyTop
import com.example.ui.theme.NightHillBack
import com.example.ui.theme.NightHillFront
import com.example.ui.theme.NightSkyBottom
import com.example.ui.theme.NightSkyMid
import com.example.ui.theme.NightSkyTop
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Full-screen layered interactive animated vector world:
 * - Day: Smiling spinning sun, drifting fluffy clouds, flying flapping birds, swaying green hills.
 * - Night: Smooth transition into deep starry night sky, glowing crescent moon, twinkling stars.
 */
@Composable
fun AnimatedWorldBackground(
    isNightMode: Boolean,
    modifier: Modifier = Modifier
) {
    val skyTop by animateColorAsState(
        targetValue = if (isNightMode) NightSkyTop else DaySkyTop,
        animationSpec = tween(700),
        label = "skyTop"
    )
    val skyMid by animateColorAsState(
        targetValue = if (isNightMode) NightSkyMid else DaySkyMid,
        animationSpec = tween(700),
        label = "skyMid"
    )
    val skyBottom by animateColorAsState(
        targetValue = if (isNightMode) NightSkyBottom else DaySkyBottom,
        animationSpec = tween(700),
        label = "skyBottom"
    )
    val hillBack by animateColorAsState(
        targetValue = if (isNightMode) NightHillBack else DayHillBack,
        animationSpec = tween(700),
        label = "hillBack"
    )
    val hillFront by animateColorAsState(
        targetValue = if (isNightMode) NightHillFront else DayHillFront,
        animationSpec = tween(700),
        label = "hillFront"
    )
    val nightAlpha by animateFloatAsState(
        targetValue = if (isNightMode) 1f else 0f,
        animationSpec = tween(700),
        label = "nightAlpha"
    )

    val infinite = rememberInfiniteTransition(label = "world_anim")
    val sunSpin by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(tween(24000, easing = LinearEasing)),
        label = "sunSpin"
    )
    val cloudDrift1 by infinite.animateFloat(
        initialValue = -0.25f,
        targetValue = 1.25f,
        animationSpec = infiniteRepeatable(tween(34000, easing = LinearEasing)),
        label = "cloud1"
    )
    val cloudDrift2 by infinite.animateFloat(
        initialValue = 1.2f,
        targetValue = -0.3f,
        animationSpec = infiniteRepeatable(tween(42000, easing = LinearEasing)),
        label = "cloud2"
    )
    val birdFlight by infinite.animateFloat(
        initialValue = -0.15f,
        targetValue = 1.18f,
        animationSpec = infiniteRepeatable(tween(15000, easing = LinearEasing)),
        label = "birdFlight"
    )
    val wingPhase by infinite.animateFloat(
        initialValue = 0f,
        targetValue = (2f * PI).toFloat(),
        animationSpec = infiniteRepeatable(tween(520, easing = LinearEasing)),
        label = "wingPhase"
    )
    val hillSway by infinite.animateFloat(
        initialValue = -1f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            tween(4200, easing = LinearEasing),
            RepeatMode.Reverse
        ),
        label = "hillSway"
    )
    val twinkle by infinite.animateFloat(
        initialValue = 0f,
        targetValue = (2f * PI).toFloat(),
        animationSpec = infiniteRepeatable(tween(2600, easing = LinearEasing)),
        label = "twinkle"
    )

    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height

        // Sky gradient
        drawRect(
            brush = Brush.verticalGradient(
                colors = listOf(skyTop, skyMid, skyBottom)
            ),
            size = size
        )

        // Night twinkling stars
        if (nightAlpha > 0.02f) {
            val starCoords = listOf(
                0.10f to 0.09f, 0.24f to 0.14f, 0.38f to 0.07f,
                0.53f to 0.12f, 0.68f to 0.08f, 0.85f to 0.15f,
                0.16f to 0.25f, 0.45f to 0.22f, 0.75f to 0.24f,
                0.91f to 0.29f, 0.07f to 0.36f, 0.62f to 0.33f
            )
            starCoords.forEachIndexed { idx, (sx, sy) ->
                val pulse = 0.4f + 0.6f * ((sin(twinkle + idx * 0.9f) + 1f) / 2f)
                val starAlpha = (nightAlpha * pulse).coerceIn(0f, 1f)
                val center = Offset(w * sx, h * sy)
                val r = if (idx % 3 == 0) 6.5f else 4f
                drawCircle(
                    color = Color(0xFFFFF59D).copy(alpha = starAlpha * 0.45f),
                    radius = r * 2.2f,
                    center = center
                )
                drawFourPointStar(
                    center = center,
                    radius = r * 1.4f,
                    color = Color(0xFFFFFDE7).copy(alpha = starAlpha)
                )
            }
        }

        // Day Smiling Spinning Sun
        val dayAlpha = 1f - nightAlpha
        if (dayAlpha > 0.02f) {
            val sunCenter = Offset(w * 0.84f, h * 0.12f)
            val sunRadius = (w * 0.085f).coerceIn(28f, 52f)
            // Soft outer halo
            drawCircle(
                color = Color(0xFFFFEE58).copy(alpha = 0.28f * dayAlpha),
                radius = sunRadius * 1.65f,
                center = sunCenter
            )
            // Rotating sun rays
            rotate(degrees = sunSpin, pivot = sunCenter) {
                val rayCount = 12
                for (i in 0 until rayCount) {
                    val angle = (i * 360.0 / rayCount) * PI / 180.0
                    val inner = Offset(
                        sunCenter.x + cos(angle).toFloat() * (sunRadius * 1.12f),
                        sunCenter.y + sin(angle).toFloat() * (sunRadius * 1.12f)
                    )
                    val outer = Offset(
                        sunCenter.x + cos(angle).toFloat() * (sunRadius * 1.48f),
                        sunCenter.y + sin(angle).toFloat() * (sunRadius * 1.48f)
                    )
                    drawLine(
                        color = Color(0xFFFFCA28).copy(alpha = dayAlpha),
                        start = inner,
                        end = outer,
                        strokeWidth = sunRadius * 0.18f,
                        cap = StrokeCap.Round
                    )
                }
            }
            // Sun body
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        Color(0xFFFFF176).copy(alpha = dayAlpha),
                        Color(0xFFFFB300).copy(alpha = dayAlpha)
                    ),
                    center = sunCenter - Offset(sunRadius * 0.25f, sunRadius * 0.25f),
                    radius = sunRadius * 1.3f
                ),
                radius = sunRadius,
                center = sunCenter
            )
            // Cute smiling sun face
            val eyeY = sunCenter.y - sunRadius * 0.14f
            drawCircle(
                Color(0xFF4E342E).copy(alpha = dayAlpha),
                radius = sunRadius * 0.1f,
                center = Offset(sunCenter.x - sunRadius * 0.28f, eyeY)
            )
            drawCircle(
                Color(0xFF4E342E).copy(alpha = dayAlpha),
                radius = sunRadius * 0.1f,
                center = Offset(sunCenter.x + sunRadius * 0.28f, eyeY)
            )
            drawCircle(
                Color(0xFFFF7043).copy(alpha = 0.55f * dayAlpha),
                radius = sunRadius * 0.14f,
                center = Offset(sunCenter.x - sunRadius * 0.42f, sunCenter.y + sunRadius * 0.08f)
            )
            drawCircle(
                Color(0xFFFF7043).copy(alpha = 0.55f * dayAlpha),
                radius = sunRadius * 0.14f,
                center = Offset(sunCenter.x + sunRadius * 0.42f, sunCenter.y + sunRadius * 0.08f)
            )
            drawArc(
                color = Color(0xFF4E342E).copy(alpha = dayAlpha),
                startAngle = 15f,
                sweepAngle = 150f,
                useCenter = false,
                topLeft = Offset(sunCenter.x - sunRadius * 0.3f, sunCenter.y - sunRadius * 0.02f),
                size = Size(sunRadius * 0.6f, sunRadius * 0.4f),
                style = Stroke(width = sunRadius * 0.09f, cap = StrokeCap.Round)
            )
        }

        // Night Glowing Crescent Moon
        if (nightAlpha > 0.02f) {
            val moonCenter = Offset(w * 0.82f, h * 0.13f)
            val moonR = (w * 0.08f).coerceIn(26f, 48f)
            drawCircle(
                color = Color(0xFFFFF59D).copy(alpha = 0.22f * nightAlpha),
                radius = moonR * 1.9f,
                center = moonCenter
            )
            drawCircle(
                color = Color(0xFFFFF176).copy(alpha = nightAlpha),
                radius = moonR,
                center = moonCenter
            )
            drawCircle(
                color = skyTop.copy(alpha = nightAlpha),
                radius = moonR * 0.84f,
                center = moonCenter + Offset(moonR * 0.36f, -moonR * 0.18f)
            )
        }

        // Drifting fluffy clouds
        val cloudColor = if (isNightMode) {
            Color(0xFF3949AB).copy(alpha = 0.38f)
        } else {
            Color.White.copy(alpha = 0.88f)
        }
        drawFluffyCloud(Offset(w * cloudDrift1, h * 0.17f), w * 0.16f, cloudColor)
        drawFluffyCloud(Offset(w * cloudDrift2, h * 0.29f), w * 0.13f, cloudColor.copy(alpha = cloudColor.alpha * 0.82f))
        drawFluffyCloud(Offset(w * ((cloudDrift1 + 0.52f) % 1.35f - 0.15f), h * 0.11f), w * 0.11f, cloudColor.copy(alpha = cloudColor.alpha * 0.72f))

        // Flying animated birds in Day mode
        if (dayAlpha > 0.1f) {
            val flap = sin(wingPhase) * 10f
            val birdColor = Color(0xFF37474F).copy(alpha = 0.75f * dayAlpha)
            drawBird(Offset(w * birdFlight, h * 0.21f + sin(birdFlight * 10f) * 12f), 14f, flap, birdColor)
            drawBird(Offset(w * (birdFlight - 0.09f), h * 0.24f + cos(birdFlight * 9f) * 10f), 11f, -flap * 0.85f, birdColor)
        }

        // Swaying Back Hill
        val swayPx = hillSway * 16f
        val backHillPath = Path().apply {
            moveTo(0f, h * 0.83f)
            quadraticTo(
                w * 0.30f + swayPx,
                h * 0.73f,
                w * 0.62f,
                h * 0.82f
            )
            quadraticTo(
                w * 0.84f - swayPx,
                h * 0.87f,
                w,
                h * 0.78f
            )
            lineTo(w, h)
            lineTo(0f, h)
            close()
        }
        drawPath(backHillPath, color = hillBack)

        // Swaying Front Hill
        val frontHillPath = Path().apply {
            moveTo(0f, h * 0.88f)
            quadraticTo(
                w * 0.25f - swayPx,
                h * 0.84f,
                w * 0.55f,
                h * 0.89f
            )
            quadraticTo(
                w * 0.80f + swayPx,
                h * 0.93f,
                w,
                h * 0.85f
            )
            lineTo(w, h)
            lineTo(0f, h)
            close()
        }
        drawPath(frontHillPath, color = hillFront)

        // Cute little hill flowers (day) or glowing fireflies (night)
        val dotPositions = listOf(0.14f to 0.92f, 0.36f to 0.90f, 0.68f to 0.93f, 0.88f to 0.91f)
        dotPositions.forEachIndexed { i, (dx, dy) ->
            val pos = Offset(w * dx + swayPx * 0.35f, h * dy)
            if (isNightMode) {
                val glow = 0.4f + 0.6f * ((sin(twinkle + i * 1.4f) + 1f) / 2f)
                drawCircle(Color(0xFFC6FF00).copy(alpha = 0.55f * glow), radius = 8f, center = pos)
                drawCircle(Color(0xFFEEFF41).copy(alpha = glow), radius = 3.5f, center = pos)
            } else {
                val petalColor = when (i % 3) {
                    0 -> Color(0xFFFF80AB)
                    1 -> Color(0xFFFFF176)
                    else -> Color(0xFFFFFFFF)
                }
                drawCircle(petalColor, radius = 6f, center = pos)
                drawCircle(Color(0xFFFFB300), radius = 2.6f, center = pos)
            }
        }
    }
}

private fun DrawScope.drawFluffyCloud(center: Offset, width: Float, color: Color) {
    val r = width * 0.28f
    drawCircle(color, radius = r * 0.85f, center = center + Offset(-r * 1.15f, r * 0.22f))
    drawCircle(color, radius = r * 1.15f, center = center + Offset(-r * 0.25f, -r * 0.15f))
    drawCircle(color, radius = r * 1.0f, center = center + Offset(r * 0.72f, 0f))
    drawCircle(color, radius = r * 0.75f, center = center + Offset(r * 1.38f, r * 0.28f))
    drawOval(
        color = color,
        topLeft = Offset(center.x - r * 1.8f, center.y + r * 0.1f),
        size = Size(r * 3.7f, r * 0.95f)
    )
}

private fun DrawScope.drawBird(center: Offset, wingSpan: Float, flapY: Float, color: Color) {
    val path = Path().apply {
        moveTo(center.x - wingSpan, center.y + flapY)
        quadraticTo(center.x - wingSpan * 0.45f, center.y - wingSpan * 0.55f, center.x, center.y)
        quadraticTo(center.x + wingSpan * 0.45f, center.y - wingSpan * 0.55f, center.x + wingSpan, center.y + flapY)
    }
    drawPath(path, color = color, style = Stroke(width = 3.5f, cap = StrokeCap.Round))
}

private fun DrawScope.drawFourPointStar(center: Offset, radius: Float, color: Color) {
    val path = Path().apply {
        moveTo(center.x, center.y - radius)
        quadraticTo(center.x, center.y, center.x + radius, center.y)
        quadraticTo(center.x, center.y, center.x, center.y + radius)
        quadraticTo(center.x, center.y, center.x - radius, center.y)
        quadraticTo(center.x, center.y, center.x, center.y - radius)
        close()
    }
    drawPath(path, color = color)
}
