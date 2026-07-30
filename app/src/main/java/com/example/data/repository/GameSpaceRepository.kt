package com.example.data.repository

import com.example.data.db.CrosshairEntity
import com.example.data.db.GameEntity
import com.example.data.db.GameSpaceDao
import com.example.data.db.PlaySessionEntity
import com.example.data.system.HardwareMonitor
import com.example.data.system.InstalledAppInfo
import com.example.data.system.SystemStats
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull

class GameSpaceRepository(
    private val dao: GameSpaceDao,
    private val hardwareMonitor: HardwareMonitor
) {

    val allGames: Flow<List<GameEntity>> = dao.getAllGames()
    val crosshairSettings: Flow<CrosshairEntity?> = dao.getCrosshairSettings()
    val recentSessions: Flow<List<PlaySessionEntity>> = dao.getRecentSessions()

    suspend fun initializeDefaultData() {
        // Pre-populate seed games if database is empty
        val currentGames = dao.getAllGames().firstOrNull()
        if (currentGames.isNullOrEmpty()) {
            val defaultGames = listOf(
                GameEntity(
                    packageName = "com.miHoYo.GenshinImpact",
                    title = "Genshin Impact",
                    category = "Open World RPG",
                    targetFps = 120,
                    performanceMode = "TURBO",
                    touchSensitivity = 2.5f,
                    resolutionScale = "1080p",
                    isFavorite = true,
                    totalPlaySeconds = 14200L
                ),
                GameEntity(
                    packageName = "com.tencent.ig",
                    title = "PUBG Mobile",
                    category = "Battle Royale",
                    targetFps = 120,
                    performanceMode = "TURBO",
                    touchSensitivity = 2.8f,
                    resolutionScale = "Native",
                    isFavorite = true,
                    totalPlaySeconds = 38400L
                ),
                GameEntity(
                    packageName = "com.activision.callofduty.shooter",
                    title = "Call of Duty: Mobile",
                    category = "FPS Shooter",
                    targetFps = 120,
                    performanceMode = "TURBO",
                    touchSensitivity = 2.4f,
                    resolutionScale = "Native",
                    isFavorite = true,
                    totalPlaySeconds = 21900L
                ),
                GameEntity(
                    packageName = "com.dts.freefireth",
                    title = "Free Fire MAX",
                    category = "Battle Royale",
                    targetFps = 90,
                    performanceMode = "BALANCED",
                    touchSensitivity = 2.0f,
                    resolutionScale = "Native",
                    isFavorite = false,
                    totalPlaySeconds = 8500L
                ),
                GameEntity(
                    packageName = "com.riotgames.league.wildrift",
                    title = "League of Legends: Wild Rift",
                    category = "MOBA",
                    targetFps = 120,
                    performanceMode = "TURBO",
                    touchSensitivity = 2.2f,
                    resolutionScale = "Native",
                    isFavorite = false,
                    totalPlaySeconds = 11300L
                ),
                GameEntity(
                    packageName = "com.mobile.legends",
                    title = "Mobile Legends: Bang Bang",
                    category = "MOBA",
                    targetFps = 120,
                    performanceMode = "TURBO",
                    touchSensitivity = 2.0f,
                    resolutionScale = "Native",
                    isFavorite = true,
                    totalPlaySeconds = 29000L
                ),
                GameEntity(
                    packageName = "com.mojang.minecraftpe",
                    title = "Minecraft",
                    category = "Sandbox",
                    targetFps = 90,
                    performanceMode = "BALANCED",
                    touchSensitivity = 1.8f,
                    resolutionScale = "Native",
                    isFavorite = false,
                    totalPlaySeconds = 6400L
                ),
                GameEntity(
                    packageName = "com.roblox.client",
                    title = "Roblox",
                    category = "Multiplayer Sandbox",
                    targetFps = 60,
                    performanceMode = "BALANCED",
                    touchSensitivity = 1.5f,
                    resolutionScale = "Native",
                    isFavorite = false,
                    totalPlaySeconds = 4200L
                )
            )
            dao.insertGames(defaultGames)
        }

        // Initialize Crosshair if missing
        val currentCrosshair = dao.getCrosshairSettings().firstOrNull()
        if (currentCrosshair == null) {
            dao.saveCrosshairSettings(CrosshairEntity())
        }
    }

    suspend fun addOrUpdateGame(game: GameEntity) {
        dao.insertGame(game)
    }

    suspend fun removeGame(game: GameEntity) {
        dao.deleteGame(game)
    }

    suspend fun saveCrosshair(crosshair: CrosshairEntity) {
        dao.saveCrosshairSettings(crosshair)
    }

    suspend fun recordPlaySession(session: PlaySessionEntity) {
        dao.insertSession(session)
    }

    suspend fun getSystemStats(): SystemStats {
        return hardwareMonitor.getSystemStats()
    }

    suspend fun cleanRamMemory(): Long {
        return hardwareMonitor.cleanRamMemory()
    }

    fun getDeviceInstalledApps(): List<InstalledAppInfo> {
        return hardwareMonitor.getInstalledApps()
    }

    fun launchApp(packageName: String): Boolean {
        return hardwareMonitor.launchApp(packageName)
    }
}
