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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.AppScreen
import com.example.model.ArtType
import com.example.model.StudentClass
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
import com.example.ui.theme.TurquoiseTeal
import com.example.ui.theme.TurquoiseTealDark
import com.example.viewmodel.BaalGuruUiState
import com.example.viewmodel.BaalGuruViewModel

private data class ModuleMenuCardSpec(
    val screen: AppScreen,
    val title: String,
    val hindiSubtitle: String,
    val classHint: String,
    val art: ArtType,
    val topColor: Color,
    val bottomColor: Color,
    val lipColor: Color
)

@Composable
fun HomeDashboardScreen(
    uiState: BaalGuruUiState,
    viewModel: BaalGuruViewModel,
    onNavigate: (AppScreen) -> Unit,
    modifier: Modifier = Modifier
) {
    val cardBg = if (uiState.isNightMode) NightCardSurface else SoftWhite
    val cardLip = if (uiState.isNightMode) NightCardBorder else Color(0xFFD6E4FF)
    val textMain = if (uiState.isNightMode) NightInkLight else InkDark

    val modules = listOf(
        ModuleMenuCardSpec(
            screen = AppScreen.SPOKEN_ENGLISH,
            title = "Spoken English",
            hindiSubtitle = "अंग्रेज़ी बोलना सीखें",
            classHint = "5 Daily Categories",
            art = ArtType.RAINBOW,
            topColor = Color(0xFFFF8A3D),
            bottomColor = SunnyOrange,
            lipColor = SunnyOrangeDark
        ),
        ModuleMenuCardSpec(
            screen = AppScreen.RHYMES,
            title = "Rhymes Theater",
            hindiSubtitle = "10 एनिमेटेड कविताएँ",
            classHint = "5 EN + 5 HI Karaoke",
            art = ArtType.SCHOOL_BUS,
            topColor = Color(0xFFFF6BA9),
            bottomColor = BerryPink,
            lipColor = BerryPinkDark
        ),
        ModuleMenuCardSpec(
            screen = AppScreen.PHONICS,
            title = "Phonics & Grammar",
            hindiSubtitle = "A–Z, CVC और व्याकरण",
            classHint = when (uiState.selectedClass) {
                StudentClass.NURSERY -> "A–Z Sound Cards"
                StudentClass.LKG -> "Aa–Zz & CVC Builder"
                StudentClass.UKG -> "Vowels, A/An, Opposites"
            },
            art = ArtType.APPLE,
            topColor = Color(0xFF42C6FF),
            bottomColor = SkyBlue,
            lipColor = SkyBlueDark
        ),
        ModuleMenuCardSpec(
            screen = AppScreen.HINDI,
            title = "हिन्दी पाठशाला",
            hindiSubtitle = "वर्णमाला व मात्राएँ",
            classHint = when (uiState.selectedClass) {
                StudentClass.UKG -> "शब्द और आ–ऊ मात्रा"
                else -> "स्वर (अ–अः) व व्यंजन"
            },
            art = ArtType.LOTUS,
            topColor = Color(0xFF9B6BFF),
            bottomColor = RoyalPurple,
            lipColor = RoyalPurpleDark
        ),
        ModuleMenuCardSpec(
            screen = AppScreen.MATHS,
            title = "Smart Maths",
            hindiSubtitle = "गिनती, रंग और पहाड़े",
            classHint = when (uiState.selectedClass) {
                StudentClass.NURSERY -> "1–20 Pop + Shapes"
                StudentClass.LKG -> "1–50 & Big/Small"
                StudentClass.UKG -> "1–100, Tables 2–5, +/−"
            },
            art = ArtType.ROCKET,
            topColor = Color(0xFF48DC6B),
            bottomColor = MeadowGreen,
            lipColor = MeadowGreenDark
        ),
        ModuleMenuCardSpec(
            screen = AppScreen.GK_AND_SLATE,
            title = "GK & Neon Slate",
            hindiSubtitle = "सामान्य ज्ञान व स्लेट",
            classHint = "7 Topics + Magic Slate",
            art = ArtType.LION,
            topColor = Color(0xFF26D7C2),
            bottomColor = TurquoiseTeal,
            lipColor = TurquoiseTealDark
        )
    )

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Top Instant Class Switcher: Nursery (3–4 yrs) / LKG (4–5 yrs) / UKG (5–6 yrs)
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                StudentClass.entries.forEach { sClass ->
                    val selected = uiState.selectedClass == sClass
                    ClayButton(
                        onClick = { viewModel.selectClass(sClass) },
                        modifier = Modifier.weight(1f),
                        topColor = if (selected) MangoYellow else cardBg,
                        bottomColor = if (selected) Color(0xFFFFB300) else cardBg,
                        lipColor = if (selected) MangoYellowDark else cardLip,
                        cornerRadius = 18.dp,
                        lipThickness = 5.dp,
                        contentPadding = PaddingValues(vertical = 8.dp, horizontal = 4.dp),
                        testTag = "class_switch_${sClass.name.lowercase()}"
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = sClass.label,
                                style = MaterialTheme.typography.titleMedium,
                                color = if (selected) InkDark else textMain
                            )
                            Text(
                                text = sClass.ageRange,
                                style = MaterialTheme.typography.labelMedium,
                                color = if (selected) Color(0xFF5D4037) else if (uiState.isNightMode) Color(0xFFB8C4E8) else Color(0xFF6B7280),
                                fontSize = 11.sp
                            )
                        }
                    }
                }
            }
        }

        // 6 Complete Animated Module Cards (2-Column Claymorphism Grid)
        items(modules.chunked(2).size) { rowIdx ->
            val pair = modules.chunked(2)[rowIdx]
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                pair.forEachIndexed { colIdx, mod ->
                    ClayCard(
                        modifier = Modifier.weight(1f),
                        topColor = mod.topColor,
                        bottomColor = mod.bottomColor,
                        lipColor = mod.lipColor,
                        cornerRadius = 26.dp,
                        lipThickness = 8.dp,
                        contentPadding = PaddingValues(12.dp),
                        testTag = "module_card_${mod.screen.route}",
                        onClick = {
                            viewModel.sound.playXylophoneClick(rowIdx * 2 + colIdx)
                            viewModel.speakBilingual(
                                hindi = "आओ चलें ${mod.hindiSubtitle} में!",
                                english = "Let's explore ${mod.title}!"
                            )
                            onNavigate(mod.screen)
                        }
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(78.dp)
                                    .clip(RoundedCornerShape(22.dp))
                                    .background(Color.White.copy(alpha = 0.24f)),
                                contentAlignment = Alignment.Center
                            ) {
                                VectorArtIllustration(
                                    art = mod.art,
                                    size = 66.dp,
                                    isActive = true
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = mod.title,
                                fontFamily = if (mod.screen == AppScreen.HINDI) HindiFontFamily else MaterialTheme.typography.titleLarge.fontFamily,
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 17.sp,
                                color = Color.White,
                                textAlign = TextAlign.Center,
                                maxLines = 1
                            )
                            Text(
                                text = mod.hindiSubtitle,
                                fontFamily = HindiFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp,
                                color = Color.White.copy(alpha = 0.92f),
                                textAlign = TextAlign.Center,
                                maxLines = 1
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(50))
                                    .background(Color.Black.copy(alpha = 0.18f))
                                    .padding(horizontal = 8.dp, vertical = 3.dp)
                            ) {
                                Text(
                                    text = mod.classHint,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MangoYellow,
                                    fontSize = 10.sp,
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }
            }
        }

        // Daily Tuition Test & 3D Sticker Book Action Row
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                ClayCard(
                    modifier = Modifier.weight(1f),
                    topColor = CoralRed,
                    bottomColor = Color(0xFFD50000),
                    lipColor = CoralRedDark,
                    cornerRadius = 22.dp,
                    lipThickness = 7.dp,
                    testTag = "home_daily_quiz_card",
                    onClick = {
                        viewModel.sound.playSuccessChime()
                        onNavigate(AppScreen.DAILY_QUIZ)
                    }
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.Quiz, contentDescription = null, tint = MangoYellow, modifier = Modifier.size(30.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text("Daily Test", style = MaterialTheme.typography.titleMedium, color = Color.White)
                            Text("Win Stars!", style = MaterialTheme.typography.labelMedium, color = MangoYellow)
                        }
                    }
                }
                ClayCard(
                    modifier = Modifier.weight(1f),
                    topColor = MangoYellow,
                    bottomColor = Color(0xFFFFA000),
                    lipColor = MangoYellowDark,
                    cornerRadius = 22.dp,
                    lipThickness = 7.dp,
                    testTag = "home_sticker_book_card",
                    onClick = {
                        viewModel.sound.playPop()
                        viewModel.speakBilingual("देखो आपकी 3D स्टिकर बुक!", "Open your 3D Sticker Album!")
                        onNavigate(AppScreen.STICKER_BOOK)
                    }
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.EmojiEvents, contentDescription = null, tint = RoyalPurple, modifier = Modifier.size(30.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text("Sticker Book", style = MaterialTheme.typography.titleMedium, color = InkDark)
                            Text("${uiState.unlockedStickerIds.size}/12 Open", style = MaterialTheme.typography.labelMedium, color = RoyalPurple)
                        }
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(20.dp)) }
    }
}
