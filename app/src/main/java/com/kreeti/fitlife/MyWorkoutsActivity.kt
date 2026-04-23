package com.kreeti.fitlife

import android.content.Context
import android.content.Intent
import android.hardware.Sensor
import android.hardware.SensorManager
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.kreeti.fitlife.databinding.ActivityMyWorkoutsBinding
import com.squareup.seismic.ShakeDetector


    // This activity is used to show all workouts created by the user.
    // The workouts are displayed in a RecyclerView.

    // Extra features:
    // - Swipe LEFT to delete workout
    // - Swipe RIGHT to  mark workout as completed
    // - Shake phone to reset all completed workouts

class MyWorkoutsActivity : AppCompatActivity(), ShakeDetector.Listener {

    // ViewBinding to access UI elements
    private lateinit var binding: ActivityMyWorkoutsBinding

    // Adapter to show workouts in RecyclerView
    private lateinit var workoutAdapter: WorkoutAdapter

    // Sensor related variables to detect phone shake
    private lateinit var sensorManager: SensorManager
    private lateinit var shakeDetector: ShakeDetector

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inflate layout using ViewBinding
        binding = ActivityMyWorkoutsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set toolbar as app bar
        setSupportActionBar(binding.toolbar)

        // Initializing sensor manager and shake detector.
        // ShakeDetector is used to detect when user shakes the phone.
        sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager
        shakeDetector = ShakeDetector(this)
        // Higher value = less sensitive
        shakeDetector.setSensitivity(25)


        // Setting up RecyclerView:
        // - LinearLayoutManager for vertical list
        // - Adapter to show workouts from repository

        workoutAdapter = WorkoutAdapter(WorkoutRepository.workouts)
        binding.recyclerViewWorkouts.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewWorkouts.adapter = workoutAdapter

        // ItemTouchHelper is used to handle swipe gestures on RecyclerView items
        // LEFT swipe, delete workout
        // RIGHT swipe,  mark workout as completed
        val itemTouchHelper = ItemTouchHelper(
            object : ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT or ItemTouchHelper.RIGHT) {

                // We are not using drag & drop, so return false
                override fun onMove(
                    recyclerView: RecyclerView,
                    viewHolder: RecyclerView.ViewHolder,
                    target: RecyclerView.ViewHolder
                ): Boolean {
                    return false
                }

                // Called when user swipes an item
                override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {

                    val position = viewHolder.adapterPosition
                    val workout = workoutAdapter.getWorkoutAt(position)

                    if (direction == ItemTouchHelper.LEFT) {
                        //  When Swipe LEFT means user wants to Delete workout (with confirmation)
                        AlertDialog.Builder(this@MyWorkoutsActivity)
                            .setTitle("Delete Workout")
                            .setMessage("Are you sure you want to delete this workout?")
                            .setPositiveButton("Delete") { _, _ ->
                                WorkoutRepository.workouts.remove(workout)
                                WorkoutRepository.saveWorkouts()
                                workoutAdapter.notifyDataSetChanged()
                            }
                            .setNegativeButton("Cancel") { dialog, _ ->
                                dialog.dismiss()
                                // Restore item if user cancels delete
                                workoutAdapter.notifyItemChanged(position)
                            }
                            .show()

                    } else if (direction == ItemTouchHelper.RIGHT) {
                        // When Swipe RIGHT, it means user wants to mark workout as completed
                        if (!workout.isCompleted) {
                            workout.isCompleted = true
                            workout.exercises.forEach {
                                it.isCompleted = true
                            }
                            WorkoutRepository.saveWorkouts()
                        }
                        workoutAdapter.notifyItemChanged(position)
                    }
                }
            }
        )

        // Attach swipe functionality to RecyclerView
        itemTouchHelper.attachToRecyclerView(binding.recyclerViewWorkouts)

        // Logout button, when clicked, clear user session and go back to MainActivity
        binding.buttonLogout.setOnClickListener {
            WorkoutRepository.clearCurrentUser()
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        // Refresh the list when activity is opened again
        workoutAdapter.notifyDataSetChanged()

        // Start listening for shake motion
        shakeDetector.start(sensorManager)
    }

    override fun onPause() {
        super.onPause()
        // Stop shake detection when activity is not visible
        shakeDetector.stop()
    }


    //This function is called when the user shakes the phone.
    //It asks user if they want to reset all completed workouts.

    override fun hearShake() {
        AlertDialog.Builder(this)
            .setTitle("Reset Workouts")
            .setMessage("Are you sure you want to reset all completed workouts?")
            .setPositiveButton("Reset") { _, _ ->
                WorkoutRepository.resetCompletedWorkouts()
                workoutAdapter.notifyDataSetChanged()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}
