package com.kreeti.fitlife

import android.content.Context
import android.content.SharedPreferences

/*
    This object is used to manage user data.
    It stores and retrieves user email and password using SharedPreferences.
    Since this is an object, only one instance is used throughout the app.
*/
object UserRepository {

    // Name of the SharedPreferences file
    private const val PREFS_NAME = "UserPrefs"

    // SharedPreferences variable to store user data
    private lateinit var prefs: SharedPreferences

    /*
        This function is called once when the app starts.
        It initializes SharedPreferences using application context.
    */
    fun initialize(context: Context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }

    /*
        This function is used during registration.
        It checks if the email already exists.
        If it exists, registration fails.
        If not, it saves email and password.
    */
    fun registerUser(email: String, password: String): Boolean {

        // Check if user already exists
        if (prefs.contains(email)) {
            return false   // User already exists
        }

        /*
            Save email and password in SharedPreferences.
            commit() is used instead of apply() so data is saved immediately.
            This avoids issues when user logs in right after registration.
        */
        prefs.edit().putString(email, password).commit()
        return true
    }

    /*
        This function is used during login.
        It checks if the entered email and password match the saved data.
    */
    fun isValidUser(email: String, password: String): Boolean {

        // Get saved password for the given email
        val savedPassword = prefs.getString(email, null)

        // Return true only if password matches
        return savedPassword != null && savedPassword == password
    }
}
