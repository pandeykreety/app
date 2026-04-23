package com.kreeti.fitlife

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.kreeti.fitlife.databinding.ActivityMainBinding

// This is the main/start screen of the app
// From here, user can choose to Login or Register
class MainActivity : AppCompatActivity() {

    // ViewBinding to access UI elements easily
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inflate the layout using ViewBinding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // When Login button is clicked, open LoginActivity
        binding.buttonLogin.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
        }

        // When Register button is clicked, open RegisterActivity
        binding.buttonRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }
}
