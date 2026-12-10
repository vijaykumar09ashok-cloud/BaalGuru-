package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.model.AppScreen
import com.example.ui.components.AnimatedWorldBackground
import com.example.ui.components.CelebrationOverlay
import com.example.ui.components.ChintuSirBanner
import com.example.ui.screens.DailyQuizScreen
import com.example.ui.screens.GkAndNeonSlateScreen
import com.example.ui.screens.HindiPathshalaScreen
import com.example.ui.screens.HomeDashboardScreen
import com.example.ui.screens.MathsPlaygroundScreen
import com.example.ui.screens.PhonicsLabScreen
import com.example.ui.screens.RhymesTheaterScreen
import com.example.ui.screens.SpokenEnglishScreen
import com.example.ui.screens.StickerBookScreen
import com.example.ui.theme.BaalGuruTheme
import com.example.ui.theme.InkDark
import com.example.ui.theme.MangoYellow
import com.example.ui.theme.NightCardSurface
import com.example.ui.theme.RoyalPurple
import com.example.ui.theme.SoftWhite
import com.example.ui.theme.SunnyOrange
import com.example.ui.theme.SunnyOrangeDark
import com.example.viewmodel.BaalGuruViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: BaalGuruViewModel = viewModel()
            BaalGuruAppRoot(viewModel = viewModel)
        }
    }
}

@Composable
fun BaalGuruAppRoot(viewModel: BaalGuruViewModel) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: AppScreen.HOME.route

    LaunchedEffect(Unit) {
        viewModel.greetOnLaunch()
    }

    BaalGuruTheme(isNightMode = uiState.isNightMode) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Full-screen animated Day/Night vector world background!
            AnimatedWorldBackground(isNightMode = uiState.isNightMode)

            Scaffold(
                containerColor = Color.Transparent,
                contentWindowInsets = WindowInsets(0, 0, 0, 0)
            ) { innerPadding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .statusBarsPadding()
                        .navigationBarsPadding(),
                    contentAlignment = Alignment.TopCenter
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .widthIn(max = 760.dp)
                    ) {
                        // Top App Bar: Back / Title, Stars Counter, Sticker Book, Day/Night Toggle
                        TopBaalGuruHeader(
                            currentRoute = currentRoute,
                            stars = uiState.stars,
                            isNightMode = uiState.isNightMode,
                            onBack = {
                                viewModel.stopSpeechAndAnimations()
                                viewModel.sound.playPop()
                                navController.popBackStack()
                            },
                            onOpenStickers = {
                                if (currentRoute != AppScreen.STICKER_BOOK.route) {
                                    viewModel.sound.playPop()
                                    navController.navigate(AppScreen.STICKER_BOOK.route) {
                                        launchSingleTop = true
                                    }
                                }
                            },
                            onToggleDayNight = { viewModel.toggleNightMode() }
                        )

                        // Expressive Animated Talking Teacher "Chintu Sir" at the top of learning screens
                        ChintuSirBanner(
                            mood = uiState.chintuMood,
                            isSpeaking = uiState.isSpeaking,
                            lipPulse = uiState.lipPulse,
                            hindiText = uiState.chintuHindiText,
                            englishText = uiState.chintuEnglishText,
                            isCartoonVoice = uiState.isCartoonVoice,
                            isNightMode = uiState.isNightMode,
                            onToggleVoice = { viewModel.toggleVoiceMode() },
                            onReplayClick = { viewModel.replayChintu() }
                        )

                        // Type-safe Route Navigation across all 6 Modules + Daily Quiz + Sticker Book
                        NavHost(
                            navController = navController,
                            startDestination = AppScreen.HOME.route,
                            modifier = Modifier.weight(1f)
                        ) {
                            composable(AppScreen.HOME.route) {
                                HomeDashboardScreen(
                                    uiState = uiState,
                                    viewModel = viewModel,
                                    onNavigate = { target ->
                                        navController.navigate(target.route) {
                                            launchSingleTop = true
                                        }
                                    }
                                )
                            }
                            composable(AppScreen.SPOKEN_ENGLISH.route) {
                                SpokenEnglishScreen(uiState = uiState, viewModel = viewModel)
                            }
                            composable(AppScreen.RHYMES.route) {
                                RhymesTheaterScreen(uiState = uiState, viewModel = viewModel)
                            }
                            composable(AppScreen.PHONICS.route) {
                                PhonicsLabScreen(uiState = uiState, viewModel = viewModel)
                            }
                            composable(AppScreen.HINDI.route) {
                                HindiPathshalaScreen(uiState = uiState, viewModel = viewModel)
                            }
                            composable(AppScreen.MATHS.route) {
                                MathsPlaygroundScreen(uiState = uiState, viewModel = viewModel)
                            }
                            composable(AppScreen.GK_AND_SLATE.route) {
                                GkAndNeonSlateScreen(uiState = uiState, viewModel = viewModel)
                            }
                            composable(AppScreen.DAILY_QUIZ.route) {
                                DailyQuizScreen(
                                    uiState = uiState,
                                    viewModel = viewModel,
                                    onOpenStickerBook = {
                                        navController.navigate(AppScreen.STICKER_BOOK.route) {
                                            launchSingleTop = true
                                        }
                                    }
                                )
                            }
                            composable(AppScreen.STICKER_BOOK.route) {
                                StickerBookScreen(uiState = uiState, viewModel = viewModel)
                            }
                        }
                    }
                }
            }

            // Full-Screen Celebration Particle Burst (Stars, Balloons, Confetti)
            CelebrationOverlay(
                triggerId = uiState.celebrationId,
                onFinished = { viewModel.clearCelebration() }
            )
        }
    }
}

