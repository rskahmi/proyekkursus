package com.example.proyekkursus

import ExerciseItem
import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ExerciseListActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private val exerciseList = listOf(
        ExerciseItem("Latihan Sistem Rangka", "Cocokkan nama tulang dengan gambarnya", R.drawable.ic_tulangekor),
//        ExerciseItem("Latihan Pencernaan", "Pasangkan organ dengan fungsinya", R.drawable.ic_tulangkering),
//        ExerciseItem("Latihan Organ Tubuh", "Kenali dan cocokkan gambar organ tubuh", R.drawable.ic_tulangrusuk)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_exercise_list)

        recyclerView = findViewById(R.id.recyclerExercise)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = ExerciseAdapter(this, exerciseList) { item ->
            // TODO: Tambahkan logika navigasi ke halaman latihan tertentu
            val intent = Intent(this, ExerciseActivity::class.java)
            startActivity(intent)
        }

        val backButton = findViewById<ImageView>(R.id.iconLeft)
        backButton.setOnClickListener {
            finish()
        }
    }
}
