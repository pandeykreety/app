package com.kreeti.fitlife

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit
import com.google.gson.Gson
import com.google.gson.JsonSyntaxException
import com.google.gson.reflect.TypeToken

/*
    WorkoutRepository is responsible for managing workout data.
    It stores workouts separately for each logged-in user.
    Data is saved locally using SharedPreferences in JSON format.
*/
object WorkoutRepository {

    // Prefix used to create separate SharedPreferences for each user
    private const val PREFS_NAME_PREFIX = "WorkoutPrefs_"

    // Key used to store workouts in SharedPreferences
    private const val WORKOUTS_KEY = "user_workouts"

    // Stores currently logged-in user's email
    private var currentUserEmail: String? = null

    // SharedPreferences instance for the current user
    private lateinit var prefs: SharedPreferences

    // List that holds all workouts in memory
    val workouts = mutableListOf<Workout>()

    /*
        This function is called when the app starts.
        It does nothing here because preferences are initialized
        only after a user logs in.
    */
    fun initialize(context: Context) {
        // No operation needed here
    }

    /*
        This function is called after successful login.
        It sets the current user and loads that user's workouts.
    */
    fun setCurrentUser(email: String, context: Context) {
        currentUserEmail = email

        // Create user-specific SharedPreferences
        val userPrefsName = "${PREFS_NAME_PREFIX}${email}"
        prefs = context.getSharedPreferences(userPrefsName, Context.MODE_PRIVATE)

        // Load workouts for the logged-in user
        loadWorkouts()
    }

    /*
        This function is called when the user logs out.
        It clears user data from memory.
    */
    fun clearCurrentUser() {
        currentUserEmail = null
        workouts.clear()
    }

    /*
        Adds a new workout to the list and saves it.
    */
    fun addWorkout(workout: Workout) {
        workouts.add(workout)
        saveWorkouts()
    }

    /*
        Resets all completed workouts.
        It also resets completion status of exercises.
    */
    fun resetCompletedWorkouts() {
        workouts.forEach {
            it.isCompleted = false
            it.exercises.forEach { exercise ->
                exercise.isCompleted = false
            }
        }
        saveWorkouts()
    }

    /*
        Saves all workouts to SharedPreferences.
        Workouts are converted to JSON using Gson.
    */
    fun saveWorkouts() {
        if (currentUserEmail == null) return

        prefs.edit {
            val json = Gson().toJson(workouts)
            putString(WORKOUTS_KEY, json)
        }
    }

    /*
        Loads workouts from SharedPreferences.
        Converts JSON back into workout objects.
    */
    private fun loadWorkouts() {
        if (currentUserEmail == null) return

        val json = prefs.getString(WORKOUTS_KEY, null)
        workouts.clear()

        if (json != null) {
            try {
                val type = object : TypeToken<MutableList<Workout>>() {}.type
                workouts.addAll(Gson().fromJson(json, type))
            } catch (e: JsonSyntaxException) {
                /*
                    If data is corrupted or old,
                    clear the stored data to prevent crashes.
                */
                prefs.edit { clear() }
            }
        }
    }
}
