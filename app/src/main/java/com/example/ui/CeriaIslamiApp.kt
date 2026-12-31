package com.example.ui

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Assessment
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.SportsEsports
import androidx.compose.material.icons.rounded.Assessment
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.audio.AudioCatalog
import com.example.data.content.GamesAndAwardsData
import com.example.data.model.LearningModulesCatalog
import com.example.ui.components.AudioVolumeDialog
import com.example.ui.components.GlobalAudioControlBar
import com.example.ui.components.ParentPinDialog
import com.example.ui.navigation.Routes
import com.example.ui.screens.AkhlakScreen
import com.example.ui.screens.AlphabetScreen
import com.example.ui.screens.ColorsShapesScreen
import com.example.ui.screens.CountingScreen
import com.example.ui.screens.DailyPrayersScreen
import com.example.ui.screens.EnglishScreen
import com.example.ui.screens.GamePlayScreen
import com.example.ui.screens.GamesHubScreen
import com.example.ui.screens.HijaiyahScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.IslamicBasicsScreen
import com.example.ui.screens.NumbersScreen
import com.example.ui.screens.ParentDashboardScreen
import com.example.ui.screens.ProfileAwardsScreen
import com.example.ui.screens.ReportScreen
import com.example.ui.screens.WuduSalatScreen
import com.example.ui.theme.SageContainer
import com.example.ui.theme.SageDark
import com.example.ui.viewmodel.CeriaViewModel

private data class BottomNavDestination(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String,
)

private val primaryDestinations = listOf(
    BottomNavDestination(Routes.HOME, "Beranda", Icons.Rounded.Home, Icons.Outlined.Home, "nav_home"),
    BottomNavDestination(Routes.HIJAIYAH, "Hijaiyah", Icons.Rounded.MenuBook, Icons.Outlined.MenuBook, "nav_hijaiyah"),
    BottomNavDestination(Routes.GAMES_HUB, "Game", Icons.Rounded.SportsEsports, Icons.Outlined.SportsEsports, "nav_games"),
    BottomNavDestination(Routes.REPORT, "Rapor", Icons.Rounded.Assessment, Icons.Outlined.Assessment, "nav_report"),
)

