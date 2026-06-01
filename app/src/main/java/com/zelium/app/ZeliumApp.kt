package com.zelium.app

import android.app.Application
import dagger.hilt.android.HiltAndroidApp
import timber.log.Timber

/**
 * Application class for Zelium Note-Taking App.
 * Entry point for Hilt DI and global app initialization.
 */
@HiltAndroidApp
class ZeliumApp : Application() {
    
    override fun onCreate() {
        super.onCreate()
        
        // Initialize Timber logging
        if (BuildConfig.DEBUG) {
            Timber.plant(Timber.DebugTree())
        }
        
        Timber.d("Zelium App initialized")
    }
}
