package com.kreeti.fitlife

// Importing necessary Android classes for intents, permissions, RecyclerView, etc.
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.kreeti.fitlife.databinding.ActivityChecklistBinding

// This activity shows the workout checklist screen
class ChecklistActivity : AppCompatActivity() {

    // ViewBinding for accessing UI elements
    private lateinit var binding: ActivityChecklistBinding

    // Adapter for displaying workouts and exercises
    private lateinit var checklistAdapter: ChecklistAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Setting up layout using ViewBinding
        binding = ActivityChecklistBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Setting toolbar
        setSupportActionBar(binding.toolbar)

        // Setting up RecyclerView with workout data
        checklistAdapter = ChecklistAdapter(WorkoutRepository.workouts) {
            checkIfWorkoutIsComplete(it)
            WorkoutRepository.saveWorkouts()
        }
        binding.recyclerViewChecklist.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewChecklist.adapter = checklistAdapter

        // Send SMS button logic
        binding.buttonSendSMS.setOnClickListener {
            if (ContextCompat.checkSelfPermission(
                    this,
                    android.Manifest.permission.SEND_SMS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                ActivityCompat.requestPermissions(
                    this,
                    arrayOf(android.Manifest.permission.SEND_SMS),
                    1
                )
            } else {
                sendSms()
            }
        }

        // Logout button logic
        binding.buttonLogout.setOnClickListener {
            WorkoutRepository.clearCurrentUser()
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }
    }

    // Checks if all exercises of a workout are completed
    private fun checkIfWorkoutIsComplete(exercise: Exercise) {
        val workout = WorkoutRepository.workouts.find {
            it.exercises.contains(exercise)
        }
        workout?.let {
            it.isCompleted = it.exercises.all { ex -> ex.isCompleted }
        }
    }

    // Creates workout checklist text and opens SMS app
    private fun sendSms() {
        val checklistTitle = "FitLife – Exercise Checklist\n\n"

        val checklistText = WorkoutRepository.workouts.joinToString("\n\n") { workout ->
            val exercisesText = workout.exercises.mapIndexed { index, exercise ->
                val status = if (exercise.isCompleted) "✓" else ""
                "${index + 1}. ${exercise.name} $status"
            }.joinToString("\n")
            "${workout.name}:\n$exercisesText"
        }

        val intent = Intent(Intent.ACTION_SENDTO).apply {
            data = Uri.parse("smsto:")
            putExtra("sms_body", checklistTitle + checklistText)
        }
        startActivity(intent)
    }

    // Handles SMS permission result
    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)

        if (requestCode == 1 &&
            grantResults.isNotEmpty() &&
            grantResults[0] == PackageManager.PERMISSION_GRANTED
        ) {
            sendSms()
        } else {
            Toast.makeText(this, "SMS permission denied", Toast.LENGTH_SHORT).show()
        }
    }
}
