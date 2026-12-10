package com.example.ui.screens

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
import com.example.data.CurriculumEnglishData
import com.example.model.StudentClass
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
import com.example.ui.theme.TurquoiseTeal
import com.example.ui.theme.TurquoiseTealDark
import com.example.viewmodel.BaalGuruUiState
import com.example.viewmodel.BaalGuruViewModel

@Composable
fun PhonicsLabScreen(
    uiState: BaalGuruUiState,
    viewModel: BaalGuruViewModel,
    modifier: Modifier = Modifier
) {
    // Default tab adapts automatically to selectedClass (Nursery -> A-Z, LKG -> CVC, UKG -> Vowels & Grammar)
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
        // Sub-module tabs matching Nursery / LKG / UKG progression
        val tabs = listOf("A–Z Phonics", "Aa–Zz & CVC", "Vowels & A/An", "This/That & Opposites")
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
                    topColor = if (sel) SkyBlue else cardBg,
                    bottomColor = if (sel) Color(0xFF039BE5) else cardBg,
                    lipColor = if (sel) SkyBlueDark else cardLip,
                    cornerRadius = 16.dp,
                    lipThickness = 5.dp,
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                    testTag = "phonics_tab_$idx"
                ) {
                    Text(
                        text = tabs[idx],
                        style = MaterialTheme.typography.labelLarge,
                        color = if (sel) Color.White else textMain
                    )
                }
            }
        }

        when (activeTab) {
            0 -> AlphabetPhonicsGrid(
                showSmallLetter = false,
                uiState = uiState,
                viewModel = viewModel
            )
            1 -> LkgCvcAndCasesLab(
                uiState = uiState,
                viewModel = viewModel
            )
            2 -> UkgVowelsAndArticleGame(
                uiState = uiState,
                viewModel = viewModel
            )
            else -> UkgThisThatAndOpposites(
                uiState = uiState,
                viewModel = viewModel
            )
        }
    }
}

@Composable
private fun AlphabetPhonicsGrid(
    showSmallLetter: Boolean,
    uiState: BaalGuruUiState,
    viewModel: BaalGuruViewModel
) {
    var activeIndex by remember { mutableIntStateOf(-1) }
    val cardBg = if (uiState.isNightMode) NightCardSurface else SoftWhite
    val cardLip = if (uiState.isNightMode) NightCardBorder else Color(0xFFD6E4FF)
    val textMain = if (uiState.isNightMode) NightInkLight else InkDark
    val accents = listOf(SunnyOrange, SkyBlue, MeadowGreen, BerryPink, RoyalPurple, TurquoiseTeal)

    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 112.dp),
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        itemsIndexed(CurriculumEnglishData.phonicsAlphabet) { idx, item ->
            val isActive = idx == activeIndex
            val accent = accents[idx % accents.size]
            ClayCard(
                topColor = if (isActive) MangoYellow else cardBg,
                bottomColor = if (isActive) Color(0xFFFFD54F) else cardBg,
                lipColor = if (isActive) MangoYellowDark else cardLip,
                cornerRadius = 20.dp,
                lipThickness = 6.dp,
                contentPadding = PaddingValues(10.dp),
                testTag = "phonics_letter_${item.upper}",
                onClick = {
                    activeIndex = idx
                    viewModel.sound.playXylophoneClick(idx)
                    viewModel.speakEnglish(
                        text = "${item.upper} for ${item.word}!",
                        hindiSubtitle = "${item.upper}${item.lower} (${item.phonicsSound}) — ${item.word} (${item.hindiHint})"
                    )
                }
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = if (showSmallLetter) "${item.upper} ${item.lower}" else item.upper,
                        style = MaterialTheme.typography.headlineMedium,
                        color = if (isActive) InkDark else accent,
                        fontSize = 26.sp
                    )
                    VectorArtIllustration(art = item.art, size = 56.dp, isActive = isActive)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = item.word,
                        style = MaterialTheme.typography.titleMedium,
                        color = if (isActive) InkDark else textMain,
                        maxLines = 1
                    )
                    Text(
                        text = item.phonicsSound,
                        fontFamily = HindiFontFamily,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isActive) Color(0xFF4E342E) else RoyalPurple
                    )
                }
            }
        }
    }
}

