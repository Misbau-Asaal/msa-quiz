package com.example.quizapp

import android.content.Context

// Saves the best score on the phone, so it is still there after the app is closed.
class BestScore(context: Context) {

    private val preferences = context.getSharedPreferences("quiz", Context.MODE_PRIVATE)

    // Returns -1 if the quiz has never been finished
    fun get(): Int = preferences.getInt("best_score", -1)

    fun save(score: Int) {
        preferences.edit().putInt("best_score", score).apply()
    }
}
