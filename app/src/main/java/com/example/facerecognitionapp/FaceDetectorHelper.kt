package com.example.facerecognitionapp

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Rect
import android.media.Image
import android.util.Log

import androidx.annotation.OptIn
import androidx.camera.core.ExperimentalGetImage
import androidx.camera.core.ImageProxy

import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.face.FaceDetection
import com.google.mlkit.vision.face.FaceDetectorOptions

class FaceDetectorHelper(
    private val context: Context,
    private val faceOverlayView: FaceOverlayView,
    private val onFaceDetected: (FaceData) -> Unit
) {

    private val imageBitmapHelper =
        ImageBitmapHelper()

    private val detector by lazy {

        val options = FaceDetectorOptions.Builder()
            .setPerformanceMode(
                FaceDetectorOptions.PERFORMANCE_MODE_ACCURATE
            )
            .setLandmarkMode(
                FaceDetectorOptions.LANDMARK_MODE_ALL
            )
            .setContourMode(
                FaceDetectorOptions.CONTOUR_MODE_ALL
            )
            .build()

        FaceDetection.getClient(options)
    }

    @OptIn(ExperimentalGetImage::class)
    fun detectFace(imageProxy: ImageProxy) {

        val mediaImage: Image? = imageProxy.image

        if (mediaImage != null) {

            val image = InputImage.fromMediaImage(
                mediaImage,
                imageProxy.imageInfo.rotationDegrees
            )

            val bitmap: Bitmap? =
                imageBitmapHelper.imageProxyToBitmap(
                    imageProxy
                )

            detector.process(image)
                .addOnSuccessListener { faces ->

                    Log.d(
                        "FACE_ROTATION",
                        "Rotation: ${imageProxy.imageInfo.rotationDegrees}"
                    )

                    Log.d(
                        "FACE_DETECTOR",
                        "Faces Found: ${faces.size}"
                    )

                    for (face in faces) {

                        val box =
                            face.boundingBox

                        Log.d(
                            "FACE_BOX",
                            "Left=${box.left}, Top=${box.top}, Right=${box.right}, Bottom=${box.bottom}"
                        )

                        val scaleX =
                            faceOverlayView.width.toFloat() /
                                    imageProxy.height.toFloat()

                        val scaleY =
                            faceOverlayView.height.toFloat() /
                                    imageProxy.width.toFloat()

                        val size = maxOf(
                            box.width(),
                            box.height()
                        )

                        val centerX =
                            box.centerX()

                        val centerY =
                            box.centerY()

                        val squareBox = Rect(
                            centerX - size / 2,
                            centerY - size / 2,
                            centerX + size / 2,
                            centerY + size / 2
                        )

                        val scaledRect = Rect(
                            (squareBox.left * scaleX).toInt(),
                            (squareBox.top * scaleY).toInt(),
                            (squareBox.right * scaleX).toInt(),
                            (squareBox.bottom * scaleY).toInt()
                        )

                        Log.d(
                            "FACE_OVERLAY",
                            "Overlay Size: ${faceOverlayView.width} x ${faceOverlayView.height}"
                        )

                        Log.d(
                            "FACE_OVERLAY",
                            "Image Size: ${imageProxy.width} x ${imageProxy.height}"
                        )

                        faceOverlayView.faceRect =
                            scaledRect
                        Log.d(
                            "FACE_RECT",
                            scaledRect.toString()
                        )

                        faceOverlayView.invalidate()

                        onFaceDetected(
                            FaceData(
                                face.boundingBox,
                                bitmap
                            )
                        )
                    }
                }
                .addOnFailureListener { e ->

                    Log.e(
                        "FACE_DETECTOR",
                        "Detection Failed",
                        e
                    )

                }
                .addOnCompleteListener {

                    imageProxy.close()

                }

        } else {

            imageProxy.close()

        }
    }
}