package com.example.facerecognitionapp

class PredictionStabilizer {

    private val predictions =
        mutableListOf<String>()

    fun getStableResult(
        currentPrediction: String
    ): String {

        predictions.add(
            currentPrediction
        )

        if (predictions.size > 5) {

            predictions.removeAt(0)
        }

        return predictions
            .groupingBy { it }
            .eachCount()
            .maxByOrNull { it.value }
            ?.key
            ?: "Unknown"
    }
}