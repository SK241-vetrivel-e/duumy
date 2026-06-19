package com.example.facerecognitionapp

import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy

class FrameAnalyzer(
    private val faceDetectorHelper: FaceDetectorHelper
) : ImageAnalysis.Analyzer {

    private val imageBitmapHelper =
        ImageBitmapHelper()

    override fun analyze(image: ImageProxy) {

        android.util.Log.d(
            "FRAME_ANALYZER",
            "Format: ${image.format}"
        )

        imageBitmapHelper.imageProxyToBitmap(
            image
        )

        faceDetectorHelper.detectFace(
            image
        )
    }
}