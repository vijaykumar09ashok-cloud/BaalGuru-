package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.ChintuMood
import com.example.ui.theme.BerryPink
import com.example.ui.theme.BerryPinkDark
import com.example.ui.theme.HindiFontFamily
import com.example.ui.theme.InkDark
import com.example.ui.theme.MangoYellow
import com.example.ui.theme.NightCardSurface
import com.example.ui.theme.NightInkLight
import com.example.ui.theme.RoyalPurple
import com.example.ui.theme.RoyalPurpleDark
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SkyBlueDark
import com.example.ui.theme.SoftWhite
import com.example.ui.theme.SunnyOrange
import kotlinx.coroutines.delay
import kotlin.math.PI
import kotlin.math.sin

/**
 * Expressive animated talking tuition teacher "Chintu Sir" with live bilingual speech bubble
 * and Normal Teacher vs Cute Cartoon voice switcher.
 */
@Composable
fun ChintuSirBanner(
    mood: ChintuMood,
    isSpeaking: Boolean,
    lipPulse: Float,
    hindiText: String,
    englishText: String,
    isCartoonVoice: Boolean,
    isNightMode: Boolean,
    onToggleVoice: () -> Unit,
    onReplayClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val bubbleBg = if (isNightMode) NightCardSurface.copy(alpha = 0.94f) else SoftWhite.copy(alpha = 0.96f)
    val bubbleBorder = if (isNightMode) SkyBlue else SunnyOrange
    val primaryTextColor = if (isNightMode) NightInkLight else InkDark

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Animated Chintu Sir Avatar
        Box(
            modifier = Modifier
                .size(104.dp)
                .clip(CircleShape)
                .background(
                    Brush.radialGradient(
                        listOf(
                            MangoYellow.copy(alpha = 0.45f),
                            SunnyOrange.copy(alpha = 0.22f)
                        )
                    )
                )
                .border(3.dp, Color.White.copy(alpha = 0.85f), CircleShape)
                .clickable(onClick = onReplayClick)
                .testTag("chintu_sir_avatar"),
            contentAlignment = Alignment.Center
        ) {
            ChintuSirCanvas(
                mood = if (isSpeaking && mood == ChintuMood.IDLE) ChintuMood.SPEAKING else mood,
                lipPulse = if (isSpeaking) lipPulse else 0f,
                avatarSize = 100.dp
            )
        }

        Spacer(modifier = Modifier.width(10.dp))

        // Live Bilingual Speech Bubble + Voice Switcher
        Column(
            modifier = Modifier
                .weight(1f)
                .clip(RoundedCornerShape(topStart = 8.dp, topEnd = 22.dp, bottomEnd = 22.dp, bottomStart = 22.dp))
                .background(bubbleBg)
                .border(
                    width = 2.5.dp,
                    color = bubbleBorder,
                    shape = RoundedCornerShape(topStart = 8.dp, topEnd = 22.dp, bottomEnd = 22.dp, bottomStart = 22.dp)
                )
                .padding(horizontal = 12.dp, vertical = 10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Chintu Sir",
                    style = MaterialTheme.typography.labelLarge,
                    color = SunnyOrange,
                    fontWeight = FontWeight.Bold
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Voice Switcher Pill
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(if (isCartoonVoice) BerryPink else RoyalPurple)
                            .border(1.dp, if (isCartoonVoice) BerryPinkDark else RoyalPurpleDark, RoundedCornerShape(50))
                            .clickable(onClick = onToggleVoice)
                            .testTag("voice_switcher_button")
                            .padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = if (isCartoonVoice) Icons.Filled.Face else Icons.Filled.RecordVoiceOver,
                            contentDescription = stringResource(R.string.toggle_voice_mode),
                            tint = Color.White,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = if (isCartoonVoice) "Cartoon" else "Teacher",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White,
                            fontSize = 11.sp
                        )
                    }

                    // Listen Again Button
                    Box(
                        modifier = Modifier
                            .size(30.dp)
                            .clip(CircleShape)
                            .background(SkyBlue)
                            .border(1.5.dp, SkyBlueDark, CircleShape)
                            .clickable(onClick = onReplayClick)
                            .testTag("chintu_replay_button"),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                            contentDescription = stringResource(R.string.repeat_speech),
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }

            if (hindiText.isNotBlank()) {
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = hindiText,
                    fontFamily = HindiFontFamily,
                    fontSize = 13.sp,
                    lineHeight = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isNightMode) MangoYellow else RoyalPurple,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
            if (englishText.isNotBlank()) {
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = englishText,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    color = primaryTextColor,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

/**
 * Multi-state expressive vector cartoon character "Chintu Sir":
 * - Automatic natural eye blinking
 * - Eyebrow raises when excited/speaking
 * - Real-time lip-sync mouth
 * - Waving hand during greetings, dancing during rhymes, jumping with raised hands on quiz wins
 */
@Composable
fun ChintuSirCanvas(
    mood: ChintuMood,
    lipPulse: Float,
    avatarSize: Dp = 100.dp,
    modifier: Modifier = Modifier
) {
    // Periodic auto eye blinking
    var isBlinking by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        while (true) {
            delay(2900L)
            isBlinking = true
            delay(140L)
            isBlinking = false
        }
    }

    val infinite = rememberInfiniteTransition(label = "chintu_motion")
    val phase by infinite.animateFloat(
        initialValue = 0f,
        targetValue = (2f * PI).toFloat(),
        animationSpec = infiniteRepeatable(tween(950, easing = LinearEasing)),
        label = "chintu_phase"
    )
    val smoothLip by animateFloatAsState(
        targetValue = lipPulse.coerceIn(0f, 1f),
        animationSpec = tween(90, easing = FastOutSlowInEasing),
        label = "lip_sync"
    )
    val jumpOffset by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(420), RepeatMode.Reverse),
        label = "jump"
    )
    val eyebrowLift by animateFloatAsState(
        targetValue = when (mood) {
            ChintuMood.CELEBRATING, ChintuMood.SPEAKING, ChintuMood.WAVING -> -3.5f
            ChintuMood.LISTENING -> -2.2f
            else -> 0f
        },
        animationSpec = spring(),
        label = "eyebrow"
    )

    Canvas(modifier = modifier.size(avatarSize)) {
        val w = size.width
        val h = size.height
        val cx = w * 0.5f

        val danceTilt = if (mood == ChintuMood.DANCING) sin(phase) * 9f else 0f
        val bodyJumpY = when (mood) {
            ChintuMood.CELEBRATING -> -jumpOffset * h * 0.085f
            ChintuMood.DANCING -> -kotlin.math.abs(sin(phase)) * h * 0.045f
            else -> sin(phase * 0.5f) * h * 0.012f
        }

        translate(top = bodyJumpY) {
            rotate(degrees = danceTilt, pivot = Offset(cx, h * 0.85f)) {
                // Shoulders & Teacher Kurta/Waistcoat
                val torsoTop = h * 0.68f
                drawRoundRect(
                    brush = Brush.verticalGradient(listOf(Color(0xFF29B6F6), Color(0xFF0288D1))),
                    topLeft = Offset(cx - w * 0.27f, torsoTop),
                    size = Size(w * 0.54f, h * 0.34f),
                    cornerRadius = CornerRadius(w * 0.16f, w * 0.16f)
                )
                // Collar & Cute Red Bowtie
                drawCircle(Color(0xFFFF5252), radius = w * 0.055f, center = Offset(cx - w * 0.06f, torsoTop + h * 0.045f))
                drawCircle(Color(0xFFFF5252), radius = w * 0.055f, center = Offset(cx + w * 0.06f, torsoTop + h * 0.045f))
                drawCircle(Color(0xFFFFC107), radius = w * 0.032f, center = Offset(cx, torsoTop + h * 0.045f))

                // Left Arm
                val leftArmAngle = when (mood) {
                    ChintuMood.CELEBRATING -> -135f
                    ChintuMood.DANCING -> -55f + sin(phase) * 28f
                    ChintuMood.LISTENING -> -110f
                    else -> 22f
                }
                rotate(degrees = leftArmAngle, pivot = Offset(cx - w * 0.22f, torsoTop + h * 0.08f)) {
                    drawLine(
                        color = Color(0xFF0288D1),
                        start = Offset(cx - w * 0.22f, torsoTop + h * 0.08f),
                        end = Offset(cx - w * 0.36f, torsoTop + h * 0.19f),
                        strokeWidth = w * 0.095f,
                        cap = StrokeCap.Round
                    )
                    drawCircle(
                        color = Color(0xFFFFC896),
                        radius = w * 0.055f,
                        center = Offset(cx - w * 0.38f, torsoTop + h * 0.20f)
                    )
                }

                // Right Arm (Waves during greeting, raises during celebration!)
                val rightArmAngle = when (mood) {
                    ChintuMood.WAVING -> -125f + sin(phase * 2f) * 24f
                    ChintuMood.CELEBRATING -> 135f
                    ChintuMood.DANCING -> 55f - sin(phase) * 28f
                    else -> -22f
                }
                rotate(degrees = rightArmAngle, pivot = Offset(cx + w * 0.22f, torsoTop + h * 0.08f)) {
                    drawLine(
                        color = Color(0xFF0288D1),
                        start = Offset(cx + w * 0.22f, torsoTop + h * 0.08f),
                        end = Offset(cx + w * 0.36f, torsoTop + h * 0.19f),
                        strokeWidth = w * 0.095f,
                        cap = StrokeCap.Round
                    )
                    drawCircle(
                        color = Color(0xFFFFC896),
                        radius = w * 0.055f,
                        center = Offset(cx + w * 0.38f, torsoTop + h * 0.20f)
                    )
                }

                // Neck
                drawRoundRect(
                    color = Color(0xFFF3B47E),
                    topLeft = Offset(cx - w * 0.07f, h * 0.60f),
                    size = Size(w * 0.14f, h * 0.11f),
                    cornerRadius = CornerRadius(8f, 8f)
                )

                // Ears
                val headCy = h * 0.44f
                val headR = w * 0.285f
                drawCircle(Color(0xFFF3B47E), radius = w * 0.065f, center = Offset(cx - headR * 0.98f, headCy + h * 0.02f))
                drawCircle(Color(0xFFF3B47E), radius = w * 0.065f, center = Offset(cx + headR * 0.98f, headCy + h * 0.02f))

                // Head
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(Color(0xFFFFD8B1), Color(0xFFF7B982)),
                        center = Offset(cx - headR * 0.2f, headCy - headR * 0.25f),
                        radius = headR * 1.4f
                    ),
                    radius = headR,
                    center = Offset(cx, headCy)
                )

                // Hair
                val hairPath = Path().apply {
                    moveTo(cx - headR * 0.98f, headCy - headR * 0.1f)
                    quadraticTo(cx - headR * 0.95f, headCy - headR * 1.15f, cx, headCy - headR * 1.08f)
                    quadraticTo(cx + headR * 0.95f, headCy - headR * 1.15f, cx + headR * 0.98f, headCy - headR * 0.1f)
                    quadraticTo(cx + headR * 0.55f, headCy - headR * 0.52f, cx + headR * 0.15f, headCy - headR * 0.45f)
                    quadraticTo(cx - headR * 0.35f, headCy - headR * 0.65f, cx - headR * 0.98f, headCy - headR * 0.1f)
                    close()
                }
                drawPath(hairPath, color = Color(0xFF261E24))

                // Scholar Academic Cap on top
                val capTopY = headCy - headR * 1.12f
                val mortarPath = Path().apply {
                    moveTo(cx, capTopY - h * 0.08f)
                    lineTo(cx + w * 0.30f, capTopY)
                    lineTo(cx, capTopY + h * 0.07f)
                    lineTo(cx - w * 0.30f, capTopY)
                    close()
                }
                drawPath(mortarPath, color = Color(0xFF1565C0))
                drawLine(
                    color = Color(0xFFFFC107),
                    start = Offset(cx + w * 0.26f, capTopY + h * 0.01f),
                    end = Offset(cx + w * 0.29f, capTopY + h * 0.14f),
                    strokeWidth = 3.5f,
                    cap = StrokeCap.Round
                )
                drawCircle(
                    color = Color(0xFFFFC107),
                    radius = 4.5f,
                    center = Offset(cx + w * 0.29f, capTopY + h * 0.15f)
                )

                // Eyebrows (raise dynamically!)
                val browY = headCy - headR * 0.34f + eyebrowLift
                drawLine(
                    color = Color(0xFF261E24),
                    start = Offset(cx - headR * 0.52f, browY),
                    end = Offset(cx - headR * 0.18f, browY - 1.5f),
                    strokeWidth = 4f,
                    cap = StrokeCap.Round
                )
                drawLine(
                    color = Color(0xFF261E24),
                    start = Offset(cx + headR * 0.18f, browY - 1.5f),
                    end = Offset(cx + headR * 0.52f, browY),
                    strokeWidth = 4f,
                    cap = StrokeCap.Round
                )

                // Eyes & Auto Blinking
                val eyeY = headCy - headR * 0.05f
                val leftEyeX = cx - headR * 0.34f
                val rightEyeX = cx + headR * 0.34f
                if (isBlinking) {
                    drawLine(
                        Color(0xFF261E24),
                        Offset(leftEyeX - 6f, eyeY),
                        Offset(leftEyeX + 6f, eyeY),
                        strokeWidth = 3.5f,
                        cap = StrokeCap.Round
                    )
                    drawLine(
                        Color(0xFF261E24),
                        Offset(rightEyeX - 6f, eyeY),
                        Offset(rightEyeX + 6f, eyeY),
                        strokeWidth = 3.5f,
                        cap = StrokeCap.Round
                    )
                } else {
                    drawCircle(Color.White, radius = headR * 0.20f, center = Offset(leftEyeX, eyeY))
                    drawCircle(Color.White, radius = headR * 0.20f, center = Offset(rightEyeX, eyeY))
                    drawCircle(Color(0xFF2B1D1A), radius = headR * 0.11f, center = Offset(leftEyeX + 1.5f, eyeY))
                    drawCircle(Color(0xFF2B1D1A), radius = headR * 0.11f, center = Offset(rightEyeX + 1.5f, eyeY))
                    drawCircle(Color.White, radius = headR * 0.045f, center = Offset(leftEyeX + 4f, eyeY - 3f))
                    drawCircle(Color.White, radius = headR * 0.045f, center = Offset(rightEyeX + 4f, eyeY - 3f))
                }

                // Cute Round Teacher Glasses
                val glassR = headR * 0.27f
                drawCircle(
                    color = Color(0xFF5D4037),
                    radius = glassR,
                    center = Offset(leftEyeX, eyeY),
                    style = Stroke(width = 3.4f)
                )
                drawCircle(
                    color = Color(0xFF5D4037),
                    radius = glassR,
                    center = Offset(rightEyeX, eyeY),
                    style = Stroke(width = 3.4f)
                )
                drawLine(
                    color = Color(0xFF5D4037),
                    start = Offset(leftEyeX + glassR, eyeY),
                    end = Offset(rightEyeX - glassR, eyeY),
                    strokeWidth = 3.4f
                )

                // Cute Rosy Cheeks & Button Nose
                drawCircle(Color(0xFFFF8A80).copy(alpha = 0.45f), radius = headR * 0.16f, center = Offset(cx - headR * 0.58f, headCy + headR * 0.25f))
                drawCircle(Color(0xFFFF8A80).copy(alpha = 0.45f), radius = headR * 0.16f, center = Offset(cx + headR * 0.58f, headCy + headR * 0.25f))
                drawCircle(Color(0xFFE58C5A), radius = headR * 0.08f, center = Offset(cx, headCy + headR * 0.16f))

                // Real-time Lip-Sync Mouth!
                val mouthY = headCy + headR * 0.44f
                if (smoothLip > 0.12f || mood == ChintuMood.CELEBRATING) {
                    val openFactor = if (mood == ChintuMood.CELEBRATING) 0.9f else smoothLip
                    val mouthW = headR * (0.36f + openFactor * 0.16f)
                    val mouthH = headR * (0.14f + openFactor * 0.28f)
                    drawOval(
                        color = Color(0xFF7B1F2E),
                        topLeft = Offset(cx - mouthW / 2f, mouthY - mouthH / 2f),
                        size = Size(mouthW, mouthH)
                    )
                    // Little pink tongue
                    drawOval(
                        color = Color(0xFFFF6E8A),
                        topLeft = Offset(cx - mouthW * 0.28f, mouthY),
                        size = Size(mouthW * 0.56f, mouthH * 0.42f)
                    )
                } else {
                    // Warm teacher smile
                    drawArc(
                        color = Color(0xFF5D1D25),
                        startAngle = 15f,
                        sweepAngle = 150f,
                        useCenter = false,
                        topLeft = Offset(cx - headR * 0.26f, mouthY - headR * 0.14f),
                        size = Size(headR * 0.52f, headR * 0.30f),
                        style = Stroke(width = 4.2f, cap = StrokeCap.Round)
                    )
                }
            }
        }
    }
}
