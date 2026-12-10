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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.CurriculumHindiGkData
import com.example.model.HindiVarna
import com.example.model.StudentClass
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
import com.example.ui.theme.TurquoiseTeal
import com.example.viewmodel.BaalGuruUiState
import com.example.viewmodel.BaalGuruViewModel

@Composable
fun HindiPathshalaScreen(
    uiState: BaalGuruUiState,
    viewModel: BaalGuruViewModel,
    modifier: Modifier = Modifier
) {
    var activeTab by remember { mutableIntStateOf(0) }
    LaunchedEffect(uiState.selectedClass) {
        activeTab = when (uiState.selectedClass) {
            StudentClass.NURSERY -> 0
            StudentClass.LKG -> 1
            StudentClass.UKG -> 2
        }
    }

    val cardBg = if (uiState.isNightMode) NightCardSurface else SoftWhite
    val cardLip = if (uiState.isNightMode) NightCardBorder else Color(0xFFD6E4FF)
    val textMain = if (uiState.isNightMode) NightInkLight else InkDark

    Column(modifier = modifier.fillMaxSize()) {
        val tabs = listOf("स्वर (अ–अः)", "व्यंजन (क–ज्ञ)", "शब्द बनाओ", "मात्राएँ (आ–ऊ)")
        LazyRow(
            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(tabs.size) { idx ->
                val sel = activeTab == idx
                ClayButton(
                    onClick = {
                        activeTab = idx
                        viewModel.sound.playXylophoneClick(idx)
                    },
                    topColor = if (sel) SunnyOrange else cardBg,
                    bottomColor = if (sel) Color(0xFFFF9800) else cardBg,
                    lipColor = if (sel) SunnyOrangeDark else cardLip,
                    cornerRadius = 16.dp,
                    lipThickness = 5.dp,
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                    testTag = "hindi_tab_$idx"
                ) {
                    Text(
                        text = tabs[idx],
                        fontFamily = HindiFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = if (sel) Color.White else textMain
                    )
                }
            }
        }

        when (activeTab) {
            0 -> HindiVarnaGrid(
                items = CurriculumHindiGkData.hindiSwar,
                uiState = uiState,
                viewModel = viewModel
            )
            1 -> HindiVarnaGrid(
                items = CurriculumHindiGkData.hindiVyanjan,
                uiState = uiState,
                viewModel = viewModel
            )
            2 -> HindiUkgWordsLab(uiState = uiState, viewModel = viewModel)
            else -> HindiMatraLab(uiState = uiState, viewModel = viewModel)
        }
    }
}

@Composable
private fun HindiVarnaGrid(
    items: List<HindiVarna>,
    uiState: BaalGuruUiState,
    viewModel: BaalGuruViewModel
) {
    var activeIdx by remember(items) { mutableIntStateOf(-1) }
    val cardBg = if (uiState.isNightMode) NightCardSurface else SoftWhite
    val cardLip = if (uiState.isNightMode) NightCardBorder else Color(0xFFD6E4FF)
    val textMain = if (uiState.isNightMode) NightInkLight else InkDark
    val accents = listOf(SunnyOrange, BerryPink, RoyalPurple, MeadowGreen, SkyBlue, TurquoiseTeal)

    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 108.dp),
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        itemsIndexed(items) { idx, varna ->
            val isActive = idx == activeIdx
            val accent = accents[idx % accents.size]
            ClayCard(
                topColor = if (isActive) MangoYellow else cardBg,
                bottomColor = if (isActive) Color(0xFFFFD54F) else cardBg,
                lipColor = if (isActive) MangoYellowDark else cardLip,
                cornerRadius = 20.dp,
                lipThickness = 6.dp,
                contentPadding = PaddingValues(10.dp),
                testTag = "hindi_varna_${varna.letter}",
                onClick = {
                    activeIdx = idx
                    viewModel.sound.playXylophoneClick(idx)
                    viewModel.speakHindi(
                        text = "${varna.letter} से ${varna.word}",
                        englishSubtitle = "${varna.letter} -> ${varna.word} (${varna.englishMeaning})"
                    )
                }
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = varna.letter,
                        fontFamily = HindiFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 30.sp,
                        color = if (isActive) InkDark else accent
                    )
                    VectorArtIllustration(art = varna.art, size = 50.dp, isActive = isActive)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = varna.word,
                        fontFamily = HindiFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = if (isActive) InkDark else textMain,
                        maxLines = 1
                    )
                    Text(
                        text = varna.englishMeaning,
                        style = MaterialTheme.typography.labelMedium,
                        color = if (isActive) Color(0xFF4E342E) else Color(0xFF6B7280),
                        maxLines = 1
                    )
                }
            }
        }
    }
}

