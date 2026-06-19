package com.example.facerecognitionapp

import android.content.Context
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class RecognitionHistoryManager(
    private val context: Context
) {

    private val prefs =
        context.getSharedPreferences(
            "recognition_history",
            Context.MODE_PRIVATE
        )

    fun saveRecognition(
        personName: String
    ) {

        val currentTime =
            SimpleDateFormat(
                "dd-MM-yyyy HH:mm:ss",
                Locale.getDefault()
            ).format(Date())

        val oldHistory =
            prefs.getString(
                "history",
                ""
            ) ?: ""

        val newEntry =
            "$personName\n$currentTime\n\n"

        prefs.edit()
            .putString(
                "history",
                oldHistory + newEntry
            )
            .apply()
    }

    fun getHistory(): String {

        return prefs.getString(
            "history",
            ""
        ) ?: ""
    }
    fun clearHistory() {

        prefs.edit()
            .clear()
            .apply()
    }
}