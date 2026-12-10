package com.example.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.SpeechLang
import com.example.audio.SpeechSegment
import com.example.data.CurriculumEnglishData
import com.example.model.ChintuMood
import com.example.model.RhymeItem
import com.example.model.RhymeStageType
import com.example.ui.components.ClayButton
import com.example.ui.components.ClayCard
import com.example.ui.components.VectorArtIllustration
import com.example.ui.theme.BerryPink
import com.example.ui.theme.BerryPinkDark
import com.example.ui.theme.CoralRed
import com.example.ui.theme.CoralRedDark
import com.example.ui.theme.HindiFontFamily
import com.example.ui.theme.InkDark
import com.example.ui.theme.MangoYellow
import com.example.ui.theme.MangoYellowDark
import com.example.ui.theme.MeadowGreen
import com.example.ui.theme.MeadowGreenDark
import com.example.ui.theme.NightCardBorder
import com.example.ui.theme.NightCardSurface
import com.example.ui.theme.NightInkLight
import com.example.ui.theme.RoyalPurple
import com.example.ui.theme.RoyalPurpleDark
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SkyBlueDark
import com.example.ui.theme.SoftWhite
import com.example.ui.theme.SunnyOrange
import com.example.ui.theme.SunnyOrangeDark
import com.example.viewmodel.BaalGuruUiState
import com.example.viewmodel.BaalGuruViewModel
import kotlin.math.PI
import kotlin.math.sin

