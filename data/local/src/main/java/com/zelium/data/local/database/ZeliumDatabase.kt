package com.zelium.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.zelium.data.local.converter.RoomConverters
import com.zelium.data.local.dao.BlockDao
import com.zelium.data.local.dao.PageDao
import com.zelium.data.local.entity.BlockEntity
import com.zelium.data.local.entity.PageEntity

/**
 * Main Room Database for Zelium Note-Taking App.
 * Handles all local data persistence with offline-first support.
 */
@Database(
    entities = [
        PageEntity::class,
        BlockEntity::class,
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(RoomConverters::class)
abstract class ZeliumDatabase : RoomDatabase() {
    
    abstract fun pageDao(): PageDao
    abstract fun blockDao(): BlockDao
    
    companion object {
        private const val DATABASE_NAME = "zelium.db"
        
        @Volatile
        private var INSTANCE: ZeliumDatabase? = null
        
        fun getInstance(context: Context): ZeliumDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ZeliumDatabase::class.java,
                    DATABASE_NAME
                )
                    .fallbackToDestructiveMigration() // For development; use Migrations in production
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
