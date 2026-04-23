# FitLife 💪

FitLife is a native Android application designed to help users create, manage, and track their personalized workout routines. Developed with Kotlin, this app provides a seamless and intuitive user experience for fitness enthusiasts to organize their exercises, equipment, and workout progress.

## ✨ Features

*   **User Authentication**: Secure registration and login system with user-specific data management using local storage (`SharedPreferences`).
*   **Custom Workouts**: Create detailed workouts by dynamically adding multiple exercises and equipment requirements. Add personalized instructions for your routine.
*   **Image Attachments**: Personalize your workouts by attaching images directly from your device's gallery (powered by **Coil**).
*   **Workout Management (Swipe Actions)**:
    *   **Swipe Left**: Delete a workout (with a confirmation prompt).
    *   **Swipe Right**: Quickly mark a workout as completed.
*   **Motion Gestures**: Shake your device to instantly reset all your completed workouts and start fresh (powered by **Seismic**).
*   **Exercise Checklist**: Track your progress through individual exercises within a workout.
*   **Share via SMS**: Share your workout checklists with friends or trainers directly via SMS.
*   **Data Persistence**: All user and workout data is reliably stored locally on the device using **Gson** for structured JSON storage.

## 🛠️ Tech Stack & Architecture

*   **Language**: Kotlin
*   **UI Framework**: XML Layouts with **ViewBinding** for safe and efficient UI interactions.
*   **Architecture**: MVC-inspired architecture utilizing Repository Singletons (`UserRepository`, `WorkoutRepository`) for centralized data management.
*   **Storage**: `SharedPreferences` combined with `Gson` for data serialization.

### 📚 Third-Party Libraries

*   [**Gson**](https://github.com/google/gson) - For serializing and deserializing Kotlin objects into JSON for storage.
*   [**Coil**](https://coil-kt.github.io/coil/) - An image loading library for Android backed by Kotlin Coroutines.
*   [**Seismic**](https://github.com/square/seismic) - Android device shake detection.

## 🚀 Installation & Setup

1.  **Open the project in Android Studio:**
    *   Launch Android Studio and select "Open".
    *   Navigate to the extracted/downloaded project directory and select the `FitLife` folder.
2.  **Sync Dependencies:**
    *   Android Studio will automatically detect the `build.gradle.kts` files and start downloading the required libraries (Gson, Coil, Seismic). Wait for the Gradle sync to finish successfully.
3.  **Run the App:**
    *   Connect a physical Android device or start an Android emulator.
    *   Click the **Run** button (green play icon) in Android Studio to install and launch the application on your device.

## 📖 How to Use the App

FitLife is designed to be straightforward and easy to use. Here is a quick guide to navigating the app:

### 1. Authentication
*   **Register/Login**: When you first open the app, you will need to register a new account using your email and a password. Once registered, you can log in to access your personal dashboard.

### 2. Creating a Workout
*   From the Home screen, tap **"Create Workout"**.
*   Enter a name for your routine and any specific instructions.
*   **Add Exercises & Equipment**: Tap the "+" buttons to dynamically add as many exercises or equipment items as you need.
*   **Attach an Image**: Tap "Add Image" to select a cover photo for your workout from your gallery (requires storage permission).
*   Tap "Create Workout" to save it to your profile.

### 3. Managing Your Workouts
*   Go to **"My Workouts"** from the Home screen to view all your saved routines.
*   **Complete a Workout**: Swipe **Right** on a workout card to mark it as completed.
*   **Delete a Workout**: Swipe **Left** on a workout card to delete it (a confirmation prompt will appear).
*   **Reset All**: To clear all completed workouts and start fresh, simply **shake your phone**. A prompt will appear asking to confirm the reset.

### 4. Exercise Checklist
*   Tap **"Checklist"** on the Home screen to see a checklist of all your exercises across your workouts.
*   Check off exercises as you finish them during your gym session.
*   **Share**: Want to share your routine with a friend? Tap the "Send SMS" button to generate a text message containing your current checklist and send it directly from your phone (requires SMS permission).

## 📱 Permissions Used

*   `READ_EXTERNAL_STORAGE`: Required to access the device gallery to attach images to workouts.
*   `SEND_SMS`: Required to share your workout checklist via SMS.

## 🤝 Contributing

Contributions, issues, and feature requests are welcome!

1.  Fork the project
2.  Create your feature branch (`git checkout -b feature/AmazingFeature`)
3.  Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4.  Push to the branch (`git push origin feature/AmazingFeature`)
5.  Open a Pull Request

## 👤 Author

**Kreeti Pandey**

---
*If you like this project, please consider giving it a ⭐!*
