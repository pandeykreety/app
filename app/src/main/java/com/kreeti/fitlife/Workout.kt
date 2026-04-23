package com.kreeti.fitlife

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

/*
    This is a data class used to represent a Workout.
    It stores all the information related to a workout,
    such as its name, exercises, equipment, and instructions.

    @Parcelize is used so that this object can be passed
    between activities using Intent.
*/
@Parcelize
data class Workout(

    // Name of the workout (e.g. Chest Day, Leg Day)
    val name: String,

    // List of exercises included in this workout
    val exercises: List<Exercise>,

    // List of equipment required for the workout
    val equipment: List<String>,

    // Instructions or description of how to do the workout
    val instructions: String,

    // Image URI stored as String (optional)
    // Used to show workout image if selected
    val imageUri: String?,

    // This flag shows whether the workout is completed or not
    // Default value is false
    var isCompleted: Boolean = false

) : Parcelable
