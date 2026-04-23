package com.kreeti.fitlife

import android.app.Application

// This is the Application class for the FitLife app
// It runs once when the app is started
// Here we initialize repositories that need app context
class FitLifeApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        // Initialize workout data when the app starts
        WorkoutRepository.initialize(this)

        // Initialize user data when the app starts
        UserRepository.initialize(this)
    }
}
