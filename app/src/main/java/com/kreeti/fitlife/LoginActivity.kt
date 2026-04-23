package com.kreeti.fitlife

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.kreeti.fitlife.databinding.ActivityLoginBinding

// This activity handles user login
// User enters email and password to access the app
class LoginActivity : AppCompatActivity() {

    // ViewBinding to access login screen UI elements
    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Setting up layout using ViewBinding
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Clicking this text moves user to the registration screen
        binding.textViewSubtitle.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        // Login button click logic
        binding.buttonLogin.setOnClickListener {

            // Getting user input values
            val email = binding.editTextEmail.text.toString().trim()
            val password = binding.editTextPassword.text.toString()

            // Checking if both fields are filled
            if (email.isNotBlank() && password.isNotBlank()) {

                // Validate user credentials
                if (UserRepository.isValidUser(email, password)) {

                    // Set current logged-in user
                    WorkoutRepository.setCurrentUser(email, applicationContext)

                    // Navigate to HomeActivity after successful login
                    val intent = Intent(this, HomeActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)

                } else {
                    // Show error if email or password is incorrect
                    Toast.makeText(this, "Invalid email or password", Toast.LENGTH_SHORT).show()
                }
            } else {
                // Show message if any field is empty
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
