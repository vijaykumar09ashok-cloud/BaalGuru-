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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.CurriculumHindiGkData
import com.example.ui.components.ClayCard
import com.example.ui.components.VectorArtIllustration
import com.example.ui.theme.BerryPink
import com.example.ui.theme.HindiFontFamily
import com.example.ui.theme.InkDark
import com.example.ui.theme.MangoYellow
import com.example.ui.theme.MangoYellowDark
import com.example.ui.theme.MeadowGreen
import com.example.ui.theme.NightCardBorder
import com.example.ui.theme.NightCardSurface
import com.example.ui.theme.NightInkLight
import com.example.ui.theme.RoyalPurple
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SoftWhite
import com.example.ui.theme.SunnyOrange
import com.example.ui.theme.SunnyOrangeDark
import com.example.viewmodel.BaalGuruUiState
import com.example.viewmodel.BaalGuruViewModel

@Composable
fun StickerBookScreen(
    uiState: BaalGuruUiState,
    viewModel: BaalGuruViewModel,
    modifier: Modifier = Modifier
) {
    val stickers = CurriculumHindiGkData.stickerCatalog
    var tappedStickerId by remember { mutableStateOf<String?>(null) }
    val cardBg = if (uiState.isNightMode) NightCardSurface else SoftWhite
    val cardLip = if (uiState.isNightMode) NightCardBorder else Color(0xFFD6E4FF)
    val textMain = if (uiState.isNightMode) NightInkLight else InkDark

    Column(modifier = modifier.fillMaxSize()) {
        // 3D Sticker Book Progress Header
        ClayCard(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 6.dp),
            topColor = RoyalPurple,
            bottomColor = Color(0xFF5E35B1),
            lipColor = Color(0xFF311B92),
            cornerRadius = 22.dp,
            lipThickness = 6.dp
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "My 3D Sticker Album",
                        style = MaterialTheme.typography.titleLarge,
                        color = Color.White
                    )
                    Text(
                        text = "Unlocked: ${uiState.unlockedStickerIds.size} / ${stickers.size} Animal & Space Stickers",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MangoYellow
                    )
                }
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(MangoYellow)
                        .padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Filled.Star, contentDescription = null, tint = SunnyOrangeDark, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("${uiState.stars}", style = MaterialTheme.typography.titleMedium, color = InkDark)
                }
            }
        }

        // Sticker Grid
        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 146.dp),
            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(stickers, key = { it.id }) { sticker ->
                val isUnlocked = sticker.id in uiState.unlockedStickerIds
                val isSpace = sticker.category == "Space"
                val active = tappedStickerId == sticker.id

                ClayCard(
                    topColor = when {
                        isUnlocked && isSpace -> Color(0xFF1E2B6B)
                        isUnlocked -> Color(0xFFFFF8E1)
                        else -> cardBg
                    },
                    bottomColor = when {
                        isUnlocked && isSpace -> Color(0xFF121A4A)
                        isUnlocked -> Color(0xFFFFECB3)
                        else -> cardBg
                    },
                    lipColor = when {
                        isUnlocked && isSpace -> Color(0xFF0A0F2E)
                        isUnlocked -> MangoYellowDark
                        else -> cardLip
                    },
                    cornerRadius = 22.dp,
                    lipThickness = 6.dp,
                    testTag = "sticker_${sticker.id}",
                    onClick = {
                        if (isUnlocked) {
                            tappedStickerId = sticker.id
                            viewModel.sound.playSuccessChime()
                            viewModel.speakBilingual(
                                hindi = "वाह! यह आपका प्यारा ${sticker.name} स्टिकर है!",
                                english = "Yay! ${sticker.name} sticker!"
                            )
                        } else {
                            viewModel.tryUnlockSticker(sticker.id, sticker.costStars, sticker.name)
                        }
                    }
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .background(if (isSpace) SkyBlue else MeadowGreen)
                                .padding(horizontal = 8.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = sticker.category.uppercase(),
                                style = MaterialTheme.typography.labelMedium,
                                color = Color.White,
                                fontSize = 10.sp
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Box(contentAlignment = Alignment.Center) {
                            VectorArtIllustration(
                                art = sticker.art,
                                size = 78.dp,
                                isActive = isUnlocked || active,
                                modifier = Modifier.alpha(if (isUnlocked) 1f else 0.30f)
                            )
                            if (!isUnlocked) {
                                Box(
                                    modifier = Modifier
                                        .size(38.dp)
                                        .clip(RoundedCornerShape(50))
                                        .background(BerryPink),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Lock,
                                        contentDescription = "Locked",
                                        tint = Color.White,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = sticker.name,
                            style = MaterialTheme.typography.titleMedium,
                            color = when {
                                isUnlocked && isSpace -> Color.White
                                isUnlocked -> InkDark
                                else -> textMain
                            },
                            textAlign = TextAlign.Center,
                            maxLines = 1
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        if (isUnlocked) {
                            Text(
                                text = "Unlocked! Tap me",
                                style = MaterialTheme.typography.labelMedium,
                                color = if (isSpace) MangoYellow else MeadowGreen
                            )
                        } else {
                            Row(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(50))
                                    .background(if (uiState.stars >= sticker.costStars) SunnyOrange else Color(0xFF90A4AE))
                                    .padding(horizontal = 10.dp, vertical = 3.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Filled.Star, contentDescription = null, tint = MangoYellow, modifier = Modifier.size(14.dp))
                                Spacer(modifier = Modifier.width(3.dp))
                                Text(
                                    text = "Unlock (${sticker.costStars})",
                                    fontFamily = HindiFontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 11.sp,
                                    color = Color.White
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
