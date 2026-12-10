package com.example.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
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
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Undo
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Public
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.CurriculumHindiGkData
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
import com.example.ui.theme.MeadowGreen
import com.example.ui.theme.MeadowGreenDark
import com.example.ui.theme.NeonCoral
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.NeonLime
import com.example.ui.theme.NeonMagenta
import com.example.ui.theme.NeonOrange
import com.example.ui.theme.NeonYellow
import com.example.ui.theme.NightCardBorder
import com.example.ui.theme.NightCardSurface
import com.example.ui.theme.NightInkLight
import com.example.ui.theme.RoyalPurple
import com.example.ui.theme.RoyalPurpleDark
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SkyBlueDark
import com.example.ui.theme.SlateDarkBg
import com.example.ui.theme.SoftWhite
import com.example.ui.theme.SunnyOrange
import com.example.ui.theme.SunnyOrangeDark
import com.example.viewmodel.BaalGuruUiState
import com.example.viewmodel.BaalGuruViewModel

private data class NeonStroke(
    val points: List<Offset>,
    val color: Color,
    val isRainbow: Boolean
)

@Composable
fun GkAndNeonSlateScreen(
    uiState: BaalGuruUiState,
    viewModel: BaalGuruViewModel,
    modifier: Modifier = Modifier
) {
    var mode by remember { mutableIntStateOf(0) } // 0 = GK World, 1 = Magic Neon Slate
    val cardBg = if (uiState.isNightMode) NightCardSurface else SoftWhite
    val cardLip = if (uiState.isNightMode) NightCardBorder else Color(0xFFD6E4FF)
    val textMain = if (uiState.isNightMode) NightInkLight else InkDark

    Column(modifier = modifier.fillMaxSize()) {
        // Top mode toggle: GK World vs Magic Neon Tracing Slate
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            ClayButton(
                onClick = {
                    mode = 0
                    viewModel.sound.playXylophoneClick(1)
                },
                modifier = Modifier.weight(1f),
                topColor = if (mode == 0) SkyBlue else cardBg,
                bottomColor = if (mode == 0) Color(0xFF039BE5) else cardBg,
                lipColor = if (mode == 0) SkyBlueDark else cardLip,
                cornerRadius = 18.dp,
                testTag = "tab_gk_world"
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.Public, contentDescription = null, tint = if (mode == 0) Color.White else SkyBlue, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("GK World", style = MaterialTheme.typography.titleMedium, color = if (mode == 0) Color.White else textMain)
                }
            }
            ClayButton(
                onClick = {
                    mode = 1
                    viewModel.sound.playXylophoneClick(5)
                    viewModel.speakBilingual("जादुई नियॉन स्लेट पर उंगली से लिखो!", "Trace glowing neon letters with rainbow sparkles!")
                },
                modifier = Modifier.weight(1f),
                topColor = if (mode == 1) RoyalPurple else cardBg,
                bottomColor = if (mode == 1) Color(0xFF9C6CFF) else cardBg,
                lipColor = if (mode == 1) RoyalPurpleDark else cardLip,
                cornerRadius = 18.dp,
                testTag = "tab_neon_slate"
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.Brush, contentDescription = null, tint = if (mode == 1) MangoYellow else RoyalPurple, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Neon Slate", style = MaterialTheme.typography.titleMedium, color = if (mode == 1) Color.White else textMain)
                }
            }
        }

        if (mode == 0) {
            GkWorldSection(uiState = uiState, viewModel = viewModel)
        } else {
            MagicNeonSlateSection(uiState = uiState, viewModel = viewModel)
        }
    }
}