@Composable
fun CeriaIslamiApp(
    viewModel: CeriaViewModel = viewModel(),
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    val childProfile by viewModel.childProfile.collectAsStateWithLifecycle()
    val progressMap by viewModel.progressMap.collectAsStateWithLifecycle()
    val itemMasteryList by viewModel.itemMasteryList.collectAsStateWithLifecycle()
    val itemMasteryMap by viewModel.itemMasteryMap.collectAsStateWithLifecycle()
    val gameScoresMap by viewModel.gameScoresMap.collectAsStateWithLifecycle()
    val recentLogs by viewModel.recentLogs.collectAsStateWithLifecycle()
    val audioUiState by viewModel.audioUiState.collectAsStateWithLifecycle()
    val audioStatus by viewModel.audioStatus.collectAsStateWithLifecycle()
    val isSpeaking by viewModel.isSpeaking.collectAsStateWithLifecycle()
    val isSalmaGreetingPlaying by viewModel.isSalmaGreetingPlaying.collectAsStateWithLifecycle()
    val selectedTab by viewModel.selectedTab.collectAsStateWithLifecycle()
    val selectedIndex by viewModel.selectedLetterIndex.collectAsStateWithLifecycle()
    val selectedHarakat by viewModel.selectedHarakat.collectAsStateWithLifecycle()
    val quizState by viewModel.quizState.collectAsStateWithLifecycle()

    val masteredHijaiyah = progressMap.values.count { it.isMastered }
    var showParentPinGate by remember { mutableStateOf(false) }
    var showVolumeDialog by remember { mutableStateOf(false) }
    var pinError by remember { mutableStateOf<String?>(null) }

    fun navigateTopLevel(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    fun requestParentDashboard() {
        pinError = null
        showParentPinGate = true
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavRail = maxWidth >= 840.dp

        Scaffold(
            containerColor = MaterialTheme.colorScheme.background,
            contentWindowInsets = WindowInsets.safeDrawing,
            bottomBar = {
                if (!useNavRail) {
                    Column {
                        GlobalAudioControlBar(
                            audioState = audioUiState,
                            onTogglePlayPause = viewModel::toggleAudioPlayPause,
                            onReplay = viewModel::replayAudio,
                            onStop = viewModel::stopAudio,
                            onVolumeChange = viewModel::setAudioVolume,
                            onToggleMute = viewModel::toggleAudioMute,
                        )
                        NavigationBar(
                            containerColor = MaterialTheme.colorScheme.surface,
                            tonalElevation = 3.dp,
                            windowInsets = WindowInsets.navigationBars,
                        ) {
                            primaryDestinations.forEach { dest ->
                                val selected = currentRoute == dest.route
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { navigateTopLevel(dest.route) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                            contentDescription = dest.label,
                                        )
                                    },
                                    label = { Text(dest.label, style = MaterialTheme.typography.labelMedium) },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = SageDark,
                                        selectedTextColor = SageDark,
                                        indicatorColor = SageContainer,
                                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    ),
                                    modifier = Modifier.testTag(dest.testTag),
                                )
                            }
                        }
                    }
                }
            },
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
            ) {
                if (useNavRail) {
                    NavigationRail(containerColor = MaterialTheme.colorScheme.surface) {
                        primaryDestinations.forEach { dest ->
                            val selected = currentRoute == dest.route
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateTopLevel(dest.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = dest.label,
                                    )
                                },
                                label = { Text(dest.label, style = MaterialTheme.typography.labelSmall) },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = SageDark,
                                    selectedTextColor = SageDark,
                                    indicatorColor = SageContainer,
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                ),
                                modifier = Modifier.testTag(dest.testTag),
                            )
                        }
                    }
                }

                Column(modifier = Modifier.weight(1f)) {
                    NavHost(
                        navController = navController,
                        startDestination = Routes.HOME,
                        modifier = Modifier.weight(1f),
                    ) {
                    composable(Routes.HOME) {
                        HomeScreen(
                            childProfile = childProfile,
                            masteredCount = masteredHijaiyah,
                            itemMasteryList = itemMasteryList,
                            gameScoresMap = gameScoresMap,
                            onSelectAvatar = viewModel::selectAvatar,
                            onStartHijaiyah = { navigateTopLevel(Routes.HIJAIYAH) },
                            onOpenProfile = { navController.navigate(Routes.PROFILE) },
                            onOpenParentArea = { requestParentDashboard() },
                            onSpeakGreeting = { _, _ -> viewModel.toggleSalmaGreeting() },
                            isSalmaGreetingPlaying = isSalmaGreetingPlaying,
                            onReplayGreeting = viewModel::playSalmaGreeting,
                            isAudioMuted = audioUiState.isMuted || audioUiState.volume == 0f,
                            onOpenVolumeSettings = { showVolumeDialog = true },
                            onOpenModule = { module ->
                                when (module.id) {
                                    LearningModulesCatalog.ID_HIJAIYAH -> navigateTopLevel(Routes.HIJAIYAH)
                                    LearningModulesCatalog.ID_ALPHABET -> navController.navigate(Routes.ALPHABET)
                                    LearningModulesCatalog.ID_ANGKA -> navController.navigate(Routes.ANGKA)
                                    LearningModulesCatalog.ID_BERHITUNG -> navController.navigate(Routes.BERHITUNG)
                                    LearningModulesCatalog.ID_WARNA_BENTUK -> navController.navigate(Routes.WARNA_BENTUK)
                                    LearningModulesCatalog.ID_PENDIDIKAN_ISLAM -> navController.navigate(Routes.PENDIDIKAN_ISLAM)
                                    LearningModulesCatalog.ID_DOA_HARIAN -> navController.navigate(Routes.DOA_HARIAN)
                                    LearningModulesCatalog.ID_WUDU_SALAT -> navController.navigate(Routes.WUDU_SALAT)
                                    LearningModulesCatalog.ID_AKHLAK -> navController.navigate(Routes.AKHLAK)
                                    LearningModulesCatalog.ID_ENGLISH -> navController.navigate(Routes.ENGLISH)
                                    LearningModulesCatalog.ID_GAME -> navigateTopLevel(Routes.GAMES_HUB)
                                    LearningModulesCatalog.ID_RAPOR -> navigateTopLevel(Routes.REPORT)
                                }
                            },
                        )
                    }

                    composable(Routes.HIJAIYAH) {
                        LaunchedEffect(Unit) {
                            viewModel.playHijaiyahGuideIfAvailable()
                        }
                        HijaiyahScreen(
                            selectedTab = selectedTab,
                            selectedIndex = selectedIndex,
                            selectedHarakat = selectedHarakat,
                            progressMap = progressMap,
                            childProfile = childProfile,
                            audioStatus = audioStatus,
                            isSpeaking = isSpeaking,
                            quizState = quizState,
                            onBack = { if (!navController.popBackStack()) navigateTopLevel(Routes.HOME) },
                            onSelectTab = viewModel::selectTab,
                            onSelectLetter = { idx -> viewModel.selectLetter(idx, speak = true) },
                            onPreviousLetter = viewModel::selectPreviousLetter,
                            onNextLetter = viewModel::selectNextLetter,
                            onSelectHarakat = { h -> viewModel.selectHarakat(h, speak = true) },
                            onPlayCurrentAudio = viewModel::playCurrentLetterAudio,
                            onPlayExampleAudio = { letter -> viewModel.speakPreviewText(letter.exampleArabic, preferArabic = true) },
                            onToggleMastered = viewModel::toggleMastered,
                            onQuizReplay = viewModel::speakQuizPrompt,
                            onQuizSelectOption = viewModel::submitQuizAnswer,
                            onQuizNext = viewModel::nextQuizQuestion,
                            onQuizToggleHint = viewModel::toggleQuizHint,
                        )
                    }

                    composable(Routes.ALPHABET) {
                        AlphabetScreen(
                            stars = childProfile.totalQuizStars,
                            isSpeaking = isSpeaking,
                            itemMasteryMap = itemMasteryMap,
                            onBack = { navController.popBackStack() },
                            onListen = { id, text, lang -> viewModel.recordItemListen("alphabet", id, text, lang) },
                            onToggleMastered = { id, label -> viewModel.toggleItemMastered("alphabet", id, label) },
                        )
                    }

                    composable(Routes.ANGKA) {
                        NumbersScreen(
                            stars = childProfile.totalQuizStars,
                            isSpeaking = isSpeaking,
                            itemMasteryMap = itemMasteryMap,
                            onBack = { navController.popBackStack() },
                            onListen = { id, text, lang -> viewModel.recordItemListen("angka", id, text, lang) },
                            onToggleMastered = { id, label -> viewModel.toggleItemMastered("angka", id, label) },
                        )
                    }

                    composable(Routes.BERHITUNG) {
                        CountingScreen(
                            stars = childProfile.totalQuizStars,
                            itemMasteryMap = itemMasteryMap,
                            onBack = { navController.popBackStack() },
                            onSpeak = viewModel::speakWithLang,
                            onMarkSolved = { id, label ->
                                if (itemMasteryMap["berhitung:$id"]?.isMastered != true) {
                                    viewModel.toggleItemMastered("berhitung", id, label)
                                }
                            },
                        )
                    }

                    composable(Routes.WARNA_BENTUK) {
                        ColorsShapesScreen(
                            stars = childProfile.totalQuizStars,
                            itemMasteryMap = itemMasteryMap,
                            onBack = { navController.popBackStack() },
                            onListen = { id, text, lang -> viewModel.recordItemListen("warna_bentuk", id, text, lang) },
                            onToggleMastered = { id, label -> viewModel.toggleItemMastered("warna_bentuk", id, label) },
                        )
                    }

                    composable(Routes.PENDIDIKAN_ISLAM) {
                        IslamicBasicsScreen(
                            stars = childProfile.totalQuizStars,
                            itemMasteryMap = itemMasteryMap,
                            onBack = { navController.popBackStack() },
                            onListen = { id, text, lang -> viewModel.recordItemListen("pendidikan_islam", id, text, lang) },
                            onToggleMastered = { id, label -> viewModel.toggleItemMastered("pendidikan_islam", id, label) },
                        )
                    }

                    composable(Routes.DOA_HARIAN) {
                        DailyPrayersScreen(
                            stars = childProfile.totalQuizStars,
                            itemMasteryMap = itemMasteryMap,
                            onBack = { navController.popBackStack() },
                            onListen = { id, text, lang -> viewModel.recordItemListen("doa_harian", id, text, lang) },
                            onToggleMastered = { id, label -> viewModel.toggleItemMastered("doa_harian", id, label) },
                        )
                    }

                    composable(Routes.WUDU_SALAT) {
                        WuduSalatScreen(
                            stars = childProfile.totalQuizStars,
                            itemMasteryMap = itemMasteryMap,
                            onBack = { navController.popBackStack() },
                            onListen = { id, text, lang -> viewModel.recordItemListen("wudu_salat", id, text, lang) },
                            onToggleMastered = { id, label -> viewModel.toggleItemMastered("wudu_salat", id, label) },
                        )
                    }

                    composable(Routes.AKHLAK) {
                        AkhlakScreen(
                            stars = childProfile.totalQuizStars,
                            itemMasteryMap = itemMasteryMap,
                            onBack = { navController.popBackStack() },
                            onSpeak = viewModel::speakWithLang,
                            onMarkMastered = { id, label -> viewModel.toggleItemMastered("akhlak_islami", id, label) },
                        )
                    }

                    composable(Routes.ENGLISH) {
                        EnglishScreen(
                            stars = childProfile.totalQuizStars,
                            itemMasteryMap = itemMasteryMap,
                            onBack = { navController.popBackStack() },
                            onListen = { id, text, lang -> viewModel.recordItemListen("bahasa_inggris", id, text, lang) },
                            onToggleMastered = { id, label -> viewModel.toggleItemMastered("bahasa_inggris", id, label) },
                        )
                    }

                    composable(Routes.GAMES_HUB) {
                        GamesHubScreen(
                            stars = childProfile.totalQuizStars,
                            gameScoresMap = gameScoresMap,
                            onBack = { if (!navController.popBackStack()) navigateTopLevel(Routes.HOME) },
                            onOpenGame = { game -> navController.navigate(Routes.gamePlay(game.id)) },
                            onSpeakGuide = {
                                viewModel.playModuleGuide(
                                    moduleId = "game",
                                    label = "Panduan Game Edukasi",
                                    guideAssetKey = AudioCatalog.GUIDE_GAMES,
                                    text = "Ayo pilih 1 dari 11 permainan edukasi seru untuk mengumpulkan bintang kebaikan!",
                                )
                            },
                        )
                    }

                    composable(
                        route = Routes.GAME_PLAY,
                        arguments = listOf(navArgument(Routes.GAME_ARG) { type = NavType.StringType }),
                    ) { entry ->
                        val gameId = entry.arguments?.getString(Routes.GAME_ARG).orEmpty()
                        val game = GamesAndAwardsData.findGame(gameId) ?: GamesAndAwardsData.games.first()
                        LaunchedEffect(game.id) {
                            viewModel.playGameIntroIfAvailable(game.id, game.title)
                        }
                        GamePlayScreen(
                            game = game,
                            stars = childProfile.totalQuizStars,
                            onBack = { navController.popBackStack() },
                            onSpeak = { text, lang -> viewModel.playGameAudio(text, lang) },
                            onRecordResult = viewModel::recordGameResult,
                        )
                    }

                    composable(Routes.REPORT) {
                        ReportScreen(
                            childProfile = childProfile,
                            progressMap = progressMap,
                            itemMasteryList = itemMasteryList,
                            gameScoresMap = gameScoresMap,
                            onBack = { if (!navController.popBackStack()) navigateTopLevel(Routes.HOME) },
                            onOpenProfileAwards = { navController.navigate(Routes.PROFILE) },
                            onOpenParentDashboard = { requestParentDashboard() },
                            onGoToHijaiyah = { navigateTopLevel(Routes.HIJAIYAH) },
                            isSummaryPlaying = audioUiState.isPlaying && audioUiState.activeModuleId == "rapor",
                            onSpeakSummary = viewModel::playReportSummary,
                        )
                    }

                    composable(Routes.PROFILE) {
                        ProfileAwardsScreen(
                            childProfile = childProfile,
                            hijaiyahMastered = masteredHijaiyah,
                            itemMasteryList = itemMasteryList,
                            gameScoresMap = gameScoresMap,
                            onBack = { navController.popBackStack() },
                            onSelectAvatar = viewModel::selectAvatar,
                            onUpdateChildName = viewModel::updateChildName,
                            onUpdateChildAge = viewModel::updateChildAge,
                        )
                    }

                    composable(Routes.PARENT_DASHBOARD) {
                        ParentDashboardScreen(
                            childProfile = childProfile,
                            hijaiyahMastered = masteredHijaiyah,
                            itemMasteryList = itemMasteryList,
                            gameScoresMap = gameScoresMap,
                            recentLogs = recentLogs,
                            onBack = { navController.popBackStack() },
                            onUpdateDailyGoal = viewModel::updateDailyGoalMinutes,
                            onUpdatePin = viewModel::updateParentPin,
                            onResetProgress = viewModel::resetProgress,
                        )
                    }
                }
                    if (useNavRail) {
                        GlobalAudioControlBar(
                            audioState = audioUiState,
                            onTogglePlayPause = viewModel::toggleAudioPlayPause,
                            onReplay = viewModel::replayAudio,
                            onStop = viewModel::stopAudio,
                            onVolumeChange = viewModel::setAudioVolume,
                            onToggleMute = viewModel::toggleAudioMute,
                        )
                    }
                }
            }
        }
    }

    if (showVolumeDialog) {
        AudioVolumeDialog(
            audioState = audioUiState,
            onVolumeChange = viewModel::setAudioVolume,
            onToggleMute = viewModel::toggleAudioMute,
            onDismiss = { showVolumeDialog = false },
        )
    }

    if (showParentPinGate) {
        ParentPinDialog(
            title = "Area Orang Tua",
            subtitle = "Masukkan 4 digit PIN (awal: 1234)",
            errorMessage = pinError,
            onDismiss = {
                showParentPinGate = false
                pinError = null
            },
            onPinComplete = { entered ->
                viewModel.verifyParentPin(entered) { isValid ->
                    if (isValid) {
                        showParentPinGate = false
                        pinError = null
                        navController.navigate(Routes.PARENT_DASHBOARD)
                    } else {
                        pinError = "PIN salah, silakan coba lagi (awal: 1234)"
                    }
                }
            },
        )
    }
}
