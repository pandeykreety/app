package com.kreeti.fitlife

import android.app.AlertDialog
import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.kreeti.fitlife.databinding.DialogWorkoutDetailBinding
import com.kreeti.fitlife.databinding.ItemWorkoutBinding

/*
    This adapter is used to display the list of workouts
    in a RecyclerView on the "My Workouts" screen.
    It also handles viewing workout details and editing workouts.
*/
class WorkoutAdapter(
    val workouts: MutableList<Workout>
) : RecyclerView.Adapter<WorkoutAdapter.WorkoutViewHolder>() {

    /*
        This function creates the layout for each workout item.
        It inflates the XML file for a single workout row.
    */
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WorkoutViewHolder {
        val binding = ItemWorkoutBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return WorkoutViewHolder(binding)
    }

    /*
        This function binds workout data to the ViewHolder.
        It is called for each item in the RecyclerView.
    */
    override fun onBindViewHolder(holder: WorkoutViewHolder, position: Int) {
        holder.bind(workouts[position])
    }

    // Returns total number of workouts
    override fun getItemCount() = workouts.size

    // Used when swipe actions need the workout at a specific position
    fun getWorkoutAt(position: Int): Workout {
        return workouts[position]
    }

    /*
        ViewHolder class holds the views for each workout item.
        It sets text, image, and click actions.
    */
    inner class WorkoutViewHolder(
        private val binding: ItemWorkoutBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        /*
            This function sets workout data to the UI elements.
            It also handles item clicks and edit button clicks.
        */
        fun bind(workout: Workout) {

            // Set workout name
            binding.textViewWorkoutName.text = workout.name

            // Static text for details option
            binding.textViewViewDetails.text = "View Details"

            // Show workout completion status
            binding.checkBoxCompleted.isChecked = workout.isCompleted

            // Checkbox is read-only here
            binding.checkBoxCompleted.isClickable = false

            /*
                Load workout image if available.
                Coil library is used for image loading.
            */
            if (workout.imageUri != null) {
                binding.imageViewWorkout.load(Uri.parse(workout.imageUri)) {
                    crossfade(true)
                    placeholder(R.color.on_surface_variant)
                }
            } else {
                // Show placeholder if no image is selected
                binding.imageViewWorkout.setImageResource(R.color.on_surface_variant)
            }

            /*
                When user clicks on the workout item,
                show a dialog with full workout details.
            */
            itemView.setOnClickListener {
                val context = itemView.context

                val dialogBinding =
                    DialogWorkoutDetailBinding.inflate(LayoutInflater.from(context))

                dialogBinding.textViewWorkoutName.text = workout.name
                dialogBinding.textViewExercises.text =
                    workout.exercises.joinToString("\n") { "- ${it.name}" }
                dialogBinding.textViewEquipment.text =
                    workout.equipment.joinToString("\n") { "- $it" }
                dialogBinding.textViewInstructions.text = workout.instructions

                AlertDialog.Builder(context)
                    .setView(dialogBinding.root)
                    .setPositiveButton("Close", null)
                    .show()
            }

            /*
                Edit button opens CreateWorkoutActivity
                with the selected workout data.
            */
            binding.buttonEdit.setOnClickListener {
                val context = itemView.context
                val intent = Intent(context, CreateWorkoutActivity::class.java)
                intent.putExtra("WORKOUT_TO_EDIT", workout)
                context.startActivity(intent)
            }
        }
    }
}
