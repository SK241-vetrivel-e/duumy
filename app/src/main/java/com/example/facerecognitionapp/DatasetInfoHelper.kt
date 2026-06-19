package com.example.facerecognitionapp

import android.content.Context

class DatasetInfoHelper(
    private val context: Context
) {

    fun getTotalPersons(): Int {

        return context.assets
            .list("dataset")
            ?.size ?: 0
    }

    fun getTotalImages(): Int {

        var totalImages = 0

        val personFolders =
            context.assets
                .list("dataset")
                ?: return 0

        personFolders.forEach { person ->

            val images =
                context.assets.list(
                    "dataset/$person"
                )

            totalImages +=
                images?.size ?: 0
        }

        return totalImages
    }
}