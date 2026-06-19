package com.example.facerecognitionapp

import android.graphics.Bitmap

class FacePreprocessingHelper {

    fun preprocessFace(
        bitmap: Bitmap
    ): Bitmap {

        return Bitmap.createScaledBitmap(
            bitmap,
            112,
            112,
            true
        )
    }
}