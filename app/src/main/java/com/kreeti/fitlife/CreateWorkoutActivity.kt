package com.kreeti.fitlife

// Importing required Android classes for permissions, intents, UI elements, etc.
import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.kreeti.fitlife.databinding.ActivityCreateWorkoutBinding

// This activity is used to create a new workout or edit an existing one.
// User can add exercises, equipment, instructions and also select an image.
class CreateWorkoutActivity : AppCompatActivity() {

    // ViewBinding to access UI elements easily
    private lateinit var binding: ActivityCreateWorkoutBinding

    // Stores the selected image URI from gallery
    private var imageUri: Uri? = null

    // If user is editing a workout, this will store that workout
    private var workoutToEdit: Workout? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Setting up layout using ViewBinding
        binding = ActivityCreateWorkoutBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Setting toolbar for this screen
        setSupportActionBar(binding.toolbar)

        // Checking if this activity is opened for editing an existing workout
        workoutToEdit = intent.getParcelableExtra("WORKOUT_TO_EDIT")

        // If workout exists, populate all fields with existing data
        if (workoutToEdit != null) {
            binding.textViewScreenTitle.text = "Edit Workout"
            binding.editTextWorkoutName.setText(workoutToEdit!!.name)

            // Adding existing exercises
            workoutToEdit!!.exercises.forEach {
                addExerciseField(it.name)
            }

            // Adding existing equipment
            workoutToEdit!!.equipment.forEach {
                addEquipmentField(it)
            }

            // Setting instructions and image
            binding.editTextInstructions.setText(workoutToEdit!!.instructions)
            if (workoutToEdit!!.imageUri != null) {
                imageUri = Uri.parse(workoutToEdit!!.imageUri)
                binding.buttonAddImage.text = "Image Selected"
            }

            // Change button text since this is update mode
            binding.buttonCreateWorkout.text = "Update Workout"
        } else {
            // If creating a new workout, add one empty exercise and equipment field
            addExerciseField()
            addEquipmentField()
        }

        // Add new exercise input field
        binding.buttonAddExercise.setOnClickListener {
            addExerciseField()
        }

        // Add new equipment input field
        binding.buttonAddEquipment.setOnClickListener {
            addEquipmentField()
        }

        // Logout button logic
        binding.buttonLogout.setOnClickListener {
            WorkoutRepository.clearCurrentUser()
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }

        // Add image button logic (permission + open gallery)
        binding.buttonAddImage.setOnClickListener {
            if (ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.READ_EXTERNAL_STORAGE
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                ActivityCompat.requestPermissions(
                    this,
                    arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE),
                    1
                )
            } else {
                openGallery()
            }
        }

        // Create or Update workout button
        binding.buttonCreateWorkout.setOnClickListener {

            // Getting user input values
            val workoutName = binding.editTextWorkoutName.text.toString()
            val instructions = binding.editTextInstructions.text.toString()

            // Collecting exercises from dynamic views
            val exercises = mutableListOf<Exercise>()
            for (i in 0 until binding.layoutExercises.childCount) {
                val exerciseView = binding.layoutExercises.getChildAt(i)
                val exerciseName = exerciseView
                    .findViewById<EditText>(R.id.editTextExerciseName)
                    .text.toString()

                if (exerciseName.isNotBlank()) {
                    exercises.add(Exercise(exerciseName))
                }
            }

            // Collecting equipment from dynamic views
            val equipment = mutableListOf<String>()
            for (i in 0 until binding.layoutEquipment.childCount) {
                val equipmentView = binding.layoutEquipment.getChildAt(i)
                val equipmentName = equipmentView
                    .findViewById<EditText>(R.id.editTextEquipmentName)
                    .text.toString()

                if (equipmentName.isNotBlank()) {
                    equipment.add(equipmentName)
                }
            }

            // If editing, update existing workout
            if (workoutToEdit != null) {
                val updatedWorkout = workoutToEdit!!.copy(
                    name = workoutName,
                    exercises = exercises,
                    equipment = equipment,
                    instructions = instructions,
                    imageUri = imageUri?.toString()
                )

                val index = WorkoutRepository.workouts.indexOf(workoutToEdit)
                if (index != -1) {
                    WorkoutRepository.workouts[index] = updatedWorkout
                }
            } else {
                // If creating new workout, add it to repository
                val newWorkout = Workout(
                    name = workoutName,
                    exercises = exercises,
                    equipment = equipment,
                    instructions = instructions,
                    imageUri = imageUri?.toString()
                )
                WorkoutRepository.addWorkout(newWorkout)
            }

            // Go back to MyWorkouts screen after saving
            val intent = Intent(this, MyWorkoutsActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    // Adds a new exercise input field dynamically
    private fun addExerciseField(exerciseName: String? = null) {
        val inflater = LayoutInflater.from(this)
        val exerciseView = inflater.inflate(
            R.layout.item_edit_exercise,
            binding.layoutExercises,
            false
        )

        val editTextExerciseName =
            exerciseView.findViewById<EditText>(R.id.editTextExerciseName)

        if (exerciseName != null) {
            editTextExerciseName.setText(exerciseName)
        }

        // Remove exercise field when remove button is clicked
        val buttonRemoveExercise =
            exerciseView.findViewById<Button>(R.id.buttonRemoveExercise)

        buttonRemoveExercise.setOnClickListener {
            binding.layoutExercises.removeView(exerciseView)
        }

        binding.layoutExercises.addView(exerciseView)
    }

    // Adds a new equipment input field dynamically
    private fun addEquipmentField(equipmentName: String? = null) {
        val inflater = LayoutInflater.from(this)
        val equipmentView = inflater.inflate(
            R.layout.item_edit_equipment,
            binding.layoutEquipment,
            false
        )

        val editTextEquipmentName =
            equipmentView.findViewById<EditText>(R.id.editTextEquipmentName)

        if (equipmentName != null) {
            editTextEquipmentName.setText(equipmentName)
        }

        // Remove equipment field when remove button is clicked
        val buttonRemoveEquipment =
            equipmentView.findViewById<Button>(R.id.buttonRemoveEquipment)

        buttonRemoveEquipment.setOnClickListener {
            binding.layoutEquipment.removeView(equipmentView)
        }

        binding.layoutEquipment.addView(equipmentView)
    }

    // Opens gallery to select an image
    private fun openGallery() {
        val intent = Intent(Intent.ACTION_PICK)
        intent.type = "image/*"
        imagePickerLauncher.launch(intent)
    }

    // Handles result from image picker
    private val imagePickerLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                imageUri = result.data?.data
                binding.buttonAddImage.text = "Image Selected"
            }
        }

    // Handles storage permission result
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
            openGallery()
        } else {
            Toast.makeText(this, "Storage permission denied", Toast.LENGTH_SHORT).show()
        }
    }
}
