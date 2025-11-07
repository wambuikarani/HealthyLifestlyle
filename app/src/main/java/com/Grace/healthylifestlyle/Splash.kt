package com.Grace.healthylifestlyle

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.AnimationUtils
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Splash : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_splash)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        // Find images
        val leftImage = findViewById<ImageView>(R.id.leftimg)
        val rightImage = findViewById<ImageView>(R.id.rightimg)
// Load and start animations
        val leftAnim = AnimationUtils.loadAnimation(this, R.anim.leftanimation)
            val rightAnim = AnimationUtils.loadAnimation(this, R.anim.rightanimation)
        leftImage.startAnimation(leftAnim)
        rightImage.startAnimation(rightAnim)
// Go to MainActivity after 5 seconds
        Handler(Looper.getMainLooper()).postDelayed({
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }, 5000)
    }
}