package com.example.facerecognitionapp

import android.content.Context
import android.graphics.Bitmap

class YuvToRgbConverter(
    private val context: Context
) {

    fun yuvToRgb(
        width: Int,
        height: Int
    ): Bitmap {

        return Bitmap.createBitmap(
            width,
            height,
            Bitmap.Config.ARGB_8888
        )
    }
}