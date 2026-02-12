package com.example.proyekkursus

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.splash)

        // Delay 2 detik lalu ke MainActivity
        Handler(Looper.getMainLooper()).postDelayed({
            startActivity(Intent(this, BerandaActivity::class.java))
            finish()
        }, 2000) // 2000 ms = 2 detik
    }
}
