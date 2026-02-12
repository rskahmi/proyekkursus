package com.example.proyekkursus

import VideoItem
import android.app.Dialog
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class LearningActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private val videoList = listOf(
        VideoItem(
            "Otot dan Sistem Rangka",
            R.raw.videoasligeming,
            R.drawable.thumbnail,
            "Video ini menjelaskan tentang otot dan struktur rangka manusia."
        )
//        ,
//        VideoItem(
//            "Sistem Tulang Manusia",
//            R.raw.videoasli,
//            R.drawable.thumbnail,
//            "Mengenal berbagai jenis tulang dan fungsinya dalam tubuh."
//        )
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.learning_activity)

        recyclerView = findViewById(R.id.recyclerVideo)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = VideoAdapter(this, videoList) { videoItem ->
            showVideoPopup(videoItem.videoResId)
        }

        val backButton = findViewById<ImageView>(R.id.iconLeft)
        backButton.setOnClickListener {
            finish()
        }

    }

    private fun showVideoPopup(videoResId: Int) {
        val intent = Intent(this, FullscreenVideoActivity::class.java)
        intent.putExtra("videoResId", videoResId)
        startActivity(intent)
    }

}


