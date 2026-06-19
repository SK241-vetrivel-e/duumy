package com.example.facerecognitionapp

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.ImageFormat
import android.graphics.Matrix
import android.graphics.Rect
import android.graphics.YuvImage
import android.util.Log
import androidx.camera.core.ImageProxy
import java.io.ByteArrayOutputStream

class ImageBitmapHelper {

    fun imageProxyToBitmap(
        imageProxy: ImageProxy
    ): Bitmap? {

        val yBuffer = imageProxy.planes[0].buffer
        val uBuffer = imageProxy.planes[1].buffer
        val vBuffer = imageProxy.planes[2].buffer

        val ySize = yBuffer.remaining()
        val uSize = uBuffer.remaining()
        val vSize = vBuffer.remaining()

        val nv21 = ByteArray(
            ySize + uSize + vSize
        )

        yBuffer.get(
            nv21,
            0,
            ySize
        )

        vBuffer.get(
            nv21,
            ySize,
            vSize
        )

        uBuffer.get(
            nv21,
            ySize + vSize,
            uSize
        )

        val yuvImage = YuvImage(
            nv21,
            ImageFormat.NV21,
            imageProxy.width,
            imageProxy.height,
            null
        )

        val outputStream =
            ByteArrayOutputStream()

        yuvImage.compressToJpeg(
            Rect(
                0,
                0,
                imageProxy.width,
                imageProxy.height
            ),
            100,
            outputStream
        )

        val imageBytes =
            outputStream.toByteArray()

        val bitmap =
            BitmapFactory.decodeByteArray(
                imageBytes,
                0,
                imageBytes.size
            )

        if (bitmap == null) {
            return null
        }

        val matrix = Matrix()

        matrix.postRotate(
            imageProxy.imageInfo.rotationDegrees.toFloat()
        )

        val rotatedBitmap =
            Bitmap.createBitmap(
                bitmap,
                0,
                0,
                bitmap.width,
                bitmap.height,
                matrix,
                true
            )

        Log.d(
            "IMAGE_BITMAP_HELPER",
            "Rotated Bitmap = ${rotatedBitmap.width} x ${rotatedBitmap.height}"
        )

        return rotatedBitmap
    }
}