@Composable
private fun HindiUkgWordsLab(
    uiState: BaalGuruUiState,
    viewModel: BaalGuruViewModel
) {
    val cardBg = if (uiState.isNightMode) NightCardSurface else SoftWhite
    val cardLip = if (uiState.isNightMode) NightCardBorder else Color(0xFFD6E4FF)
    val textMain = if (uiState.isNightMode) NightInkLight else InkDark

    LazyColumn(
        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            Text(
                text = "दो और तीन अक्षर वाले शब्द (UKG)",
                fontFamily = HindiFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = textMain
            )
        }
        items(CurriculumHindiGkData.hindiWordsUkg) { card ->
            ClayCard(
                topColor = cardBg,
                bottomColor = cardBg,
                lipColor = cardLip,
                cornerRadius = 22.dp,
                lipThickness = 6.dp,
                onClick = {
                    viewModel.sound.playSuccessChime()
                    val joinedSpoken = card.parts.joinToString(" और ")
                    viewModel.speakHindi(
                        text = "$joinedSpoken मिलकर बना ${card.word}!",
                        englishSubtitle = "${card.parts.joinToString(" + ")} = ${card.word} (${card.meaning})"
                    )
                }
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    VectorArtIllustration(art = card.art, size = 64.dp, isActive = true)
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            card.parts.forEachIndexed { idx, part ->
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(if (idx % 2 == 0) SkyBlue else BerryPink)
                                        .padding(horizontal = 10.dp, vertical = 4.dp)
                                ) {
                                    Text(
                                        text = part,
                                        fontFamily = HindiFontFamily,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 18.sp,
                                        color = Color.White
                                    )
                                }
                                if (idx < card.parts.lastIndex) {
                                    Text("+", style = MaterialTheme.typography.titleMedium, color = SunnyOrange)
                                }
                            }
                            Text("=", style = MaterialTheme.typography.titleLarge, color = MeadowGreen)
                            Text(
                                text = card.word,
                                fontFamily = HindiFontFamily,
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 24.sp,
                                color = if (uiState.isNightMode) MangoYellow else RoyalPurple
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Meaning: ${card.meaning}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = textMain
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun HindiMatraLab(
    uiState: BaalGuruUiState,
    viewModel: BaalGuruViewModel
) {
    val cardBg = if (uiState.isNightMode) NightCardSurface else SoftWhite
    val cardLip = if (uiState.isNightMode) NightCardBorder else Color(0xFFD6E4FF)
    val textMain = if (uiState.isNightMode) NightInkLight else InkDark

    LazyColumn(
        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            Text(
                text = "हिन्दी मात्रा पाठशाला (आ, इ, ई, उ, ऊ)",
                fontFamily = HindiFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = textMain
            )
        }
        items(CurriculumHindiGkData.hindiMatras) { matra ->
            ClayCard(
                topColor = cardBg,
                bottomColor = cardBg,
                lipColor = cardLip,
                cornerRadius = 22.dp,
                lipThickness = 6.dp,
                onClick = {
                    viewModel.sound.playXylophoneClick(4)
                    viewModel.speakHindi(
                        text = "${matra.matraName}: ${matra.baseLetter} में मात्रा लगाई तो बना ${matra.combinedLetter}, जैसे ${matra.exampleWord}",
                        englishSubtitle = "${matra.baseLetter} + ${matra.matraSymbol} = ${matra.combinedLetter} -> ${matra.exampleWord} (${matra.meaning})"
                    )
                }
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(64.dp)
                            .clip(RoundedCornerShape(18.dp))
                            .background(BerryPink),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = matra.combinedLetter,
                            fontFamily = HindiFontFamily,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 30.sp,
                            color = Color.White
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = matra.matraName,
                            fontFamily = HindiFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            color = SunnyOrange
                        )
                        Text(
                            text = "${matra.baseLetter}  +  ${matra.matraSymbol}  =  ${matra.combinedLetter}",
                            fontFamily = HindiFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp,
                            color = textMain
                        )
                        Text(
                            text = "शब्द: ${matra.exampleWord} (${matra.meaning})",
                            fontFamily = HindiFontFamily,
                            fontSize = 14.sp,
                            color = if (uiState.isNightMode) MangoYellow else RoyalPurple
                        )
                    }
                    VectorArtIllustration(art = matra.art, size = 54.dp, isActive = true)
                }
            }
        }
    }
}
