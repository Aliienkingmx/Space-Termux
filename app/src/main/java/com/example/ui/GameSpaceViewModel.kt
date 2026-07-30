package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.db.CrosshairEntity
import com.example.data.db.GameEntity
import com.example.data.db.GameSpaceDatabase
import com.example.data.db.PlaySessionEntity
import com.example.data.repository.GameSpaceRepository
import com.example.data.system.HardwareMonitor
import com.example.data.system.InstalledAppInfo
import com.example.data.system.SystemStats
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class GameSpaceTab {
    LIBRARY,
    TURBO_ENGINE,
    TOOLS,
    REPO_GUIDE
}

data class GameSpaceUiState(
    val currentTab: GameSpaceTab = GameSpaceTab.LIBRARY,
    val selectedGame: GameEntity? = null,
    val isCleaningRam: Boolean = false,
    val lastFreedRamMb: Long? = null,
    val dndModeEnabled: Boolean = true,
    val brightnessLockEnabled: Boolean = true,
    val touchLockEnabled: Boolean = false,
    val overlayBarVisible: Boolean = true,
    val searchQuery: String = "",
    val showAddGameDialog: Boolean = false,
    val showLaunchSimulationModal: Boolean = false,
    val simulatingGame: GameEntity? = null,
    val systemStats: SystemStats = SystemStats(
        totalRamMb = 12288,
        availRamMb = 6144,
        ramUsagePercent = 50,
        batteryPercent = 88,
        batteryTempCelsius = 34.5f,
        pingMs = 28,
        currentFps = 120
    ),
    val installedApps: List<InstalledAppInfo> = emptyList()
)

class GameSpaceViewModel(application: Application) : AndroidViewModel(application) {

    private val db = GameSpaceDatabase.getDatabase(application)
    private val hardwareMonitor = HardwareMonitor(application)
    private val repository = GameSpaceRepository(db.gameSpaceDao(), hardwareMonitor)

    val gamesState: StateFlow<List<GameEntity>> = repository.allGames
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val crosshairState: StateFlow<CrosshairEntity> = repository.crosshairSettings
        .map { it ?: CrosshairEntity() }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = CrosshairEntity()
        )

    val recentSessionsState: StateFlow<List<PlaySessionEntity>> = repository.recentSessions
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    private val _uiState = MutableStateFlow(GameSpaceUiState())
    val uiState: StateFlow<GameSpaceUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.initializeDefaultData()
            refreshStats()
            loadInstalledApps()
        }
    }

    fun setTab(tab: GameSpaceTab) {
        _uiState.update { it.copy(currentTab = tab) }
    }

    fun selectGame(game: GameEntity?) {
        _uiState.update { it.copy(selectedGame = game) }
    }

    fun setSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun setShowAddGameDialog(show: Boolean) {
        _uiState.update { it.copy(showAddGameDialog = show) }
    }

    fun refreshStats() {
        viewModelScope.launch {
            val stats = repository.getSystemStats()
            _uiState.update { it.copy(systemStats = stats) }
        }
    }

    fun performRamBoost() {
        viewModelScope.launch {
            _uiState.update { it.copy(isCleaningRam = true) }
            delay(800) // Realistic boost animation duration
            val freedMb = repository.cleanRamMemory()
            val stats = repository.getSystemStats()
            _uiState.update {
                it.copy(
                    isCleaningRam = false,
                    lastFreedRamMb = freedMb,
                    systemStats = stats
                )
            }
        }
    }

    fun toggleDndMode() {
        _uiState.update { it.copy(dndModeEnabled = !it.dndModeEnabled) }
    }

    fun toggleBrightnessLock() {
        _uiState.update { it.copy(brightnessLockEnabled = !it.brightnessLockEnabled) }
    }

    fun toggleTouchLock() {
        _uiState.update { it.copy(touchLockEnabled = !it.touchLockEnabled) }
    }

    fun toggleOverlayBar() {
        _uiState.update { it.copy(overlayBarVisible = !it.overlayBarVisible) }
    }

    fun updateGamePerformanceMode(game: GameEntity, newMode: String) {
        viewModelScope.launch {
            val updated = game.copy(performanceMode = newMode)
            repository.addOrUpdateGame(updated)
            if (_uiState.value.selectedGame?.packageName == game.packageName) {
                _uiState.update { it.copy(selectedGame = updated) }
            }
        }
    }

    fun updateGameFps(game: GameEntity, targetFps: Int) {
        viewModelScope.launch {
            val updated = game.copy(targetFps = targetFps)
            repository.addOrUpdateGame(updated)
        }
    }

    fun updateGameTouchSensitivity(game: GameEntity, sensitivity: Float) {
        viewModelScope.launch {
            val updated = game.copy(touchSensitivity = sensitivity)
            repository.addOrUpdateGame(updated)
        }
    }

    fun toggleFavorite(game: GameEntity) {
        viewModelScope.launch {
            val updated = game.copy(isFavorite = !game.isFavorite)
            repository.addOrUpdateGame(updated)
        }
    }

    fun removeGame(game: GameEntity) {
        viewModelScope.launch {
            repository.removeGame(game)
            if (_uiState.value.selectedGame?.packageName == game.packageName) {
                _uiState.update { it.copy(selectedGame = null) }
            }
        }
    }

    fun addCustomGame(title: String, packageName: String, category: String) {
        viewModelScope.launch {
            val newGame = GameEntity(
                packageName = if (packageName.isBlank()) "com.custom.${title.lowercase().replace(" ", "")}" else packageName,
                title = title,
                category = if (category.isBlank()) "Game" else category,
                targetFps = 120,
                performanceMode = "TURBO"
            )
            repository.addOrUpdateGame(newGame)
            _uiState.update { it.copy(showAddGameDialog = false) }
        }
    }

    fun addInstalledAppToGameSpace(appInfo: InstalledAppInfo) {
        viewModelScope.launch {
            val newGame = GameEntity(
                packageName = appInfo.packageName,
                title = appInfo.appName,
                category = appInfo.category,
                isInstalledOnDevice = true,
                targetFps = 120,
                performanceMode = "TURBO"
            )
            repository.addOrUpdateGame(newGame)
        }
    }

    fun updateCrosshair(crosshair: CrosshairEntity) {
        viewModelScope.launch {
            repository.saveCrosshair(crosshair)
        }
    }

    fun launchGame(game: GameEntity) {
        viewModelScope.launch {
            // Update last played time & total seconds
            val updated = game.copy(
                lastPlayedTime = System.currentTimeMillis(),
                totalPlaySeconds = game.totalPlaySeconds + (15..45).random() * 60
            )
            repository.addOrUpdateGame(updated)

            val launched = repository.launchApp(game.packageName)
            if (!launched) {
                // Show Turbo Simulation Overlay Modal if app is not locally installed on device
                _uiState.update {
                    it.copy(
                        showLaunchSimulationModal = true,
                        simulatingGame = updated
                    )
                }
            } else {
                // Record session
                repository.recordPlaySession(
                    PlaySessionEntity(
                        packageName = game.packageName,
                        gameTitle = game.title,
                        durationSeconds = (1800..3600).random().toLong(),
                        avgFps = game.targetFps,
                        maxTempCelsius = (38..43).random()
                    )
                )
            }
        }
    }

    fun closeSimulationModal() {
        _uiState.update { it.copy(showLaunchSimulationModal = false, simulatingGame = null) }
    }

    private fun loadInstalledApps() {
        viewModelScope.launch {
            val apps = repository.getDeviceInstalledApps()
            _uiState.update { it.copy(installedApps = apps) }
        }
    }
}
