package com.example.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.CurriculumHindiGkData
import com.example.model.ArtType
import com.example.ui.components.ClayButton
import com.example.ui.components.ClayCard
import com.example.ui.components.VectorArtIllustration
import com.example.ui.theme.BerryPink
import com.example.ui.theme.BerryPinkDark
import com.example.ui.theme.CoralRed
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
fun DailyQuizScreen(
    uiState: BaalGuruUiState,
    viewModel: BaalGuruViewModel,
    onOpenStickerBook: () -> Unit,
    modifier: Modifier = Modifier
) {
    val questions = remember(uiState.selectedClass) {
        CurriculumHindiGkData.quizQuestionsFor(uiState.selectedClass)
    }
    var currentIdx by remember(uiState.selectedClass) { mutableIntStateOf(0) }
    var score by remember(uiState.selectedClass) { mutableIntStateOf(0) }
    var quizFinished by remember(uiState.selectedClass) { mutableStateOf(false) }
    var wrongHint by remember { mutableStateOf<String?>(null) }

    val cardBg = if (uiState.isNightMode) NightCardSurface else SoftWhite
    val cardLip = if (uiState.isNightMode) NightCardBorder else Color(0xFFD6E4FF)
    val textMain = if (uiState.isNightMode) NightInkLight else InkDark

    LaunchedEffect(currentIdx, quizFinished, uiState.selectedClass) {
        if (!quizFinished && currentIdx in questions.indices) {
            val q = questions[currentIdx]
            wrongHint = null
            if (q.isHindiSpeech) {
                viewModel.speakHindi(q.spokenPrompt, q.promptEn)
            } else {
                viewModel.speakEnglish(q.spokenPrompt, q.promptHi)
            }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 14.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (quizFinished) {
            ClayCard(
                topColor = cardBg,
                bottomColor = cardBg,
                lipColor = cardLip,
                cornerRadius = 26.dp,
                lipThickness = 8.dp
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    VectorArtIllustration(art = ArtType.STAR, size = 104.dp, isActive = true)
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "Super Star Champion!",
                        style = MaterialTheme.typography.headlineLarge,
                        color = SunnyOrange
                    )
                    Text(
                        text = "आपने ${questions.size} में से $score सही जवाब दिए!",
                        fontFamily = HindiFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 17.sp,
                        color = RoyalPurple
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        ClayButton(
                            onClick = {
                                currentIdx = 0
                                score = 0
                                quizFinished = false
                                viewModel.sound.playPop()
                            },
                            modifier = Modifier.weight(1f),
                            topColor = SkyBlue,
                            bottomColor = Color(0xFF039BE5),
                            lipColor = SkyBlueDark,
                            testTag = "quiz_retry_button"
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Filled.Refresh, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Play Again", style = MaterialTheme.typography.labelLarge, color = Color.White)
                            }
                        }
                        ClayButton(
                            onClick = onOpenStickerBook,
                            modifier = Modifier.weight(1f),
                            topColor = BerryPink,
                            bottomColor = Color(0xFFFF1744),
                            lipColor = BerryPinkDark,
                            testTag = "quiz_open_stickers_button"
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Filled.EmojiEvents, contentDescription = null, tint = MangoYellow, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Sticker Book", style = MaterialTheme.typography.labelLarge, color = Color.White)
                            }
                        }
                    }
                }
            }
        } else {
            val q = questions[currentIdx]
            // Progress Header Pill
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(RoyalPurple)
                        .padding(horizontal = 14.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = "${uiState.selectedClass.label} Test • Q ${currentIdx + 1}/${questions.size}",
                        style = MaterialTheme.typography.labelLarge,
                        color = Color.White
                    )
                }
                ClayButton(
                    onClick = {
                        if (q.isHindiSpeech) viewModel.speakHindi(q.spokenPrompt, q.promptEn)
                        else viewModel.speakEnglish(q.spokenPrompt, q.promptHi)
                    },
                    topColor = SkyBlue,
                    bottomColor = SkyBlue,
                    lipColor = SkyBlueDark,
                    cornerRadius = 16.dp,
                    lipThickness = 4.dp,
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.AutoMirrored.Filled.VolumeUp, contentDescription = "Speak question", tint = Color.White, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Listen", style = MaterialTheme.typography.labelLarge, color = Color.White)
                    }
                }
            }

            // Question Card
            ClayCard(
                topColor = cardBg,
                bottomColor = cardBg,
                lipColor = cardLip,
                cornerRadius = 24.dp,
                lipThickness = 7.dp
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    q.art?.let { art ->
                        VectorArtIllustration(art = art, size = 86.dp, isActive = true)
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                    Text(
                        text = q.promptEn,
                        fontFamily = if (q.isHindiSpeech) HindiFontFamily else MaterialTheme.typography.headlineMedium.fontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 21.sp,
                        color = textMain,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = q.promptHi,
                        fontFamily = HindiFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = SunnyOrange,
                        textAlign = TextAlign.Center
                    )
                }
            }

            // Answer Options
            val optionPalettes = listOf(
                Triple(SkyBlue, Color(0xFF039BE5), SkyBlueDark),
                Triple(MeadowGreen, Color(0xFF28A745), MeadowGreenDark),
                Triple(BerryPink, Color(0xFFFF1744), BerryPinkDark)
            )
            q.options.forEachIndexed { idx, opt ->
                val palette = optionPalettes[idx % optionPalettes.size]
                ClayCard(
                    topColor = palette.first,
                    bottomColor = palette.second,
                    lipColor = palette.third,
                    cornerRadius = 22.dp,
                    lipThickness = 6.dp,
                    testTag = "quiz_option_$idx",
                    onClick = {
                        if (idx == q.correctIndex) {
                            score += 1
                            wrongHint = null
                            if (currentIdx + 1 >= questions.size) {
                                quizFinished = true
                                viewModel.celebrate(
                                    starsToAward = 5,
                                    hindi = "वाह! आपने डेली टेस्ट जीत लिया! +5 सितारे!",
                                    english = "Champion! You finished the Daily Tuition Test! +5 Stars!"
                                )
                            } else {
                                viewModel.celebrate(
                                    starsToAward = 2,
                                    hindi = "बिल्कुल सही! शाबाश!",
                                    english = "Awesome! That's the right answer! +2 Stars!"
                                )
                                currentIdx += 1
                            }
                        } else {
                            wrongHint = "Oops! Try again — you can do it!"
                            viewModel.sound.playGentleTryAgain()
                            viewModel.speakBilingual("कोई बात नहीं! फिर से सोचकर सही बटन दबाओ!", "Nice try! Listen again and pick the right answer!")
                        }
                    }
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        opt.art?.let { art ->
                            VectorArtIllustration(art = art, size = 54.dp, isActive = true)
                            Spacer(modifier = Modifier.width(14.dp))
                        }
                        Text(
                            text = opt.label,
                            fontFamily = HindiFontFamily,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 20.sp,
                            color = Color.White
                        )
                    }
                }
            }

            wrongHint?.let { msg ->
                Text(
                    text = msg,
                    style = MaterialTheme.typography.titleMedium,
                    color = CoralRed
                )
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
    }
}