@Composable
fun RhymesTheaterScreen(
    uiState: BaalGuruUiState,
    viewModel: BaalGuruViewModel,
    modifier: Modifier = Modifier
) {
    var filterMode by remember { mutableIntStateOf(0) } // 0 = All, 1 = English, 2 = Hindi
    val allRhymes = CurriculumEnglishData.rhymes
    val visibleRhymes = remember(filterMode) {
        when (filterMode) {
            1 -> allRhymes.filter { !it.isHindi }
            2 -> allRhymes.filter { it.isHindi }
            else -> allRhymes
        }
    }
    var selectedRhymeId by remember { mutableStateOf(allRhymes.first().id) }
    val activeRhyme = visibleRhymes.firstOrNull { it.id == selectedRhymeId } ?: visibleRhymes.first()

    var isPlaying by remember { mutableStateOf(false) }
    var activeLineIndex by remember { mutableIntStateOf(-1) }

    DisposableEffect(Unit) {
        onDispose {
            viewModel.stopSpeechAndAnimations()
        }
    }

    fun startSinging(rhyme: RhymeItem) {
        isPlaying = true
        activeLineIndex = 0
        viewModel.sound.playSuccessChime()
        viewModel.updateBubble(
            hindi = if (rhyme.isHindi) "आओ गाएं: ${rhyme.title}" else "गाओ बच्चों: ${rhyme.title}",
            english = "Sing along with Chintu Sir!",
            mood = ChintuMood.DANCING
        )
        val lang = if (rhyme.isHindi) SpeechLang.HI_IN else SpeechLang.EN_IN
        val segments = rhyme.lines.mapIndexed { idx, line ->
            SpeechSegment(
                text = line,
                lang = lang,
                onStart = {
                    activeLineIndex = idx
                    viewModel.updateBubble(
                        hindi = if (rhyme.isHindi) line else "ताली बजाकर गाओ!",
                        english = if (rhyme.isHindi) rhyme.title else line,
                        mood = ChintuMood.DANCING
                    )
                }
            )
        }
        viewModel.speech.speakSequence(segments) {
            isPlaying = false
            activeLineIndex = -1
            viewModel.celebrate(
                starsToAward = 2,
                hindi = "वाह! बहुत सुंदर गाया!",
                english = "Bravo! Rhyme completed +2 Stars!"
            )
        }
    }

    fun stopSinging() {
        isPlaying = false
        activeLineIndex = -1
        viewModel.stopSpeechAndAnimations()
    }

    val cardBg = if (uiState.isNightMode) NightCardSurface else SoftWhite
    val cardLip = if (uiState.isNightMode) NightCardBorder else Color(0xFFD6E4FF)
    val textMain = if (uiState.isNightMode) NightInkLight else InkDark

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Language Filter Bar
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf("All 10 Rhymes", "English (5)", "हिन्दी (5)").forEachIndexed { idx, title ->
                    val sel = filterMode == idx
                    ClayButton(
                        onClick = {
                            stopSinging()
                            filterMode = idx
                            viewModel.sound.playXylophoneClick(idx)
                        },
                        modifier = Modifier.weight(1f),
                        topColor = if (sel) RoyalPurple else cardBg,
                        bottomColor = if (sel) Color(0xFF9C6CFF) else cardBg,
                        lipColor = if (sel) RoyalPurpleDark else cardLip,
                        cornerRadius = 16.dp,
                        lipThickness = 5.dp,
                        contentPadding = PaddingValues(horizontal = 6.dp, vertical = 8.dp),
                        testTag = "rhyme_filter_$idx"
                    ) {
                        Text(
                            text = title,
                            fontFamily = if (idx == 2) HindiFontFamily else MaterialTheme.typography.labelLarge.fontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            color = if (sel) Color.White else textMain,
                            maxLines = 1
                        )
                    }
                }
            }
        }

        // Rhyme Selector Strip
        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 14.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                itemsIndexed(visibleRhymes) { idx, rhyme ->
                    val selected = rhyme.id == activeRhyme.id
                    ClayCard(
                        modifier = Modifier.width(142.dp),
                        topColor = if (selected) MangoYellow else cardBg,
                        bottomColor = if (selected) SunnyOrange else cardBg,
                        lipColor = if (selected) SunnyOrangeDark else cardLip,
                        cornerRadius = 20.dp,
                        lipThickness = 6.dp,
                        contentPadding = PaddingValues(10.dp),
                        testTag = "rhyme_card_${rhyme.id}",
                        onClick = {
                            stopSinging()
                            selectedRhymeId = rhyme.id
                            viewModel.sound.playXylophoneClick(idx)
                        }
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            VectorArtIllustration(art = rhyme.art, size = 48.dp, isActive = selected)
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = rhyme.title,
                                fontFamily = if (rhyme.isHindi) HindiFontFamily else MaterialTheme.typography.labelLarge.fontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp,
                                color = if (selected) Color.White else textMain,
                                textAlign = TextAlign.Center,
                                maxLines = 2
                            )
                        }
                    }
                }
            }
        }

        // Live Animated Theater Stage
        item {
            AnimatedRhymeStage(
                rhyme = activeRhyme,
                isPlaying = isPlaying,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp)
            )
        }

        // Play / Stop Action Bar
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                ClayButton(
                    onClick = {
                        if (isPlaying) stopSinging() else startSinging(activeRhyme)
                    },
                    modifier = Modifier.weight(1f),
                    topColor = if (isPlaying) CoralRed else MeadowGreen,
                    bottomColor = if (isPlaying) Color(0xFFFF1744) else Color(0xFF28A745),
                    lipColor = if (isPlaying) CoralRedDark else MeadowGreenDark,
                    cornerRadius = 20.dp,
                    lipThickness = 6.dp,
                    testTag = "rhyme_play_stop_button"
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = if (isPlaying) Icons.Filled.Stop else Icons.Filled.PlayArrow,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (isPlaying) "Stop Song" else "Play Karaoke Rhyme!",
                            style = MaterialTheme.typography.titleMedium,
                            color = Color.White
                        )
                    }
                }
            }
        }

        // Real-Time Karaoke Lines Card
        item {
            ClayCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp),
                topColor = cardBg,
                bottomColor = cardBg,
                lipColor = cardLip,
                cornerRadius = 24.dp,
                lipThickness = 7.dp
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Filled.MusicNote,
                            contentDescription = null,
                            tint = BerryPink,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = activeRhyme.title,
                            fontFamily = if (activeRhyme.isHindi) HindiFontFamily else MaterialTheme.typography.titleLarge.fontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 19.sp,
                            color = if (uiState.isNightMode) MangoYellow else RoyalPurple
                        )
                    }

                    activeRhyme.lines.forEachIndexed { idx, line ->
                        val highlighted = idx == activeLineIndex
                        val rowBg by animateColorAsState(
                            targetValue = if (highlighted) MangoYellow.copy(alpha = 0.35f) else Color.Transparent,
                            animationSpec = tween(220),
                            label = "karaoke_bg"
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp))
                                .background(rowBg)
                                .border(
                                    width = if (highlighted) 2.dp else 0.dp,
                                    color = if (highlighted) SunnyOrange else Color.Transparent,
                                    shape = RoundedCornerShape(14.dp)
                                )
                                .padding(horizontal = 12.dp, vertical = 8.dp)
                        ) {
                            Text(
                                text = line,
                                fontFamily = if (activeRhyme.isHindi) HindiFontFamily else MaterialTheme.typography.bodyLarge.fontFamily,
                                fontSize = if (highlighted) 19.sp else 16.sp,
                                fontWeight = if (highlighted) FontWeight.ExtraBold else FontWeight.SemiBold,
                                color = if (highlighted) {
                                    if (uiState.isNightMode) MangoYellow else BerryPinkDark
                                } else {
                                    textMain
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AnimatedRhymeStage(
    rhyme: RhymeItem,
    isPlaying: Boolean,
    modifier: Modifier = Modifier
) {
    val infinite = rememberInfiniteTransition(label = "stage_anim")
    val waveShift by infinite.animateFloat(
        initialValue = 0f,
        targetValue = (2f * PI).toFloat(),
        animationSpec = infiniteRepeatable(tween(2400, easing = LinearEasing)),
        label = "wave"
    )
    val propMove by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(3400, easing = LinearEasing), RepeatMode.Reverse),
        label = "propMove"
    )

    val stageGradient = when (rhyme.stageType) {
        RhymeStageType.TWINKLE_STARS, RhymeStageType.CHANDA_MAMA ->
            listOf(Color(0xFF0D1B4C), Color(0xFF283593))
        RhymeStageType.SWIMMING_FISH ->
            listOf(Color(0xFF0288D1), Color(0xFF00ACC1))
        RhymeStageType.SCHOOL_BUS, RhymeStageType.WOODEN_HORSE ->
            listOf(Color(0xFF4FC3F7), Color(0xFF81C784))
        else ->
            listOf(Color(0xFF7C4DFF), Color(0xFFFF4D8D))
    }

    Box(
        modifier = modifier
            .height(175.dp)
            .clip(RoundedCornerShape(26.dp))
            .background(Brush.verticalGradient(stageGradient))
            .border(4.dp, MangoYellow, RoundedCornerShape(26.dp))
    ) {
        // Animated stage backdrop props (waves / stars / road / theater curtains)
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height

            when (rhyme.stageType) {
                RhymeStageType.SWIMMING_FISH -> {
                    // Animated turquoise water waves!
                    val wavePath = Path().apply {
                        moveTo(0f, h * 0.56f)
                        for (x in 0..w.toInt() step 24) {
                            val xf = x.toFloat()
                            val yf = h * 0.56f + sin(xf * 0.025f + waveShift) * 14f
                            lineTo(xf, yf)
                        }
                        lineTo(w, h)
                        lineTo(0f, h)
                        close()
                    }
                    drawPath(wavePath, Color(0xFF26C6DA).copy(alpha = 0.65f))
                    // Rising bubbles
                    for (i in 0..5) {
                        val bx = w * (0.14f + i * 0.15f)
                        val by = h * (0.9f - ((propMove + i * 0.17f) % 1f) * 0.75f)
                        drawCircle(Color.White.copy(alpha = 0.45f), radius = 7f + (i % 3) * 3f, center = Offset(bx, by))
                    }
                }
                RhymeStageType.TWINKLE_STARS, RhymeStageType.CHANDA_MAMA -> {
                    for (i in 0..10) {
                        val sx = w * ((i * 0.09f + 0.05f) % 0.92f)
                        val sy = h * (0.16f + (i % 3) * 0.24f)
                        val pulse = 0.35f + 0.65f * ((sin(waveShift + i * 1.1f) + 1f) / 2f)
                        drawCircle(Color(0xFFFFF59D).copy(alpha = pulse), radius = 5f + (i % 2) * 3f, center = Offset(sx, sy))
                    }
                }
                RhymeStageType.SCHOOL_BUS, RhymeStageType.WOODEN_HORSE -> {
                    // Road with moving dashes
                    drawRect(Color(0xFF455A64), Offset(0f, h * 0.72f), Size(w, h * 0.28f))
                    for (i in 0..6) {
                        val dx = ((i * w * 0.22f) - propMove * w * 0.35f + w) % (w + 60f) - 30f
                        drawRect(MangoYellow, Offset(dx, h * 0.84f), Size(38f, 8f))
                    }
                }
                else -> {
                    // Twinkling stage spotlights
                    drawCircle(Color.White.copy(alpha = 0.14f), radius = w * 0.28f, center = Offset(w * 0.25f, h * 0.3f))
                    drawCircle(Color.White.copy(alpha = 0.14f), radius = w * 0.28f, center = Offset(w * 0.75f, h * 0.3f))
                }
            }

            // Red Velvet Theater Curtains on left & right edges
            drawRect(Color(0xFFC62828), Offset(0f, 0f), Size(w * 0.075f, h))
            drawRect(Color(0xFFC62828), Offset(w * 0.925f, 0f), Size(w * 0.075f, h))
            drawRect(Color(0xFFB71C1C), Offset(0f, 0f), Size(w, h * 0.09f))
        }

        // Animated Center Vector Prop
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 36.dp),
            contentAlignment = Alignment.Center
        ) {
            val horizontalShift = if (isPlaying && (rhyme.stageType == RhymeStageType.SWIMMING_FISH || rhyme.stageType == RhymeStageType.SCHOOL_BUS)) {
                ((propMove - 0.5f) * 80f).dp
            } else {
                0.dp
            }
            Box(modifier = Modifier.padding(start = if (horizontalShift > 0.dp) horizontalShift else 0.dp, end = if (horizontalShift < 0.dp) -horizontalShift else 0.dp)) {
                VectorArtIllustration(
                    art = rhyme.art,
                    size = 112.dp,
                    isActive = isPlaying
                )
            }
        }
    }
}
