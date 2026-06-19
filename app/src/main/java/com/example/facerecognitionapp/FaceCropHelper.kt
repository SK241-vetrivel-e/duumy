package com.example.facerecognitionapp

import android.graphics.Bitmap
import android.graphics.Rect
import kotlin.math.max
import kotlin.math.min

class FaceCropHelper {

    fun cropFace(
        bitmap: Bitmap,
        boundingBox: Rect
    ): Bitmap {

        val paddingX =
            (boundingBox.width() * 0.15f).toInt()

        val paddingY =
            (boundingBox.height() * 0.20f).toInt()

        val left =
            max(0, boundingBox.left - paddingX)

        val top =
            max(0, boundingBox.top - paddingY)

        val right =
            min(
                bitmap.width,
                boundingBox.right + paddingX
            )

        val bottom =
            min(
                bitmap.height,
                boundingBox.bottom + paddingY
            )

        return Bitmap.createBitmap(
            bitmap,
            left,
            top,
            right - left,
            bottom - top
        )
    }
}