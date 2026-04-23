package com.kreeti.fitlife

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.kreeti.fitlife.databinding.ActivityHomeBinding

// This activity works as the home screen of the app
// From here, the user can navigate to different features
class HomeActivity : AppCompatActivity() {

    // ViewBinding to access home screen UI elements
    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Setting up layout using ViewBinding
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Setting toolbar for the home screen
        setSupportActionBar(binding.toolbar)

        // Logout button logic
        binding.buttonLogout.setOnClickListener {
            // Clear logged-in user data
            WorkoutRepository.clearCurrentUser()

            // Navigate back to MainActivity and clear previous screens
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }

        // Opens screen to create a new workout
        binding.buttonCreateWorkout.setOnClickListener {
            startActivity(Intent(this, CreateWorkoutActivity::class.java))
        }

        // Opens screen to view user's workouts
        binding.buttonMyWorkouts.setOnClickListener {
            startActivity(Intent(this, MyWorkoutsActivity::class.java))
        }

        // Opens checklist screen to track exercises
        binding.buttonChecklist.setOnClickListener {
            startActivity(Intent(this, ChecklistActivity::class.java))
        }
    }
}
