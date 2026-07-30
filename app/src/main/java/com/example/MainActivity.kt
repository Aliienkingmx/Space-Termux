package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.GameSpaceTab
import com.example.ui.GameSpaceViewModel
import com.example.ui.components.AddGameDialog
import com.example.ui.components.GameSpaceBottomBar
import com.example.ui.components.GameSpaceTopBar
import com.example.ui.components.GameTurboOverlayModal
import com.example.ui.screens.LibraryScreen
import com.example.ui.screens.RepoGuideScreen
import com.example.ui.screens.ToolsScreen
import com.example.ui.screens.TurboEngineScreen
import com.example.ui.theme.GameSpaceTheme

class MainActivity : ComponentActivity() {

    private val viewModel: GameSpaceViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            GameSpaceTheme {
                GameSpaceApp(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun GameSpaceApp(viewModel: GameSpaceViewModel) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val games by viewModel.gamesState.collectAsStateWithLifecycle()
    val crosshair by viewModel.crosshairState.collectAsStateWithLifecycle()

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .windowInsetsPadding(WindowInsets.statusBars),
        topBar = {
            GameSpaceTopBar(
                systemStats = uiState.systemStats,
                isCleaningRam = uiState.isCleaningRam,
                onRamBoostClick = { viewModel.performRamBoost() }
            )
        },
        bottomBar = {
            GameSpaceBottomBar(
                currentTab = uiState.currentTab,
                onTabSelected = { viewModel.setTab(it) }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            AnimatedContent(
                targetState = uiState.currentTab,
                transitionSpec = { fadeIn() togetherWith fadeOut() },
                label = "tab_transition"
            ) { targetTab ->
                when (targetTab) {
                    GameSpaceTab.LIBRARY -> {
                        LibraryScreen(
                            games = games,
                            searchQuery = uiState.searchQuery,
                            lastFreedRamMb = uiState.lastFreedRamMb,
                            onSearchQueryChange = { viewModel.setSearchQuery(it) },
                            onOpenAddGameDialog = { viewModel.setShowAddGameDialog(true) },
                            onLaunchGame = { viewModel.launchGame(it) },
                            onToggleFavorite = { viewModel.toggleFavorite(it) },
                            onRemoveGame = { viewModel.removeGame(it) },
                            onSelectGame = { viewModel.selectGame(it) }
                        )
                    }

                    GameSpaceTab.TURBO_ENGINE -> {
                        TurboEngineScreen(
                            systemStats = uiState.systemStats,
                            selectedGame = uiState.selectedGame,
                            dndModeEnabled = uiState.dndModeEnabled,
                            brightnessLockEnabled = uiState.brightnessLockEnabled,
                            touchLockEnabled = uiState.touchLockEnabled,
                            overlayBarVisible = uiState.overlayBarVisible,
                            onToggleDnd = { viewModel.toggleDndMode() },
                            onToggleBrightnessLock = { viewModel.toggleBrightnessLock() },
                            onToggleTouchLock = { viewModel.toggleTouchLock() },
                            onToggleOverlayBar = { viewModel.toggleOverlayBar() },
                            onUpdateGameMode = { game, mode -> viewModel.updateGamePerformanceMode(game, mode) },
                            onUpdateFps = { game, fps -> viewModel.updateGameFps(game, fps) },
                            onUpdateTouchSensitivity = { game, sens -> viewModel.updateGameTouchSensitivity(game, sens) }
                        )
                    }

                    GameSpaceTab.TOOLS -> {
                        ToolsScreen(
                            crosshair = crosshair,
                            onSaveCrosshair = { viewModel.updateCrosshair(it) }
                        )
                    }

                    GameSpaceTab.REPO_GUIDE -> {
                        RepoGuideScreen()
                    }
                }
            }

            // Dialogs & Modals
            if (uiState.showAddGameDialog) {
                AddGameDialog(
                    installedApps = uiState.installedApps,
                    addedPackageNames = games.map { it.packageName }.toSet(),
                    onDismiss = { viewModel.setShowAddGameDialog(false) },
                    onAddCustomGame = { title, pkg, cat ->
                        viewModel.addCustomGame(title, pkg, cat)
                    },
                    onAddInstalledApp = { appInfo ->
                        viewModel.addInstalledAppToGameSpace(appInfo)
                    }
                )
            }

            if (uiState.showLaunchSimulationModal && uiState.simulatingGame != null) {
                GameTurboOverlayModal(
                    game = uiState.simulatingGame!!,
                    onDismiss = { viewModel.closeSimulationModal() },
                    onBoostRam = { viewModel.performRamBoost() }
                )
            }
        }
    }
}
