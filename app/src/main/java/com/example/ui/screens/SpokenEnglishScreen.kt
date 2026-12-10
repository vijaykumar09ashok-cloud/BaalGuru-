package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.CurriculumEnglishData
import com.example.model.ChintuMood
import com.example.ui.components.ClayButton
import com.example.ui.components.ClayCard
import com.example.ui.components.VectorArtIllustration
import com.example.ui.theme.BerryPink
import com.example.ui.theme.BerryPinkDark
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

@Composable
fun SpokenEnglishScreen(
    uiState: BaalGuruUiState,
    viewModel: BaalGuruViewModel,
    modifier: Modifier = Modifier
) {
    val categories = CurriculumEnglishData.spokenCategories
    var selectedCatIdx by remember { mutableIntStateOf(0) }
    var activeLessonId by remember { mutableStateOf<String?>(null) }

    val selectedCategory = categories[selectedCatIdx]
    val cardBg = if (uiState.isNightMode) NightCardSurface else SoftWhite
    val cardLip = if (uiState.isNightMode) NightCardBorder else Color(0xFFD6E4FF)
    val textMain = if (uiState.isNightMode) NightInkLight else InkDark

    Column(modifier = modifier.fillMaxSize()) {
        // Glowing animated "Your Turn to Speak!" Mic Ring (3-second repeat prompt)
        AnimatedVisibility(
            visible = uiState.yourTurnCountdownSec > 0,
            enter = fadeIn() + scaleIn(),
            exit = fadeOut() + scaleOut()
        ) {
            YourTurnMicrophoneBanner(
                secondsLeft = uiState.yourTurnCountdownSec,
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
            )
        }

        // 5 Category Selector Pills
        LazyRow(
            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(categories.size) { index ->
                val cat = categories[index]
                val selected = index == selectedCatIdx
                val palette = when (index % 5) {
                    0 -> Triple(SunnyOrange, Color(0xFFFF9800), SunnyOrangeDark)
                    1 -> Triple(RoyalPurple, Color(0xFF9C6CFF), RoyalPurpleDark)
                    2 -> Triple(MeadowGreen, Color(0xFF4CD964), MeadowGreenDark)
                    3 -> Triple(SkyBlue, Color(0xFF4FC3F7), SkyBlueDark)
                    else -> Triple(BerryPink, Color(0xFFFF70A6), BerryPinkDark)
                }
                ClayButton(
                    onClick = {
                        selectedCatIdx = index
                        activeLessonId = null
                        viewModel.sound.playXylophoneClick(index)
                        viewModel.speakBilingual(
                            hindi = "आओ सीखें ${cat.hindiTitle}",
                            english = cat.title
                        )
                    },
                    topColor = if (selected) palette.first else cardBg,
                    bottomColor = if (selected) palette.second else cardBg,
                    lipColor = if (selected) palette.third else cardLip,
                    cornerRadius = 18.dp,
                    lipThickness = 5.dp,
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                    testTag = "spoken_cat_${cat.id}"
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        VectorArtIllustration(art = cat.art, size = 28.dp, isActive = selected)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = cat.title,
                            style = MaterialTheme.typography.labelLarge,
                            color = if (selected) Color.White else textMain
                        )
                    }
                }
            }
        }

        // Bilingual Spoken Sentences Cards
        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(selectedCategory.lessons, key = { it.id }) { lesson ->
                val isActive = activeLessonId == lesson.id
                ClayCard(
                    topColor = if (isActive) Color(0xFFFFF3CD) else cardBg,
                    bottomColor = if (isActive) Color(0xFFFFE599) else cardBg,
                    lipColor = if (isActive) MangoYellowDark else cardLip,
                    cornerRadius = 24.dp,
                    lipThickness = 7.dp,
                    testTag = "spoken_lesson_${lesson.id}",
                    onClick = {
                        activeLessonId = lesson.id
                        viewModel.sound.playPop()
                        viewModel.speakBilingual(
                            hindi = lesson.hindiExplain,
                            english = lesson.englishSentence,
                            startYourTurnMic = true,
                            mood = ChintuMood.SPEAKING
                        )
                    }
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(76.dp)
                                .clip(RoundedCornerShape(20.dp))
                                .background(
                                    Brush.radialGradient(
                                        listOf(SkyBlue.copy(alpha = 0.25f), MangoYellow.copy(alpha = 0.12f))
                                    )
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            VectorArtIllustration(
                                art = lesson.art,
                                size = 64.dp,
                                isActive = isActive
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = lesson.hindiExplain,
                                fontFamily = HindiFontFamily,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (uiState.isNightMode && !isActive) MangoYellow else RoyalPurple
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = lesson.englishSentence,
                                style = MaterialTheme.typography.titleLarge,
                                color = if (isActive) InkDark else textMain,
                                fontSize = 18.sp
                            )
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = "उच्चारण: ${lesson.phoneticHint}",
                                fontFamily = HindiFontFamily,
                                fontSize = 12.sp,
                                color = if (uiState.isNightMode && !isActive) Color(0xFFB8C4E8) else Color(0xFF5A627A)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(50))
                                        .background(SunnyOrange)
                                        .padding(horizontal = 10.dp, vertical = 4.dp)
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            imageVector = Icons.Filled.RecordVoiceOver,
                                            contentDescription = null,
                                            tint = Color.White,
                                            modifier = Modifier.size(14.dp)
                                        )
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(
                                            text = "Tap to Speak & Repeat",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = Color.White
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
            item { Spacer(modifier = Modifier.height(20.dp)) }
        }
    }
}

@Composable
private fun YourTurnMicrophoneBanner(
    secondsLeft: Int,
    modifier: Modifier = Modifier
) {
    val infinite = rememberInfiniteTransition(label = "mic_pulse")
    val ringScale by infinite.animateFloat(
        initialValue = 0.92f,
        targetValue = 1.18f,
        animationSpec = infiniteRepeatable(tween(520), RepeatMode.Reverse),
        label = "ring_scale"
    )
    ClayCard(
        modifier = modifier.fillMaxWidth(),
        topColor = BerryPink,
        bottomColor = Color(0xFFFF1744),
        lipColor = BerryPinkDark,
        cornerRadius = 22.dp,
        lipThickness = 6.dp
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(54.dp)
                    .scale(ringScale)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.28f))
                    .border(3.dp, MangoYellow, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(MangoYellow),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.Mic,
                        contentDescription = "Your Turn to Speak",
                        tint = InkDark,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column {
                Text(
                    text = "Your Turn to Speak!",
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.White
                )
                Text(
                    text = "बोलो बच्चों! ($secondsLeft s)",
                    fontFamily = HindiFontFamily,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = MangoYellow
                )
            }
        }
    }
}
