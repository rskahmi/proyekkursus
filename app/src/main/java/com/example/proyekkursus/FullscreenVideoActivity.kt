package com.example.proyekkursus

import android.content.pm.ActivityInfo
import android.net.Uri
import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class FullscreenVideoActivity : AppCompatActivity() {

    private var isLandscape = false
    private lateinit var videoView: VideoView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Fullscreen immersive UI
        window.decorView.systemUiVisibility = (
                View.SYSTEM_UI_FLAG_FULLSCREEN
                        or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                        or View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                )

        // Layout utama
        val frameLayout = FrameLayout(this)
        frameLayout.setBackgroundColor(0xFF000000.toInt()) // Hitam

        // VideoView
        videoView = VideoView(this).apply {
            layoutParams = FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT
            )
        }
        frameLayout.addView(videoView)

        // Tombol toggle orientasi (kanan atas)
        val fullscreenBtn = ImageButton(this).apply {
            setImageResource(R.drawable.ic_fs) // Pastikan ini ada di drawable
            setBackgroundColor(0x00000000) // Transparan
            layoutParams = FrameLayout.LayoutParams(120, 120).apply {
                gravity = Gravity.END or Gravity.TOP
                topMargin = 32
                marginEnd = 32
            }
            setOnClickListener {
                toggleOrientation()
            }
        }
        frameLayout.addView(fullscreenBtn)

        // Tombol exit (kiri atas)
        val exitBtn = ImageButton(this).apply {
            setImageResource(R.drawable.ic_exit) // Pastikan ini ada di drawable (ikon panah kembali)
            setBackgroundColor(0x00000000) // Transparan
            layoutParams = FrameLayout.LayoutParams(120, 120).apply {
                gravity = Gravity.START or Gravity.TOP
                topMargin = 32
                marginStart = 32
            }
            setOnClickListener {
                finish() // Kembali ke activity sebelumnya (LearningActivity)
            }
        }
        frameLayout.addView(exitBtn)

        // Media Controller
        val mediaController = MediaController(this)
        mediaController.setAnchorView(videoView)
        videoView.setMediaController(mediaController)

        // Ambil dan putar video
        val videoResId = intent.getIntExtra("videoResId", -1)
        if (videoResId != -1) {
            val uri = Uri.parse("android.resource://$packageName/$videoResId")
            videoView.setVideoURI(uri)
            videoView.setOnPreparedListener { videoView.start() }
        } else {
            Toast.makeText(this, "Video tidak ditemukan", Toast.LENGTH_SHORT).show()
            finish()
        }

        setContentView(frameLayout)
    }

    private fun toggleOrientation() {
        isLandscape = !isLandscape
        requestedOrientation = if (isLandscape) {
            ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE
        } else {
            ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
        }
    }
}
