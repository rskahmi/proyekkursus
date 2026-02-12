package com.example.proyekkursus

import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    private var isPasswordVisible = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val emailInput = findViewById<EditText>(R.id.emailInput)
        val passwordInput = findViewById<EditText>(R.id.passwordInput)
        val loginButton = findViewById<Button>(R.id.loginButton)
        val registerText = findViewById<TextView>(R.id.registerText)
        val togglePassword = findViewById<ImageButton>(R.id.togglePasswordVisibility)

        // Toggle untuk menampilkan / menyembunyikan password
        togglePassword.setOnClickListener {
            isPasswordVisible = !isPasswordVisible
            if (isPasswordVisible) {
                passwordInput.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
                togglePassword.setImageResource(R.drawable.ic_eye_off)
            } else {
                passwordInput.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
                togglePassword.setImageResource(R.drawable.ic_eye)
            }
            passwordInput.setSelection(passwordInput.text.length)
        }

        // Klik "Daftar" untuk pindah ke halaman registrasi
        registerText.setOnClickListener {
            startActivity(Intent(this, RegistrasiActivity::class.java))
        }

        // Klik tombol login
        loginButton.setOnClickListener {
            val email = emailInput.text.toString().trim()
            val password = passwordInput.text.toString().trim()

            // 🔹 Tambahkan validasi input kosong
            if (email.isEmpty()) {
                emailInput.error = "Email wajib diisi"
                emailInput.requestFocus()
                return@setOnClickListener
            }

            if (password.isEmpty()) {
                passwordInput.error = "Password wajib diisi"
                passwordInput.requestFocus()
                return@setOnClickListener
            }

            // Jika email & password sudah diisi, maka lanjutkan
            val userName = "Pengguna"
            val userEmail = email

            Toast.makeText(this, "Selamat datang, $userName!", Toast.LENGTH_SHORT).show()

            val intent = Intent(this, SplashActivity::class.java)
            intent.putExtra("name", userName)
            intent.putExtra("email", userEmail)
            startActivity(intent)
            finish()
        }
    }
}
