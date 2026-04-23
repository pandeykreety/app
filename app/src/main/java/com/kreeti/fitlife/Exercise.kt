package com.kreeti.fitlife

// These imports are used to make the Exercise object Parcelable
// so that it can be passed between activities using Intent
import android.os.Parcelable
import kotlinx.parcelize.Parcelize

// This data class represents a single exercise in a workout
// It stores the exercise name and whether it is completed or not
// @Parcelize makes it easier to send this object between activities
@Parcelize
data class Exercise(
    // Name of the exercise (e.g., Push-ups)
    val name: String,
    // Tracks if the exercise is completed
    var isCompleted: Boolean = false
) : Parcelable
