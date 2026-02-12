package com.example.proyekkursus

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class BerandaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.beranda) // Pastikan layout ini sudah dibuat

        val boxLearning = findViewById<LinearLayout>(R.id.boxLearning)
        val boxExercises = findViewById<LinearLayout>(R.id.boxExercises)

        boxLearning.setOnClickListener {
            val intent = Intent(this, LearningActivity::class.java)
            startActivity(intent)
        }

        boxExercises.setOnClickListener {
            val intent = Intent(this, ExerciseListActivity::class.java)
            startActivity(intent)
        }

        val backButton = findViewById<ImageView>(R.id.iconLeft)
        backButton.setOnClickListener {
            finish()
        }

    }
}