@Composable
private fun TopBaalGuruHeader(
    currentRoute: String,
    stars: Int,
    isNightMode: Boolean,
    onBack: () -> Unit,
    onOpenStickers: () -> Unit,
    onToggleDayNight: () -> Unit
) {
    val isHome = currentRoute == AppScreen.HOME.route
    val headerTitle = when (currentRoute) {
        AppScreen.SPOKEN_ENGLISH.route -> "Spoken English Studio"
        AppScreen.RHYMES.route -> "Rhymes Theater"
        AppScreen.PHONICS.route -> "Phonics & Grammar"
        AppScreen.HINDI.route -> "हिन्दी पाठशाला"
        AppScreen.MATHS.route -> "Smart Maths"
        AppScreen.GK_AND_SLATE.route -> "GK & Neon Slate"
        AppScreen.DAILY_QUIZ.route -> "Daily Tuition Test"
        AppScreen.STICKER_BOOK.route -> "3D Sticker Book"
        else -> "BaalGuru Smart Kids"
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f)
        ) {
            if (!isHome) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(SunnyOrange)
                        .border(2.5.dp, Color.White, CircleShape)
                        .clickable(onClick = onBack)
                        .testTag("top_back_button"),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = stringResource(R.string.nav_back),
                        tint = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
            }

            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(if (isNightMode) NightCardSurface.copy(alpha = 0.85f) else SoftWhite.copy(alpha = 0.90f))
                    .border(2.dp, if (isNightMode) MangoYellow else SunnyOrange, RoundedCornerShape(50))
                    .padding(horizontal = 14.dp, vertical = 7.dp)
            ) {
                Text(
                    text = headerTitle,
                    style = MaterialTheme.typography.titleMedium,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = if (isNightMode) MangoYellow else RoyalPurple,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        Spacer(modifier = Modifier.width(6.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Star Counter & Sticker Book Shortcut
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(MangoYellow)
                    .border(2.dp, SunnyOrangeDark, RoundedCornerShape(50))
                    .clickable(onClick = onOpenStickers)
                    .testTag("header_stars_badge")
                    .padding(horizontal = 10.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Filled.Star,
                    contentDescription = stringResource(R.string.open_stickers),
                    tint = SunnyOrangeDark,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(3.dp))
                Text(
                    text = "$stars",
                    style = MaterialTheme.typography.titleMedium,
                    color = InkDark
                )
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                    imageVector = Icons.Filled.EmojiEvents,
                    contentDescription = null,
                    tint = RoyalPurple,
                    modifier = Modifier.size(16.dp)
                )
            }

            // Day / Night Sky Toggle Button (48dp touch target!)
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(if (isNightMode) RoyalPurple else SunnyOrange)
                    .border(2.5.dp, Color.White, CircleShape)
                    .clickable(onClick = onToggleDayNight)
                    .testTag("day_night_toggle_button"),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (isNightMode) Icons.Filled.LightMode else Icons.Filled.DarkMode,
                    contentDescription = stringResource(R.string.toggle_day_night),
                    tint = MangoYellow,
                    modifier = Modifier.size(24.dp)
                )
            }
        }
    }
}
