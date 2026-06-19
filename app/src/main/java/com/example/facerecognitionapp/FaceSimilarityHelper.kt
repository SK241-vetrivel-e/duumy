package com.example.facerecognitionapp

import kotlin.math.sqrt

class FaceSimilarityHelper {

    fun cosineSimilarity(
        embedding1: FloatArray,
        embedding2: FloatArray
    ): Float {

        var dotProduct = 0f
        var normA = 0f
        var normB = 0f

        for (i in embedding1.indices) {

            dotProduct +=
                embedding1[i] * embedding2[i]

            normA +=
                embedding1[i] * embedding1[i]

            normB +=
                embedding2[i] * embedding2[i]
        }

        return (
                dotProduct /
                        (
                                sqrt(normA) *
                                        sqrt(normB)
                                )
                )
    }
}