package com.kreeti.fitlife

// Importing required classes for RecyclerView and UI components
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.kreeti.fitlife.databinding.ItemChecklistWorkoutBinding

// Adapter class for showing workout checklist in RecyclerView
class ChecklistAdapter(
    // List of workouts to display
    private val workouts: List<Workout>,
    // Callback when exercise is checked/unchecked
    private val onExerciseCompleted: (Exercise) -> Unit
) : RecyclerView.Adapter<ChecklistAdapter.WorkoutViewHolder>() {

    // This function creates the ViewHolder using the workout item layout
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WorkoutViewHolder {
        val binding = ItemChecklistWorkoutBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return WorkoutViewHolder(binding)
    }

    // This function binds workout data to the ViewHolder
    override fun onBindViewHolder(holder: WorkoutViewHolder, position: Int) {
        holder.bind(workouts[position])
    }

    // Returns total number of workouts
    override fun getItemCount() = workouts.size

    // ViewHolder class to hold and manage each workout item
    inner class WorkoutViewHolder(
        private val binding: ItemChecklistWorkoutBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        // This function displays workout name and its exercises
        fun bind(workout: Workout) {

            // Set workout name
            binding.textViewWorkoutName.text = workout.name

            // Toggle exercise list when workout item is clicked
            itemView.setOnClickListener {
                binding.layoutExercises.visibility =
                    if (binding.layoutExercises.visibility == View.VISIBLE)
                        View.GONE
                    else
                        View.VISIBLE
            }

            // Clear previous exercise views to avoid duplication
            binding.layoutExercises.removeAllViews()

            // Loop through exercises and add checkbox for each
            workout.exercises.forEachIndexed { index, exercise ->

                // Inflate exercise layout
                val exerciseView = LayoutInflater.from(itemView.context)
                    .inflate(R.layout.item_checklist_exercise, binding.layoutExercises, false)

                // Set exercise name and checkbox state
                val checkBox = exerciseView.findViewById<CheckBox>(R.id.checkBoxExercise)
                checkBox.text = "${index + 1}. ${exercise.name}"
                checkBox.isChecked = exercise.isCompleted

                // Update exercise status when checkbox is clicked
                checkBox.setOnCheckedChangeListener { _, isChecked ->
                    exercise.isCompleted = isChecked
                    onExerciseCompleted(exercise)
                }

                // Add exercise view to the layout
                binding.layoutExercises.addView(exerciseView)
            }
        }
    }
}