@Composable
private fun GkWorldSection(
    uiState: BaalGuruUiState,
    viewModel: BaalGuruViewModel
) {
    val categories = CurriculumHindiGkData.gkCategories
    var selectedCatIdx by remember { mutableIntStateOf(0) }
    var activeItemName by remember { mutableStateOf<String?>(null) }
    val selectedCat = categories[selectedCatIdx]
    val cardBg = if (uiState.isNightMode) NightCardSurface else SoftWhite
    val cardLip = if (uiState.isNightMode) NightCardBorder else Color(0xFFD6E4FF)
    val textMain = if (uiState.isNightMode) NightInkLight else InkDark

    Column(modifier = Modifier.fillMaxSize()) {
        LazyRow(
            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(categories.size) { idx ->
                val cat = categories[idx]
                val sel = idx == selectedCatIdx
                ClayButton(
                    onClick = {
                        selectedCatIdx = idx
                        activeItemName = null
                        viewModel.sound.playXylophoneClick(idx)
                        viewModel.speakBilingual("आओ जानें ${cat.hindiTitle}!", "Let's learn about ${cat.title}!")
                    },
                    topColor = if (sel) SunnyOrange else cardBg,
                    bottomColor = if (sel) Color(0xFFFF9800) else cardBg,
                    lipColor = if (sel) SunnyOrangeDark else cardLip,
                    cornerRadius = 16.dp,
                    lipThickness = 5.dp,
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 7.dp),
                    testTag = "gk_cat_${cat.id}"
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        VectorArtIllustration(art = cat.art, size = 26.dp, isActive = sel)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(cat.title, style = MaterialTheme.typography.labelLarge, color = if (sel) Color.White else textMain)
                    }
                }
            }
        }

        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 152.dp),
            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(selectedCat.items) { item ->
                val active = activeItemName == item.name
                ClayCard(
                    topColor = if (active) Color(0xFFFFF3CD) else cardBg,
                    bottomColor = if (active) Color(0xFFFFE082) else cardBg,
                    lipColor = if (active) SunnyOrangeDark else cardLip,
                    cornerRadius = 22.dp,
                    lipThickness = 6.dp,
                    testTag = "gk_item_${item.name}",
                    onClick = {
                        activeItemName = item.name
                        viewModel.sound.playPop()
                        viewModel.speakBilingual(
                            hindi = "यह है ${item.hindiName}!",
                            english = "${item.name}. ${item.funFact}"
                        )
                    }
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        VectorArtIllustration(art = item.art, size = 70.dp, isActive = active)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = item.name,
                            style = MaterialTheme.typography.titleMedium,
                            color = if (active) InkDark else textMain
                        )
                        Text(
                            text = item.hindiName,
                            fontFamily = HindiFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = BerryPink
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = item.funFact,
                            style = MaterialTheme.typography.bodyMedium,
                            fontSize = 12.sp,
                            color = if (active) Color(0xFF4E342E) else if (uiState.isNightMode) Color(0xFFB8C4E8) else Color(0xFF5A627A),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun MagicNeonSlateSection(
    uiState: BaalGuruUiState,
    viewModel: BaalGuruViewModel
) {
    // Guide sets: 0 = A-Z, 1 = अ-ज्ञ, 2 = 1-20, 3 = Free
    var guideCategory by remember { mutableIntStateOf(0) }
    val guideItems = remember(guideCategory) {
        when (guideCategory) {
            0 -> ('A'..'Z').map { it.toString() }
            1 -> (CurriculumHindiGkData.hindiSwar + CurriculumHindiGkData.hindiVyanjan).map { it.letter }
            2 -> (1..20).map { it.toString() }
            else -> listOf("")
        }
    }
    var selectedGuideIdx by remember(guideCategory) { mutableIntStateOf(0) }
    val activeGuideChar = guideItems.getOrElse(selectedGuideIdx) { "" }

    val neonPalette = listOf(NeonCyan, NeonMagenta, NeonLime, NeonYellow, NeonOrange, NeonCoral)
    var selectedColor by remember { mutableStateOf(NeonCyan) }
    var isRainbowBrush by remember { mutableStateOf(true) }

    val completedStrokes = remember { mutableStateListOf<NeonStroke>() }
    val activeStrokePoints = remember { mutableStateListOf<Offset>() }
    val sparkles = remember { mutableStateListOf<Pair<Offset, Color>>() }

    val cardBg = if (uiState.isNightMode) NightCardSurface else SoftWhite
    val cardLip = if (uiState.isNightMode) NightCardBorder else Color(0xFFD6E4FF)
    val textMain = if (uiState.isNightMode) NightInkLight else InkDark

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 12.dp, vertical = 4.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Dotted Guide Category Bar (A-Z, अ-ज्ञ, 1-20, Free)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            listOf("A–Z", "अ–ज्ञ", "1–20", "Free").forEachIndexed { idx, label ->
                val sel = guideCategory == idx
                ClayButton(
                    onClick = {
                        guideCategory = idx
                        completedStrokes.clear()
                        sparkles.clear()
                        viewModel.sound.playXylophoneClick(idx)
                    },
                    modifier = Modifier.weight(1f),
                    topColor = if (sel) BerryPink else cardBg,
                    bottomColor = if (sel) BerryPink else cardBg,
                    lipColor = if (sel) BerryPinkDark else cardLip,
                    cornerRadius = 14.dp,
                    lipThickness = 4.dp,
                    contentPadding = PaddingValues(vertical = 6.dp, horizontal = 4.dp)
                ) {
                    Text(
                        text = label,
                        fontFamily = if (idx == 1) HindiFontFamily else MaterialTheme.typography.labelLarge.fontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        color = if (sel) Color.White else textMain
                    )
                }
            }
        }

        // Character Picker Strip when a dotted guide set is selected
        if (guideCategory != 3) {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                items(guideItems.size) { idx ->
                    val ch = guideItems[idx]
                    val sel = idx == selectedGuideIdx
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (sel) MangoYellow else cardBg)
                            .border(2.dp, if (sel) SunnyOrange else cardLip, RoundedCornerShape(12.dp))
                            .clickable {
                                selectedGuideIdx = idx
                                completedStrokes.clear()
                                sparkles.clear()
                                viewModel.sound.playPop()
                                if (guideCategory == 1) {
                                    viewModel.speakHindi("लिखो $ch", "Trace Hindi letter $ch")
                                } else {
                                    viewModel.speakEnglish("Trace $ch", "अब लिखें: $ch")
                                }
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = ch,
                            fontFamily = if (guideCategory == 1) HindiFontFamily else MaterialTheme.typography.titleMedium.fontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            color = if (sel) InkDark else textMain
                        )
                    }
                }
            }
        }

        // Interactive Glowing Neon Canvas Chalkboard!
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .clip(RoundedCornerShape(26.dp))
                .background(SlateDarkBg)
                .border(4.dp, if (isRainbowBrush) NeonMagenta else selectedColor, RoundedCornerShape(26.dp))
                .testTag("magic_neon_canvas"),
            contentAlignment = Alignment.Center
        ) {
            // Dotted / Ghosted Tracing Guide Character centered on the chalkboard
            if (activeGuideChar.isNotBlank()) {
                Text(
                    text = activeGuideChar,
                    fontFamily = if (guideCategory == 1) HindiFontFamily else MaterialTheme.typography.displayLarge.fontFamily,
                    fontSize = 190.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White.copy(alpha = 0.16f),
                    textAlign = TextAlign.Center
                )
            }

            // Neon Chalk Drawing Layer with Sparkle Trails
            Canvas(
                modifier = Modifier
                    .fillMaxSize()
                    .pointerInput(selectedColor, isRainbowBrush) {
                        detectDragGestures(
                            onDragStart = { offset ->
                                activeStrokePoints.clear()
                                activeStrokePoints.add(offset)
                                sparkles.add(offset to if (isRainbowBrush) neonPalette.random() else selectedColor)
                                if (sparkles.size > 48) sparkles.removeAt(0)
                            },
                            onDrag = { change, _ ->
                                change.consume()
                                val pos = change.position
                                activeStrokePoints.add(pos)
                                if (activeStrokePoints.size % 3 == 0) {
                                    sparkles.add(pos to neonPalette[(sparkles.size) % neonPalette.size])
                                    if (sparkles.size > 56) sparkles.removeAt(0)
                                }
                            },
                            onDragEnd = {
                                if (activeStrokePoints.isNotEmpty()) {
                                    completedStrokes.add(
                                        NeonStroke(
                                            points = activeStrokePoints.toList(),
                                            color = selectedColor,
                                            isRainbow = isRainbowBrush
                                        )
                                    )
                                    activeStrokePoints.clear()
                                }
                            }
                        )
                    }
            ) {
                // Subtle chalkboard guide lines
                val lineColor = Color.White.copy(alpha = 0.08f)
                drawLine(lineColor, Offset(24f, size.height * 0.25f), Offset(size.width - 24f, size.height * 0.25f), 2f)
                drawLine(lineColor, Offset(24f, size.height * 0.50f), Offset(size.width - 24f, size.height * 0.50f), 2f)
                drawLine(lineColor, Offset(24f, size.height * 0.75f), Offset(size.width - 24f, size.height * 0.75f), 2f)

                val allStrokes = completedStrokes + if (activeStrokePoints.isNotEmpty()) {
                    listOf(NeonStroke(activeStrokePoints.toList(), selectedColor, isRainbowBrush))
                } else emptyList()

                allStrokes.forEach { stroke ->
                    if (stroke.points.size >= 2) {
                        val path = Path().apply {
                            moveTo(stroke.points.first().x, stroke.points.first().y)
                            for (i in 1 until stroke.points.size) {
                                val prev = stroke.points[i - 1]
                                val curr = stroke.points[i]
                                quadraticTo(prev.x, prev.y, (prev.x + curr.x) / 2f, (prev.y + curr.y) / 2f)
                            }
                        }
                        val rainbowBrush = Brush.linearGradient(
                            colors = listOf(NeonCyan, NeonMagenta, NeonYellow, NeonLime, NeonOrange, NeonCyan)
                        )
                        // Outer soft neon glow
                        if (stroke.isRainbow) {
                            drawPath(
                                path = path,
                                brush = rainbowBrush,
                                alpha = 0.32f,
                                style = Stroke(width = 30f, cap = StrokeCap.Round, join = StrokeJoin.Round)
                            )
                            drawPath(
                                path = path,
                                brush = rainbowBrush,
                                style = Stroke(width = 14f, cap = StrokeCap.Round, join = StrokeJoin.Round)
                            )
                        } else {
                            drawPath(
                                path = path,
                                color = stroke.color.copy(alpha = 0.30f),
                                style = Stroke(width = 30f, cap = StrokeCap.Round, join = StrokeJoin.Round)
                            )
                            drawPath(
                                path = path,
                                color = stroke.color,
                                style = Stroke(width = 14f, cap = StrokeCap.Round, join = StrokeJoin.Round)
                            )
                        }
                        // Crisp bright white neon core
                        drawPath(
                            path = path,
                            color = Color.White.copy(alpha = 0.85f),
                            style = Stroke(width = 5f, cap = StrokeCap.Round, join = StrokeJoin.Round)
                        )
                    }
                }

                // Glowing sparkle trail stars
                sparkles.forEachIndexed { idx, (pos, col) ->
                    val r = 4f + (idx % 3) * 2.5f
                    drawCircle(col.copy(alpha = 0.45f), radius = r * 2.2f, center = pos)
                    drawCircle(Color.White, radius = r * 0.65f, center = pos)
                }
            }
        }

        // Neon Chalk Palette + Rainbow Brush + Undo/Clear/Done controls
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                // Rainbow Brush Toggle
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(Brush.sweepGradient(listOf(NeonCyan, NeonMagenta, NeonYellow, NeonLime, NeonCyan)))
                        .border(if (isRainbowBrush) 3.dp else 1.dp, Color.White, CircleShape)
                        .clickable {
                            isRainbowBrush = true
                            viewModel.sound.playPop()
                        }
                        .testTag("rainbow_brush_button"),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Filled.AutoAwesome, contentDescription = "Rainbow brush", tint = InkDark, modifier = Modifier.size(20.dp))
                }

                neonPalette.take(5).forEach { col ->
                    val sel = !isRainbowBrush && selectedColor == col
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clip(CircleShape)
                            .background(col)
                            .border(if (sel) 3.dp else 1.5.dp, Color.White, CircleShape)
                            .clickable {
                                isRainbowBrush = false
                                selectedColor = col
                                viewModel.sound.playPop()
                            }
                    )
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                ClayButton(
                    onClick = {
                        if (completedStrokes.isNotEmpty()) {
                            completedStrokes.removeAt(completedStrokes.lastIndex)
                            viewModel.sound.playPop()
                        }
                    },
                    topColor = SkyBlue,
                    bottomColor = SkyBlue,
                    lipColor = SkyBlueDark,
                    cornerRadius = 14.dp,
                    lipThickness = 4.dp,
                    contentPadding = PaddingValues(8.dp),
                    testTag = "slate_undo_button"
                ) {
                    Icon(Icons.AutoMirrored.Filled.Undo, contentDescription = stringResource(R.string.undo_stroke), tint = Color.White, modifier = Modifier.size(20.dp))
                }
                ClayButton(
                    onClick = {
                        completedStrokes.clear()
                        sparkles.clear()
                        viewModel.sound.playPop()
                    },
                    topColor = CoralRed,
                    bottomColor = CoralRed,
                    lipColor = CoralRedDark,
                    cornerRadius = 14.dp,
                    lipThickness = 4.dp,
                    contentPadding = PaddingValues(8.dp),
                    testTag = "slate_clear_button"
                ) {
                    Icon(Icons.Filled.Delete, contentDescription = stringResource(R.string.clear_slate), tint = Color.White, modifier = Modifier.size(20.dp))
                }
                ClayButton(
                    onClick = {
                        viewModel.celebrate(
                            starsToAward = 2,
                            hindi = "वाह! क्या सुंदर लिखा है!",
                            english = "Super drawing! You earned 2 Stars!"
                        )
                    },
                    topColor = MeadowGreen,
                    bottomColor = MeadowGreen,
                    lipColor = MeadowGreenDark,
                    cornerRadius = 14.dp,
                    lipThickness = 4.dp,
                    contentPadding = PaddingValues(8.dp),
                    testTag = "slate_done_button"
                ) {
                    Icon(Icons.Filled.CheckCircle, contentDescription = "Finish drawing", tint = Color.White, modifier = Modifier.size(20.dp))
                }
            }
        }
    }
}
