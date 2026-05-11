package com.example.auth

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.auth.databinding.ActivityMainBinding
import com.google.firebase.auth.FirebaseAuth

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        auth = FirebaseAuth.getInstance()

        val currentUser = auth.currentUser
        if (currentUser == null) {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
            return
        }

        // Setup UI for logged in user
        binding.textView.text = "Bem-vindo, ${currentUser.email ?: currentUser.displayName ?: "Usuário"}"

        binding.btnLogout.setOnClickListener {
            auth.signOut()
            // Se usou Google Sign In, também deve fazer logout do cliente Google se quiser trocar de conta totalmente
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}