package com.example.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [GameEntity::class, CrosshairEntity::class, PlaySessionEntity::class],
    version = 1,
    exportSchema = false
)
abstract class GameSpaceDatabase : RoomDatabase() {

    abstract fun gameSpaceDao(): GameSpaceDao

    companion object {
        @Volatile
        private var INSTANCE: GameSpaceDatabase? = null

        fun getDatabase(context: Context): GameSpaceDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    GameSpaceDatabase::class.java,
                    "gamespace_database"
                ).fallbackToDestructiveMigration().build()
                INSTANCE = instance
                instance
            }
        }
    }
}
