package com.zelium.app

import android.os.Bundle
import android.view.animation.AnimationUtils
import androidx.appcompat.app.AppCompatActivity
import dagger.hilt.android.AndroidEntryPoint

/**
 * Main Activity for Zelium App.
 * Entry point for the app.
 */
@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        setContentView(R.layout.layout_notes_home)
        
        startEntranceAnimations()
    }

    private fun startEntranceAnimations() {
        val slideUp = AnimationUtils.loadAnimation(this, R.anim.slide_up)
        val slideDown = AnimationUtils.loadAnimation(this, R.anim.slide_down)
        val fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in)

        // Top bar
        findViewById<android.view.View>(R.id.menu_button_container).startAnimation(slideDown)
        findViewById<android.view.View>(R.id.user_avatar).startAnimation(slideDown)

        // Headers
        findViewById<android.view.View>(R.id.hello_text).startAnimation(fadeIn)
        findViewById<android.view.View>(R.id.how_are_you_text).startAnimation(fadeIn)
        findViewById<android.view.View>(R.id.my_folders_label).startAnimation(fadeIn)

        // Tabs
        findViewById<android.view.View>(R.id.folder_tabs_scroll).startAnimation(fadeIn)

        // Main Stacked Cards
        findViewById<android.view.View>(R.id.card_yellow).startAnimation(slideUp)
        findViewById<android.view.View>(R.id.card_pink).startAnimation(slideUp)
        findViewById<android.view.View>(R.id.card_white).startAnimation(slideUp)

        // Recent Note Label
        findViewById<android.view.View>(R.id.recent_note_label).startAnimation(fadeIn)

        // Grid Cards with small delay effect if possible, but simple for now
        findViewById<android.view.View>(R.id.grid_container).startAnimation(slideUp)

        // Bottom Nav Bar
        findViewById<android.view.View>(R.id.bottom_action_bar_container).startAnimation(slideUp)
        findViewById<android.view.View>(R.id.fab_container).startAnimation(slideUp)
    }
}