@Composable
private fun LkgCvcAndCasesLab(
    uiState: BaalGuruUiState,
    viewModel: BaalGuruViewModel
) {
    var selectedCvcIdx by remember { mutableIntStateOf(0) }
    val cvcList = CurriculumEnglishData.cvcWords
    val activeCvc = cvcList[selectedCvcIdx]
    val cardBg = if (uiState.isNightMode) NightCardSurface else SoftWhite
    val cardLip = if (uiState.isNightMode) NightCardBorder else Color(0xFFD6E4FF)
    val textMain = if (uiState.isNightMode) NightInkLight else InkDark

    LazyColumn(
        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        // Interactive 3-Letter CVC Word Builder
        item {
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
                    Text(
                        text = "3-Letter CVC Word Builder",
                        style = MaterialTheme.typography.titleLarge,
                        color = SunnyOrange
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    VectorArtIllustration(art = activeCvc.art, size = 86.dp, isActive = true)
                    Spacer(modifier = Modifier.height(10.dp))

                    // Tap each letter block to sound out!
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        val letters = listOf(
                            Triple(activeCvc.c1, SkyBlue, SkyBlueDark),
                            Triple(activeCvc.vowel, BerryPink, BerryPinkDark),
                            Triple(activeCvc.c2, MeadowGreen, MeadowGreenDark)
                        )
                        letters.forEachIndexed { idx, (ch, cTop, cLip) ->
                            ClayButton(
                                onClick = {
                                    viewModel.sound.playXylophoneClick(idx * 2)
                                    viewModel.speakEnglish(ch, "अक्षर: ${ch.uppercase()} ${ch.lowercase()}")
                                },
                                topColor = cTop,
                                bottomColor = cTop,
                                lipColor = cLip,
                                cornerRadius = 18.dp,
                                modifier = Modifier.size(64.dp),
                                testTag = "cvc_block_$idx"
                            ) {
                                Text(
                                    text = ch,
                                    style = MaterialTheme.typography.displayMedium,
                                    color = Color.White
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    ClayButton(
                        onClick = {
                            viewModel.celebrate(
                                starsToAward = 1,
                                hindi = "${activeCvc.c1} + ${activeCvc.vowel} + ${activeCvc.c2} = ${activeCvc.word} (${activeCvc.hindiMeaning})!",
                                english = "${activeCvc.c1}, ${activeCvc.vowel}, ${activeCvc.c2} makes ${activeCvc.word}!"
                            )
                            viewModel.speakEnglish(
                                text = "${activeCvc.c1}, ${activeCvc.vowel}, ${activeCvc.c2}, ${activeCvc.word}!",
                                hindiSubtitle = "${activeCvc.word.uppercase()} = ${activeCvc.hindiMeaning}"
                            )
                        },
                        topColor = SunnyOrange,
                        bottomColor = Color(0xFFFF9800),
                        lipColor = SunnyOrangeDark,
                        testTag = "cvc_blend_button"
                    ) {
                        Text(
                            text = "Blend: ${activeCvc.word.uppercase()} (${activeCvc.hindiMeaning})",
                            fontFamily = HindiFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = Color.White
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(cvcList.size) { idx ->
                            val w = cvcList[idx]
                            val sel = idx == selectedCvcIdx
                            ClayButton(
                                onClick = {
                                    selectedCvcIdx = idx
                                    viewModel.sound.playPop()
                                    viewModel.speakEnglish(w.word, "${w.word} — ${w.hindiMeaning}")
                                },
                                topColor = if (sel) RoyalPurple else Color(0xFFEDE7F6),
                                bottomColor = if (sel) RoyalPurple else Color(0xFFEDE7F6),
                                lipColor = if (sel) RoyalPurpleDark else Color(0xFFD1C4E9),
                                cornerRadius = 14.dp,
                                lipThickness = 4.dp,
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                            ) {
                                Text(
                                    text = w.word,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = if (sel) Color.White else InkDark
                                )
                            }
                        }
                    }
                }
            }
        }

        // Capital & Small Letters Showcase (Aa - Zz)
        item {
            Text(
                text = "Capital & Small Letters (Aa – Zz)",
                style = MaterialTheme.typography.titleLarge,
                color = textMain,
                modifier = Modifier.padding(top = 6.dp)
            )
        }
        items(CurriculumEnglishData.phonicsAlphabet.chunked(3)) { rowItems ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                rowItems.forEach { card ->
                    ClayCard(
                        modifier = Modifier.weight(1f),
                        topColor = cardBg,
                        bottomColor = cardBg,
                        lipColor = cardLip,
                        cornerRadius = 18.dp,
                        lipThickness = 5.dp,
                        contentPadding = PaddingValues(8.dp),
                        onClick = {
                            viewModel.sound.playPop()
                            viewModel.speakEnglish(
                                "Capital ${card.upper}, small ${card.lower}, for ${card.word}",
                                "${card.upper}${card.lower} — ${card.word} (${card.hindiHint})"
                            )
                        }
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "${card.upper}${card.lower}",
                                style = MaterialTheme.typography.headlineMedium,
                                color = RoyalPurple
                            )
                            VectorArtIllustration(art = card.art, size = 40.dp)
                            Text(
                                text = card.word,
                                style = MaterialTheme.typography.labelMedium,
                                color = textMain,
                                maxLines = 1
                            )
                        }
                    }
                }
                repeat(3 - rowItems.size) { Spacer(modifier = Modifier.weight(1f)) }
            }
        }
    }
}

