package com.example.data.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface GameSpaceDao {

    @Query("SELECT * FROM games ORDER BY lastPlayedTime DESC")
    fun getAllGames(): Flow<List<GameEntity>>

    @Query("SELECT * FROM games WHERE packageName = :packageName LIMIT 1")
    suspend fun getGameByPackage(packageName: String): GameEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertGame(game: GameEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertGames(games: List<GameEntity>)

    @Update
    suspend fun updateGame(game: GameEntity)

    @Delete
    suspend fun deleteGame(game: GameEntity)

    @Query("SELECT * FROM crosshair WHERE id = 1 LIMIT 1")
    fun getCrosshairSettings(): Flow<CrosshairEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveCrosshairSettings(crosshair: CrosshairEntity)

    @Query("SELECT * FROM play_sessions ORDER BY timestamp DESC LIMIT 20")
    fun getRecentSessions(): Flow<List<PlaySessionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSession(session: PlaySessionEntity)
}
