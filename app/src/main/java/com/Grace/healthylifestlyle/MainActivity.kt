package com.Grace.healthylifestlyle

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        fetch three buttons with the following ids,diet,exercise,health.
        val dietbutton=findViewById<Button>(R.id.diet)
        val exercisebutton=findViewById<Button>(R.id.Exercise)
        val healthbutton=findViewById<Button>(R.id.Health)


        dietbutton.setOnClickListener {

            val intent=Intent(applicationContext,DietActivity::class.java)
            startActivity(intent)
        }

        exercisebutton.setOnClickListener {

            val intent=Intent(applicationContext,ExerciseActivity::class.java)
            startActivity(intent)
        }
        healthbutton.setOnClickListener {

            val intent=Intent(applicationContext,HealthActivity::class.java)
            startActivity(intent)
        }
    }
}