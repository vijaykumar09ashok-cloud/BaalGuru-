package com.example.ui.screens

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.SpeechLang
import com.example.audio.SpeechSegment
import com.example.model.ArtType
import com.example.model.ChintuMood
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
fun MathsPlaygroundScreen(
    uiState: BaalGuruUiState,
    viewModel: BaalGuruViewModel,
    modifier: Modifier = Modifier
) {
    var activeTab by remember { mutableIntStateOf(0) }
    LaunchedEffect(uiState.selectedClass) {
        activeTab = when (uiState.selectedClass) {
            StudentClass.NURSERY -> 0
            StudentClass.LKG -> 2
            StudentClass.UKG -> 3
        }
    }

    val cardBg = if (uiState.isNightMode) NightCardSurface else SoftWhite
    val cardLip = if (uiState.isNightMode) NightCardBorder else Color(0xFFD6E4FF)
    val textMain = if (uiState.isNightMode) NightInkLight else InkDark

    val maxCount = when (uiState.selectedClass) {
        StudentClass.NURSERY -> 20
        StudentClass.LKG -> 50
        StudentClass.UKG -> 100
    }

    Column(modifier = modifier.fillMaxSize()) {
        val tabs = listOf(
            "Pop & Count (1–$maxCount)",
            "Colors & Shapes",
            "Big/Small & More",
            "Tables (2–5) & +/−"
        )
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
                    topColor = if (sel) MeadowGreen else cardBg,
                    bottomColor = if (sel) Color(0xFF28A745) else cardBg,
                    lipColor = if (sel) MeadowGreenDark else cardLip,
                    cornerRadius = 16.dp,
                    lipThickness = 5.dp,
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                    testTag = "maths_tab_$idx"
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
            0 -> PopAndCountSection(maxCount = maxCount, uiState = uiState, viewModel = viewModel)
            1 -> ColorsAndShapesSection(uiState = uiState, viewModel = viewModel)
            2 -> VisualComparisonsSection(uiState = uiState, viewModel = viewModel)
            else -> TablesAndAddSubSection(uiState = uiState, viewModel = viewModel)
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun PopAndCountSection(
    maxCount: Int,
    uiState: BaalGuruUiState,
    viewModel: BaalGuruViewModel
) {
    var targetNumber by remember { mutableIntStateOf(5) }
    val popped = remember { mutableStateListOf<Int>() }
    val cardBg = if (uiState.isNightMode) NightCardSurface else SoftWhite
    val cardLip = if (uiState.isNightMode) NightCardBorder else Color(0xFFD6E4FF)
    val textMain = if (uiState.isNightMode) NightInkLight else InkDark

    Column(modifier = Modifier.fillMaxSize()) {
        // Interactive Pop-and-Count Play Card (for 1..12 visual tappable fruits/stars)
        val visualCount = targetNumber.coerceAtMost(12)
        ClayCard(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 6.dp),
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
                    text = "Tap & Pop to Count: $targetNumber!",
                    style = MaterialTheme.typography.titleLarge,
                    color = SunnyOrange
                )
                Text(
                    text = "Popped: ${popped.size} / $visualCount",
                    style = MaterialTheme.typography.labelLarge,
                    color = MeadowGreen
                )
                Spacer(modifier = Modifier.height(10.dp))

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    val art = if (targetNumber % 2 == 0) ArtType.STAR else ArtType.APPLE
                    for (i in 1..visualCount) {
                        val isPopped = i in popped
                        val scale by animateFloatAsState(
                            targetValue = if (isPopped) 1.2f else 1f,
                            animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
                            label = "pop_$i"
                        )
                        Box(
                            modifier = Modifier
                                .size(54.dp)
                                .scale(scale)
                                .clip(CircleShape)
                                .background(
                                    if (isPopped) MangoYellow.copy(alpha = 0.55f)
                                    else SkyBlue.copy(alpha = 0.18f)
                                )
                                .border(
                                    width = 2.dp,
                                    color = if (isPopped) SunnyOrange else SkyBlue,
                                    shape = CircleShape
                                )
                                .clickable {
                                    if (!isPopped) {
                                        popped.add(i)
                                        viewModel.sound.playPop()
                                        val countNow = popped.size
                                        viewModel.speakEnglish(
                                            text = "$countNow!",
                                            hindiSubtitle = "गिनती: $countNow!"
                                        )
                                        if (countNow == visualCount) {
                                            viewModel.celebrate(
                                                starsToAward = 1,
                                                hindi = "वाह! आपने पूरे $visualCount गिन लिए!",
                                                english = "Yay! You counted all $visualCount!"
                                            )
                                        }
                                    }
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            VectorArtIllustration(art = art, size = 38.dp, isActive = isPopped)
                            if (isPopped) {
                                Text(
                                    text = "${popped.indexOf(i) + 1}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = InkDark,
                                    modifier = Modifier
                                        .align(Alignment.BottomEnd)
                                        .clip(CircleShape)
                                        .background(Color.White)
                                        .padding(horizontal = 4.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        // Complete Number Board (1–20 Nursery / 1–50 LKG / 1–100 UKG)
        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 62.dp),
            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(maxCount) { index ->
                val num = index + 1
                val sel = num == targetNumber
                val colors = listOf(SunnyOrange, SkyBlue, MeadowGreen, BerryPink, RoyalPurple, TurquoiseTeal)
                val accent = colors[index % colors.size]
                ClayButton(
                    onClick = {
                        targetNumber = num
                        popped.clear()
                        viewModel.sound.playXylophoneClick(index)
                        viewModel.speakEnglish(
                            text = "$num",
                            hindiSubtitle = "संख्या $num"
                        )
                    },
                    topColor = if (sel) accent else cardBg,
                    bottomColor = if (sel) accent else cardBg,
                    lipColor = if (sel) accent.copy(alpha = 0.7f) else cardLip,
                    cornerRadius = 16.dp,
                    lipThickness = 5.dp,
                    contentPadding = PaddingValues(6.dp),
                    testTag = "num_$num"
                ) {
                    Text(
                        text = "$num",
                        style = MaterialTheme.typography.titleLarge,
                        color = if (sel) Color.White else textMain
                    )
                }
            }
        }
    }
}

@Composable
private fun ColorsAndShapesSection(
    uiState: BaalGuruUiState,
    viewModel: BaalGuruViewModel
) {
    val cardBg = if (uiState.isNightMode) NightCardSurface else SoftWhite
    val cardLip = if (uiState.isNightMode) NightCardBorder else Color(0xFFD6E4FF)
    val textMain = if (uiState.isNightMode) NightInkLight else InkDark

    val colorsList = listOf(
        Triple("Red", "लाल", Color(0xFFFF3B30)),
        Triple("Blue", "नीला", Color(0xFF007AFF)),
        Triple("Yellow", "पीला", Color(0xFFFFCC00)),
        Triple("Green", "हरा", Color(0xFF34C759)),
        Triple("Orange", "नारंगी", Color(0xFFFF9500)),
        Triple("Purple", "बैंगनी", Color(0xFF7C4DFF)),
        Triple("Pink", "गुलाबी", Color(0xFFFF4D8D))
    )
    val shapes = listOf(
        Triple("Circle", "गोला (गोल)", SkyBlue),
        Triple("Square", "वर्ग (चौकोर)", SunnyOrange),
        Triple("Triangle", "त्रिभुज (तिकोना)", MeadowGreen),
        Triple("Star", "तारा", MangoYellow),
        Triple("Heart", "दिल", BerryPink),
        Triple("Rectangle", "आयत", RoyalPurple)
    )

    LazyColumn(
        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            Text("Rainbow Colors (रंग पहचानो)", fontFamily = HindiFontFamily, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = textMain)
        }
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                items(colorsList.size) { idx ->
                    val (en, hi, col) = colorsList[idx]
                    ClayCard(
                        modifier = Modifier.width(108.dp),
                        topColor = col,
                        bottomColor = col,
                        lipColor = col.copy(alpha = 0.65f),
                        cornerRadius = 20.dp,
                        lipThickness = 6.dp,
                        onClick = {
                            viewModel.sound.playXylophoneClick(idx)
                            viewModel.speakBilingual("यह $hi रंग है!", "This is color $en!")
                        }
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(CircleShape)
                                    .background(Color.White.copy(alpha = 0.35f))
                                    .border(2.dp, Color.White, CircleShape)
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(en, style = MaterialTheme.typography.titleMedium, color = Color.White)
                            Text(hi, fontFamily = HindiFontFamily, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.White)
                        }
                    }
                }
            }
        }

        item {
            Text("Smart Shapes (आकार सीखो)", fontFamily = HindiFontFamily, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = textMain)
        }
        items(shapes.chunked(2).size) { rowIdx ->
            val pair = shapes.chunked(2)[rowIdx]
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                pair.forEachIndexed { idx, (en, hi, col) ->
                    ClayCard(
                        modifier = Modifier.weight(1f),
                        topColor = cardBg,
                        bottomColor = cardBg,
                        lipColor = cardLip,
                        cornerRadius = 22.dp,
                        lipThickness = 6.dp,
                        onClick = {
                            viewModel.sound.playPop()
                            viewModel.speakBilingual("यह $hi आकार है!", "This shape is a $en!")
                        }
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Canvas(modifier = Modifier.size(58.dp)) {
                                val w = size.width
                                val h = size.height
                                when (en) {
                                    "Circle" -> drawCircle(col, radius = w * 0.42f)
                                    "Square" -> drawRect(col, Offset(w * 0.14f, h * 0.14f), Size(w * 0.72f, h * 0.72f))
                                    "Rectangle" -> drawRect(col, Offset(w * 0.06f, h * 0.24f), Size(w * 0.88f, h * 0.52f))
                                    "Triangle" -> {
                                        val p = Path().apply {
                                            moveTo(w * 0.5f, h * 0.1f)
                                            lineTo(w * 0.9f, h * 0.88f)
                                            lineTo(w * 0.1f, h * 0.88f)
                                            close()
                                        }
                                        drawPath(p, col)
                                    }
                                    "Heart" -> {
                                        drawCircle(col, w * 0.24f, Offset(w * 0.34f, h * 0.36f))
                                        drawCircle(col, w * 0.24f, Offset(w * 0.66f, h * 0.36f))
                                        val p = Path().apply {
                                            moveTo(w * 0.12f, h * 0.44f)
                                            lineTo(w * 0.5f, h * 0.88f)
                                            lineTo(w * 0.88f, h * 0.44f)
                                            close()
                                        }
                                        drawPath(p, col)
                                    }
                                    else -> {
                                        val p = Path()
                                        for (i in 0 until 10) {
                                            val r = if (i % 2 == 0) w * 0.45f else w * 0.20f
                                            val a = Math.toRadians(-90.0 + i * 36.0)
                                            val x = w * 0.5f + (r * kotlin.math.cos(a)).toFloat()
                                            val y = h * 0.5f + (r * kotlin.math.sin(a)).toFloat()
                                            if (i == 0) p.moveTo(x, y) else p.lineTo(x, y)
                                        }
                                        p.close()
                                        drawPath(p, col)
                                    }
                                }
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(en, style = MaterialTheme.typography.titleMedium, color = col)
                            Text(hi, fontFamily = HindiFontFamily, fontSize = 13.sp, color = textMain)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun VisualComparisonsSection(
    uiState: BaalGuruUiState,
    viewModel: BaalGuruViewModel
) {
    data class CompareChallenge(
        val titleEn: String,
        val titleHi: String,
        val leftLabel: String,
        val rightLabel: String,
        val leftArt: ArtType,
        val rightArt: ArtType,
        val leftCount: Int,
        val rightCount: Int,
        val leftIsBig: Boolean,
        val answerLeft: Boolean
    )

    val challenges = remember {
        listOf(
            CompareChallenge("Tap the BIGGER animal!", "कौन सा जानवर बड़ा (Big) है?", "Elephant", "Fish", ArtType.ELEPHANT, ArtType.FISH, 1, 1, leftIsBig = true, answerLeft = true),
            CompareChallenge("Which box has MORE Apples?", "किस डिब्बे में ज़्यादा (More) सेब हैं?", "2 Apples", "5 Apples", ArtType.APPLE, ArtType.APPLE, 2, 5, leftIsBig = false, answerLeft = false),
            CompareChallenge("Tap the SMALLER item!", "कौन सा छोटा (Small) है?", "Rocket", "Ball", ArtType.ROCKET, ArtType.BALL, 1, 1, leftIsBig = true, answerLeft = false),
            CompareChallenge("Which box has MORE Stars?", "किसमें ज़्यादा (More) तारे हैं?", "6 Stars", "3 Stars", ArtType.STAR, ArtType.STAR, 6, 3, leftIsBig = false, answerLeft = true)
        )
    }
    var idx by remember { mutableIntStateOf(0) }
    val current = challenges[idx]
    val cardBg = if (uiState.isNightMode) NightCardSurface else SoftWhite
    val cardLip = if (uiState.isNightMode) NightCardBorder else Color(0xFFD6E4FF)
    val textMain = if (uiState.isNightMode) NightInkLight else InkDark

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(14.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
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
                Text(current.titleEn, style = MaterialTheme.typography.titleLarge, color = RoyalPurple, textAlign = TextAlign.Center)
                Text(current.titleHi, fontFamily = HindiFontFamily, fontWeight = FontWeight.Bold, fontSize = 15.sp, color = SunnyOrange)
                Spacer(modifier = Modifier.height(14.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    listOf(true, false).forEach { isLeft ->
                        val count = if (isLeft) current.leftCount else current.rightCount
                        val art = if (isLeft) current.leftArt else current.rightArt
                        val label = if (isLeft) current.leftLabel else current.rightLabel
                        val artSize = when {
                            count > 1 -> 34.dp
                            (isLeft && current.leftIsBig) || (!isLeft && !current.leftIsBig) -> 86.dp
                            else -> 46.dp
                        }
                        ClayCard(
                            modifier = Modifier.weight(1f),
                            topColor = if (isLeft) Color(0xFFE3F2FD) else Color(0xFFFFF3E0),
                            bottomColor = if (isLeft) Color(0xFFBBDEFB) else Color(0xFFFFE0B2),
                            lipColor = if (isLeft) SkyBlueDark else SunnyOrangeDark,
                            cornerRadius = 22.dp,
                            lipThickness = 6.dp,
                            onClick = {
                                if (isLeft == current.answerLeft) {
                                    viewModel.celebrate(1, "बिल्कुल सही जवाब! शाबाश!", "Correct! $label is right!")
                                    idx = (idx + 1) % challenges.size
                                } else {
                                    viewModel.sound.playGentleTryAgain()
                                    viewModel.speakBilingual("ध्यान से देखो और फिर से कोशिश करो!", "Look closely and try again!")
                                }
                            }
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(140.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(2.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    repeat(count.coerceAtMost(3)) {
                                        VectorArtIllustration(art = art, size = artSize, isActive = true)
                                    }
                                }
                                if (count > 3) {
                                    Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                                        repeat(count - 3) {
                                            VectorArtIllustration(art = art, size = artSize, isActive = true)
                                        }
                                    }
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(label, style = MaterialTheme.typography.titleMedium, color = InkDark)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TablesAndAddSubSection(
    uiState: BaalGuruUiState,
    viewModel: BaalGuruViewModel
) {
    var selectedTable by remember { mutableIntStateOf(2) }
    var activeRow by remember { mutableIntStateOf(-1) }
    var addSubIdx by remember { mutableIntStateOf(0) }

    data class MathProblem(
        val a: Int,
        val b: Int,
        val isAdd: Boolean,
        val art: ArtType,
        val itemName: String
    ) {
        val answer: Int get() = if (isAdd) a + b else a - b
        val options: List<Int> get() = listOf(answer, answer + 1, (answer - 1).coerceAtLeast(1)).distinct().sorted()
    }

    val problems = remember {
        listOf(
            MathProblem(3, 2, true, ArtType.APPLE, "Apples"),
            MathProblem(4, 3, true, ArtType.STAR, "Stars"),
            MathProblem(5, 2, false, ArtType.MANGO, "Mangoes"),
            MathProblem(6, 2, false, ArtType.BALL, "Balls"),
            MathProblem(4, 4, true, ArtType.ORANGE, "Oranges")
        )
    }
    val prob = problems[addSubIdx]

    val cardBg = if (uiState.isNightMode) NightCardSurface else SoftWhite
    val cardLip = if (uiState.isNightMode) NightCardBorder else Color(0xFFD6E4FF)
    val textMain = if (uiState.isNightMode) NightInkLight else InkDark

    LazyColumn(
        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        // Picture Addition & Subtraction Game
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
                        text = if (prob.isAdd) "Picture Addition (+)" else "Picture Subtraction (−)",
                        style = MaterialTheme.typography.titleLarge,
                        color = BerryPink
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                            repeat(prob.a) { VectorArtIllustration(art = prob.art, size = 28.dp) }
                        }
                        Text(
                            text = if (prob.isAdd) "  +  " else "  −  ",
                            style = MaterialTheme.typography.headlineMedium,
                            color = SunnyOrange
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                            repeat(prob.b) { VectorArtIllustration(art = prob.art, size = 28.dp) }
                        }
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "${prob.a} ${if (prob.isAdd) "+" else "−"} ${prob.b} = ?",
                        style = MaterialTheme.typography.displayMedium,
                        color = textMain
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        prob.options.forEach { opt ->
                            ClayButton(
                                onClick = {
                                    if (opt == prob.answer) {
                                        val word = if (prob.isAdd) "plus" else "minus"
                                        viewModel.celebrate(
                                            1,
                                            hindi = "शाबाश! सही उत्तर है $opt!",
                                            english = "Correct! ${prob.a} $word ${prob.b} equals $opt!"
                                        )
                                        addSubIdx = (addSubIdx + 1) % problems.size
                                    } else {
                                        viewModel.sound.playGentleTryAgain()
                                        viewModel.speakBilingual("फिर से गिनकर कोशिश करें!", "Count the pictures and try again!")
                                    }
                                },
                                modifier = Modifier.weight(1f),
                                topColor = SkyBlue,
                                bottomColor = Color(0xFF039BE5),
                                lipColor = SkyBlueDark,
                                testTag = "math_opt_$opt"
                            ) {
                                Text("$opt", style = MaterialTheme.typography.headlineMedium, color = Color.White)
                            }
                        }
                    }
                }
            }
        }

        // Rhythmic Multiplication Tables (2 to 5)
        item {
            ClayCard(
                topColor = cardBg,
                bottomColor = cardBg,
                lipColor = cardLip,
                cornerRadius = 24.dp,
                lipThickness = 7.dp
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "Rhythmic Tables (पहाड़े 2 से 5)",
                        fontFamily = HindiFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = RoyalPurple
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        (2..5).forEach { t ->
                            val sel = t == selectedTable
                            ClayButton(
                                onClick = {
                                    selectedTable = t
                                    activeRow = -1
                                    viewModel.sound.playXylophoneClick(t)
                                },
                                modifier = Modifier.weight(1f),
                                topColor = if (sel) SunnyOrange else Color(0xFFFFF3E0),
                                bottomColor = if (sel) SunnyOrange else Color(0xFFFFF3E0),
                                lipColor = if (sel) SunnyOrangeDark else Color(0xFFFFCC80),
                                cornerRadius = 14.dp,
                                lipThickness = 4.dp,
                                contentPadding = PaddingValues(6.dp)
                            ) {
                                Text("Table $t", style = MaterialTheme.typography.labelLarge, color = if (sel) Color.White else InkDark)
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    ClayButton(
                        onClick = {
                            val segments = (1..10).map { mult ->
                                SpeechSegment(
                                    text = "$selectedTable times $mult is ${selectedTable * mult}",
                                    lang = SpeechLang.EN_IN,
                                    onStart = {
                                        activeRow = mult
                                        viewModel.updateBubble(
                                            hindi = "$selectedTable का पहाड़ा: $selectedTable × $mult = ${selectedTable * mult}",
                                            english = "$selectedTable × $mult = ${selectedTable * mult}",
                                            mood = ChintuMood.DANCING
                                        )
                                    }
                                )
                            }
                            viewModel.speech.speakSequence(segments) {
                                activeRow = -1
                                viewModel.celebrate(2, "वाह! $selectedTable का पहाड़ा याद हो गया!", "Awesome! Table of $selectedTable completed!")
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        topColor = TurquoiseTeal,
                        bottomColor = Color(0xFF009688),
                        lipColor = TurquoiseTealDark,
                        testTag = "recite_table_button"
                    ) {
                        Text("Recite Table of $selectedTable Aloud!", style = MaterialTheme.typography.titleMedium, color = Color.White)
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        for (m in 1..10) {
                            val hi = m == activeRow
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(if (hi) MangoYellow.copy(alpha = 0.45f) else Color.Transparent)
                                    .clickable {
                                        activeRow = m
                                        viewModel.sound.playXylophoneClick(m)
                                        viewModel.speakEnglish(
                                            "$selectedTable times $m is ${selectedTable * m}",
                                            "$selectedTable × $m = ${selectedTable * m}"
                                        )
                                    }
                                    .padding(horizontal = 12.dp, vertical = 6.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("$selectedTable  ×  $m  =", style = MaterialTheme.typography.titleMedium, color = textMain)
                                Text("${selectedTable * m}", style = MaterialTheme.typography.titleLarge, color = SunnyOrange)
                            }
                        }
                    }
                }
            }
        }
    }
}
