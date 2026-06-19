package com.example.facerecognitionapp

import android.graphics.BitmapFactory
import android.util.Log
import java.io.File

class DatasetLoaderHelper {

    fun loadDataset(
        facesRootFolder: File,
        faceEmbeddingHelper: FaceEmbeddingHelper,
        faceDatabaseHelper: FaceDatabaseHelper
    ) {

        if (!facesRootFolder.exists()) {

            Log.d(
                "DATASET",
                "Faces folder not found"
            )

            return
        }

        val personFolders =
            facesRootFolder.listFiles()

        personFolders?.forEach { personFolder ->

            if (!personFolder.isDirectory) {
                return@forEach
            }

            val personName =
                personFolder.name

            val imageFiles =
                personFolder.listFiles()
                    ?: return@forEach

            val embeddings =
                mutableListOf<FloatArray>()

            imageFiles.forEach { imageFile ->

                val bitmap =
                    BitmapFactory.decodeFile(
                        imageFile.absolutePath
                    )

                if (bitmap != null) {

                    val embedding =
                        faceEmbeddingHelper.generateEmbedding(
                            bitmap
                        )

                    embeddings.add(
                        embedding
                    )
                }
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
                    "AVG_TEST",
                    "Saved Average Embedding For $personName"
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