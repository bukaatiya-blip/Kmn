package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.AppScreen
import com.example.ui.GameViewModel
import com.example.ui.components.PitchAmbientBox
import com.example.ui.screens.AchievementsScreen
import com.example.ui.screens.EncyclopediaScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.screens.ResultScreen
import com.example.ui.theme.ChampionshipGold
import com.example.ui.theme.ChampionshipGoldSoft
import com.example.ui.theme.GuessPlayerTheme
import com.example.ui.theme.PitchAbyss
import com.example.ui.theme.PitchSurface

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(PitchAbyss.toArgb()),
            navigationBarStyle = SystemBarStyle.dark(PitchSurface.toArgb())
        )
        setContent {
            GuessPlayerTheme {
                GuessPlayerApp()
            }
        }
    }
}

private data class NavTab(
    val screen: AppScreen,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private val bottomNavTabs = listOf(
    NavTab(AppScreen.HOME, R.string.nav_home, Icons.Filled.Home, Icons.Outlined.Home, "nav_home"),
    NavTab(
        AppScreen.ENCYCLOPEDIA,
        R.string.nav_encyclopedia,
        Icons.Filled.AutoAwesome,
        Icons.Outlined.AutoAwesome,
        "nav_encyclopedia"
    ),
    NavTab(
        AppScreen.ACHIEVEMENTS,
        R.string.nav_achievements,
        Icons.Filled.EmojiEvents,
        Icons.Outlined.EmojiEvents,
        "nav_achievements"
    )
)

@Composable
fun GuessPlayerApp(
    viewModel: GameViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val haptics = LocalHapticFeedback.current
    val showBottomBar = uiState.currentScreen in listOf(
        AppScreen.HOME,
        AppScreen.ENCYCLOPEDIA,
        AppScreen.ACHIEVEMENTS
    )

    // Back navigation from secondary tabs back to HOME
    if (uiState.currentScreen == AppScreen.ENCYCLOPEDIA || uiState.currentScreen == AppScreen.ACHIEVEMENTS) {
        BackHandler {
            viewModel.navigateTo(AppScreen.HOME)
        }
    }

    Scaffold(
        containerColor = PitchAbyss,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(
                    containerColor = PitchSurface,
                    tonalElevation = 4.dp,
                    windowInsets = WindowInsets.navigationBars
                ) {
                    bottomNavTabs.forEach { tab ->
                        val selected = uiState.currentScreen == tab.screen
                        NavigationBarItem(
                            selected = selected,
                            onClick = { viewModel.navigateTo(tab.screen) },
                            modifier = Modifier.testTag(tab.testTag),
                            icon = {
                                Icon(
                                    imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                    contentDescription = stringResource(tab.labelRes)
                                )
                            },
                            label = {
                                Text(
                                    text = stringResource(tab.labelRes),
                                    style = MaterialTheme.typography.labelMedium
                                )
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = ChampionshipGold,
                                selectedTextColor = ChampionshipGold,
                                indicatorColor = ChampionshipGoldSoft,
                                unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        PitchAmbientBox(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = innerPadding.calculateBottomPadding())
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize(),
                contentAlignment = Alignment.TopCenter
            ) {
                Crossfade(
                    targetState = uiState.currentScreen,
                    label = "screen_crossfade",
                    modifier = Modifier.widthIn(max = 640.dp).fillMaxSize()
                ) { screen ->
                    when (screen) {
                        AppScreen.HOME -> HomeScreen(
                            uiState = uiState,
                            onSelectCategory = viewModel::selectHomeCategory,
                            onStartGame = { mode ->
                                if (uiState.stats.soundEnabled) {
                                    haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                }
                                viewModel.startGame(mode)
                            },
                            onOpenEncyclopedia = { viewModel.navigateTo(AppScreen.ENCYCLOPEDIA) }
                        )

                        AppScreen.QUIZ -> QuizScreen(
                            uiState = uiState,
                            onSelectChoice = { option ->
                                if (uiState.stats.soundEnabled) {
                                    haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                                }
                                viewModel.submitChoice(option)
                            },
                            onTypedGuessChange = viewModel::updateTypedGuess,
                            onSubmitTypedGuess = {
                                if (uiState.stats.soundEnabled) {
                                    haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                                }
                                viewModel.submitTypedGuess()
                            },
                            onSkip = viewModel::skipCurrentQuestion,
                            onNext = viewModel::nextQuestion,
                            onUseFiftyFifty = viewModel::useFiftyFifty,
                            onRevealHint = viewModel::revealNextHint,
                            onRevealShirtNumber = viewModel::revealShirtNumber,
                            onRevealLetterHint = viewModel::revealLetterHint,
                            onExitToHome = { viewModel.navigateTo(AppScreen.HOME) }
                        )

                        AppScreen.RESULT -> ResultScreen(
                            uiState = uiState,
                            onPlayAgain = { viewModel.startGame(uiState.activeMode, uiState.selectedCategory) },
                            onBackHome = { viewModel.navigateTo(AppScreen.HOME) }
                        )

                        AppScreen.ENCYCLOPEDIA -> EncyclopediaScreen(
                            uiState = uiState,
                            onQueryChange = viewModel::updateEncyclopediaQuery,
                            onSelectCategory = viewModel::selectEncyclopediaCategory,
                            onPlayerClick = viewModel::openPlayerDetail,
                            onDismissDetail = viewModel::closePlayerDetail
                        )

                        AppScreen.ACHIEVEMENTS -> AchievementsScreen(
                            uiState = uiState,
                            onToggleSound = viewModel::toggleSound,
                            onResetProgress = viewModel::resetProgress
                        )
                    }
                }
            }
        }
    }
}
