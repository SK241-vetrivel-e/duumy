package com.example.facerecognitionapp

import android.content.Context
import android.graphics.BitmapFactory
import android.util.Log

class AssetsDatasetLoaderHelper(
    private val context: Context
) {

    fun loadDataset(
        faceEmbeddingHelper: FaceEmbeddingHelper,
        faceDatabaseHelper: FaceDatabaseHelper
    ) {

        val personFolders =
            context.assets.list("dataset")
                ?: return

        personFolders.forEach { personName ->

            val imageFiles =
                context.assets.list(
                    "dataset/$personName"
                ) ?: return@forEach

            Log.d(
                "DATASET_PERSON",
                "$personName = ${imageFiles.size}"
            )

            val embeddings =
                mutableListOf<FloatArray>()

            imageFiles.forEach { imageName ->

                val inputStream =
                    context.assets.open(
                        "dataset/$personName/$imageName"
                    )

                val bitmap =
                    BitmapFactory.decodeStream(
                        inputStream
                    )

                val processedFace =
                    FacePreprocessingHelper()
                        .preprocessFace(bitmap)

                val embedding =
                    faceEmbeddingHelper.generateEmbedding(
                        processedFace
                    )

                faceDatabaseHelper.saveEmbedding(
                    personName,
                    embedding
                )
            }

            if (embeddings.isNotEmpty()) {

                val averageEmbedding =
                    calculateAverageEmbedding(
                        embeddings
                    )

                faceDatabaseHelper.saveEmbedding(
                    personName,
                    averageEmbedding
                )

                Log.d(
                    "AVG_DATASET",
                    "Average Embedding Saved For $personName"
                )
            }
        }

        Log.d(
            "AVG_DATASET",
            "Dataset Loaded Successfully"
        )
    }

    private fun calculateAverageEmbedding(
        embeddings: List<FloatArray>
    ): FloatArray {

        val size =
            embeddings[0].size

        val average =
            FloatArray(size)

        embeddings.forEach { embedding ->

            for (i in embedding.indices) {

                average[i] +=
                    embedding[i]
            }
        }

        for (i in average.indices) {

            average[i] /=
                embeddings.size.toFloat()
        }

        return average
    }
}