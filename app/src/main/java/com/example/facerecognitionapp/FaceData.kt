package com.example.facerecognitionapp

import android.graphics.Bitmap
import android.graphics.Rect

data class FaceData(
    val boundingBox: Rect,
    val bitmap: Bitmap? = null
)