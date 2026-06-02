package com.zelium.app

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat
import com.google.android.material.button.MaterialButton

class StartingActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Enable edge-to-edge
        WindowCompat.setDecorFitsSystemWindows(window, false)
        
        setContentView(R.layout.activity_starting)

        val loginButton = findViewById<MaterialButton>(R.id.login_button)
        val getStartedButton = findViewById<MaterialButton>(R.id.get_started_button)
        val illustration = findViewById<View>(R.id.center_illustration)
        val tagline = findViewById<View>(R.id.tagline_text)

        // Setup click listeners
        loginButton.setOnClickListener {
            animateButtonClick(it) {
                navigateToMain()
            }
        }

        getStartedButton.setOnClickListener {
            animateButtonClick(it) {
                navigateToMain() // Navigate to Main for now as per instructions
            }
        }

        // Entrance animations
        startEntranceAnimations(illustration, tagline, loginButton, getStartedButton)
    }

    private fun animateButtonClick(view: View, onEnd: () -> Unit) {
        view.animate()
            .scaleX(0.95f)
            .scaleY(0.95f)
            .setDuration(100)
            .withEndAction {
                view.animate()
                    .scaleX(1f)
                    .scaleY(1f)
                    .setDuration(100)
                    .withEndAction {
                        onEnd()
                    }
                    .start()
            }
            .start()
    }

    private fun startEntranceAnimations(
        illustration: View,
        tagline: View,
        loginBtn: View,
        getStartedBtn: View
    ) {
        // Initial states
        illustration.alpha = 0f
        illustration.translationY = 40f
        tagline.alpha = 0f
        loginBtn.alpha = 0f
        loginBtn.translationY = 20f
        getStartedBtn.alpha = 0f
        getStartedBtn.translationY = 20f

        // 1. Illustration
        illustration.animate()
            .alpha(1f)
            .translationY(0f)
            .setDuration(400)
            .start()

        // 2. Tagline
        tagline.animate()
            .alpha(1f)
            .setDuration(300)
            .setStartDelay(200)
            .start()

        // 3. Log In button
        loginBtn.animate()
            .alpha(1f)
            .translationY(0f)
            .setDuration(300)
            .setStartDelay(350)
            .start()

        // 4. Get Started button
        getStartedBtn.animate()
            .alpha(1f)
            .translationY(0f)
            .setDuration(300)
            .setStartDelay(450)
            .start()
    }

    private fun navigateToMain() {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish()
    }
}
