package com.example.facerecognitionapp

import android.util.Log

class FaceDatabaseHelper(
    private val thresholdManager:
    ThresholdManager
) {

    private val faceDatabase =
        mutableListOf<FaceEmbedding>()

    fun saveEmbedding(
        personName: String,
        embedding: FloatArray
    ) {

        faceDatabase.add(
            FaceEmbedding(
                personName,
                embedding
            )
        )
    }

    fun getAllEmbeddings():
            List<FaceEmbedding> {

        return faceDatabase
    }

    fun findBestMatch(
        embedding: FloatArray
    ): String {

        val similarityHelper =
            FaceSimilarityHelper()

        var bestScore = 0f

        var bestPerson =
            "Unknown"

        Log.d(
            "MATCH_COUNT",
            "Database Size = ${faceDatabase.size}"
        )

        for (face in faceDatabase) {

            val score =
                similarityHelper.cosineSimilarity(
                    embedding,
                    face.embedding
                )

            Log.d(
                "FACE_MATCH",
                "Person=${face.personName} Score=$score"
            )

            if (score > bestScore) {

                bestScore = score

                bestPerson =
                    face.personName
            }
        }

        val threshold =
            thresholdManager.getThreshold()

        Log.d(
            "BEST_MATCH",
            "Person=$bestPerson Score=$bestScore Threshold=$threshold"
        )

        return if (
            bestScore > threshold
        ) {

            bestPerson

        } else {

            "Unknown"
        }
    }
}