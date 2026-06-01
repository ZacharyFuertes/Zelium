package com.zelium.core.di

import android.content.Context
import androidx.room.Room
import com.zelium.data.local.database.ZeliumDatabase
import com.zelium.data.local.dao.PageDao
import com.zelium.data.local.dao.BlockDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt DI Module for providing database-related dependencies.
 * Provides singleton instances of Database and DAOs.
 */
@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    
    @Provides
    @Singleton
    fun provideZeliumDatabase(
        @ApplicationContext context: Context
    ): ZeliumDatabase = Room.databaseBuilder(
        context,
        ZeliumDatabase::class.java,
        "zelium.db"
    )
        .fallbackToDestructiveMigration()
        .build()
    
    @Provides
    @Singleton
    fun providePageDao(database: ZeliumDatabase): PageDao = database.pageDao()
    
    @Provides
    @Singleton
    fun provideBlockDao(database: ZeliumDatabase): BlockDao = database.blockDao()
}
