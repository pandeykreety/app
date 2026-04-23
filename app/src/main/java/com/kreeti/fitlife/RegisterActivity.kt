package com.kreeti.fitlife

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.kreeti.fitlife.databinding.ActivityRegisterBinding

// This activity is used for user registration.
// Here the user can create a new account using email and password.
// After successful registration, the user is redirected to the Login screen.
class RegisterActivity : AppCompatActivity() {

    // ViewBinding variable to access UI elements easily
    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inflate the layout using ViewBinding
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // If user clicks on the subtitle text (like "Already have an account?"), the app navigates to LoginActivity.
        binding.textViewSubtitle.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
        }

        // Register button click:
        // - Get email and password from input fields
        // - Check if fields are not empty
        // - Register user using UserRepository
        binding.buttonRegister.setOnClickListener {

            val email = binding.editTextEmail.text.toString().trim()
            val password = binding.editTextPassword.text.toString()

            // Check if both fields are filled
            if (email.isNotBlank() && password.isNotBlank()) {

                // Try to register the user
                if (UserRepository.registerUser(email, password)) {

                    // Registration successful
                    Toast.makeText(this, "Registration successful", Toast.LENGTH_SHORT).show()

                    // After successful registration, go to Login screen
                    val intent = Intent(this, LoginActivity::class.java)
                    startActivity(intent)

                    // Finish this activity so user can't go back using back button
                    finish()

                } else {
                    // If user already exists
                    Toast.makeText(this, "User already exists", Toast.LENGTH_SHORT).show()
                }

            } else {
                // If email or password is empty
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
