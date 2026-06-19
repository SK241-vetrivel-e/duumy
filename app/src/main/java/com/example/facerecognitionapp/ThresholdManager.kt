package com.example.facerecognitionapp

import android.content.Context

class ThresholdManager(
    private val context: Context
) {

    private val prefs =
        context.getSharedPreferences(
            "settings",
            Context.MODE_PRIVATE
        )

    fun saveThreshold(
        value: Float
    ) {

        prefs.edit()
            .putFloat(
                "threshold",
                value
            )
            .apply()
    }

    fun getThreshold(): Float {

        return prefs.getFloat(
            "threshold",
            0.55f
        )
    }
}