@Composable
private fun UkgVowelsAndArticleGame(
    uiState: BaalGuruUiState,
    viewModel: BaalGuruViewModel
) {
    val articles = CurriculumEnglishData.articleGameItems
    var gameIdx by remember { mutableIntStateOf(0) }
    var feedback by remember { mutableStateOf<String?>(null) }
    val current = articles[gameIdx]
    val cardBg = if (uiState.isNightMode) NightCardSurface else SoftWhite
    val cardLip = if (uiState.isNightMode) NightCardBorder else Color(0xFFD6E4FF)
    val textMain = if (uiState.isNightMode) NightInkLight else InkDark

    LazyColumn(
        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        // 5 Magic Vowels Banner
        item {
            ClayCard(
                topColor = cardBg,
                bottomColor = cardBg,
                lipColor = cardLip,
                cornerRadius = 24.dp,
                lipThickness = 7.dp
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "5 Magic Vowels (स्वर)",
                        fontFamily = HindiFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = BerryPink
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        val colors = listOf(SunnyOrange, SkyBlue, MeadowGreen, BerryPink, RoyalPurple)
                        CurriculumEnglishData.vowels.forEachIndexed { idx, (vowel, art) ->
                            ClayButton(
                                onClick = {
                                    viewModel.sound.playXylophoneClick(idx)
                                    viewModel.speakEnglish("Vowel $vowel!", "$vowel एक Magic Vowel है!")
                                },
                                topColor = colors[idx],
                                bottomColor = colors[idx],
                                lipColor = colors[idx].copy(alpha = 0.7f),
                                cornerRadius = 16.dp,
                                contentPadding = PaddingValues(8.dp),
                                modifier = Modifier.size(56.dp),
                                testTag = "vowel_$vowel"
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text(
                                        text = vowel,
                                        style = MaterialTheme.typography.titleLarge,
                                        color = Color.White
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Interactive A / An Game
        item {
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
                    Text(
                        text = "Interactive A / An Game",
                        style = MaterialTheme.typography.titleLarge,
                        color = RoyalPurple
                    )
                    Text(
                        text = "Vowel (a,e,i,o,u) से शुरू हो तो 'AN', बाकी के लिए 'A'!",
                        fontFamily = HindiFontFamily,
                        fontSize = 13.sp,
                        color = if (uiState.isNightMode) MangoYellow else Color(0xFF5A627A),
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    VectorArtIllustration(art = current.art, size = 94.dp, isActive = true)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "___ ${current.word}",
                        style = MaterialTheme.typography.displayMedium,
                        color = textMain
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        listOf("a" to SkyBlue to SkyBlueDark, "an" to MeadowGreen to MeadowGreenDark).forEach { (pair, lip) ->
                            val (choice, bg) = pair
                            ClayButton(
                                onClick = {
                                    if (choice == current.correctArticle) {
                                        feedback = "Correct! ${choice.uppercase()} ${current.word}!"
                                        viewModel.celebrate(
                                            starsToAward = 1,
                                            hindi = "बिल्कुल सही! ${current.hindiHint}",
                                            english = "Correct! $choice ${current.word}!"
                                        )
                                        gameIdx = (gameIdx + 1) % articles.size
                                    } else {
                                        feedback = "Oops! Try again — ${current.hindiHint}"
                                        viewModel.sound.playGentleTryAgain()
                                        viewModel.speakBilingual(current.hindiHint, "Try again! Look at the first letter of ${current.word}.")
                                    }
                                },
                                modifier = Modifier.weight(1f),
                                topColor = bg,
                                bottomColor = bg,
                                lipColor = lip,
                                testTag = "article_choice_$choice"
                            ) {
                                Text(
                                    text = choice.uppercase(),
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = Color.White
                                )
                            }
                        }
                    }
                    feedback?.let { msg ->
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = msg,
                            fontFamily = HindiFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = if (msg.startsWith("Correct")) MeadowGreen else CoralRed,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun UkgThisThatAndOpposites(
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
                text = "This (पास) vs That (दूर)",
                fontFamily = HindiFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 19.sp,
                color = textMain
            )
        }
        items(CurriculumEnglishData.thisThatItems) { item ->
            ClayCard(
                topColor = cardBg,
                bottomColor = cardBg,
                lipColor = cardLip,
                cornerRadius = 22.dp,
                lipThickness = 6.dp,
                onClick = {
                    viewModel.sound.playPop()
                    viewModel.speakBilingual(item.hindiExplain, item.sentence)
                }
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (item.isNear) {
                        VectorArtIllustration(art = item.art, size = 62.dp, isActive = true)
                        Spacer(modifier = Modifier.width(12.dp))
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .background(if (item.isNear) MeadowGreen else SunnyOrange)
                                .padding(horizontal = 10.dp, vertical = 3.dp)
                        ) {
                            Text(
                                text = if (item.isNear) "NEAR • THIS" else "FAR • THAT ➔",
                                style = MaterialTheme.typography.labelMedium,
                                color = Color.White
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = item.sentence,
                            style = MaterialTheme.typography.titleMedium,
                            color = textMain
                        )
                        Text(
                            text = item.hindiExplain,
                            fontFamily = HindiFontFamily,
                            fontSize = 12.sp,
                            color = RoyalPurple
                        )
                    }
                    if (!item.isNear) {
                        Spacer(modifier = Modifier.width(12.dp))
                        VectorArtIllustration(art = item.art, size = 56.dp, isActive = true)
                    }
                }
            }
        }

        item {
            Text(
                text = "Opposites (विलोम शब्द)",
                fontFamily = HindiFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 19.sp,
                color = textMain,
                modifier = Modifier.padding(top = 6.dp)
            )
        }
        items(CurriculumEnglishData.opposites) { pair ->
            ClayCard(
                topColor = cardBg,
                bottomColor = cardBg,
                lipColor = cardLip,
                cornerRadius = 22.dp,
                lipThickness = 6.dp,
                onClick = {
                    viewModel.sound.playXylophoneClick(3)
                    viewModel.speakBilingual(
                        hindi = "${pair.leftHindi} का उल्टा ${pair.rightHindi}!",
                        english = "${pair.leftWord} and ${pair.rightWord} are opposites!"
                    )
                }
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.weight(1f)) {
                        VectorArtIllustration(art = pair.leftArt, size = 54.dp)
                        Text(pair.leftWord, style = MaterialTheme.typography.titleMedium, color = SkyBlueDark)
                        Text(pair.leftHindi, fontFamily = HindiFontFamily, fontSize = 12.sp, color = textMain)
                    }
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(MangoYellow)
                            .border(1.5.dp, SunnyOrange, RoundedCornerShape(12.dp))
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Text("VS", style = MaterialTheme.typography.labelLarge, color = InkDark)
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.weight(1f)) {
                        VectorArtIllustration(art = pair.rightArt, size = 54.dp)
                        Text(pair.rightWord, style = MaterialTheme.typography.titleMedium, color = BerryPink)
                        Text(pair.rightHindi, fontFamily = HindiFontFamily, fontSize = 12.sp, color = textMain)
                    }
                }
            }
        }
    }
}
