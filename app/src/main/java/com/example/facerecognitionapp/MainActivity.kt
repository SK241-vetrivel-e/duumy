package com.example.facerecognitionapp

import android.graphics.Bitmap
import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.ImageButton
import android.widget.TextView

import androidx.activity.ComponentActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import android.widget.FrameLayout
import android.widget.Toast
import java.io.File
import android.widget.EditText
import android.content.Intent

class MainActivity : ComponentActivity() {

    private var latestCroppedFace: Bitmap? = null

    private var latestFullFrame: Bitmap? = null
    private lateinit var previewView: PreviewView
    private lateinit var faceOverlayView: FaceOverlayView

    private val faceCropHelper =
        FaceCropHelper()

    private val faceImageSaver =
        FaceImageSaver()

    private val facePreprocessingHelper =
        FacePreprocessingHelper()

    private val predictionStabilizer =
        PredictionStabilizer()
    private lateinit var mobileFaceNetHelper: MobileFaceNetHelper

    private lateinit var faceEmbeddingHelper: FaceEmbeddingHelper

    private lateinit var tvStatus: TextView


    private var lastRecognizedPerson = ""

    private var samePersonCount = 0

    private var currentRecognizedPerson =
        "Unknown"

    private lateinit var recognitionHistoryHelper: RecognitionHistoryHelper

    private lateinit var assetsDatasetLoaderHelper: AssetsDatasetLoaderHelper
    private lateinit var faceDatabaseHelper:
            FaceDatabaseHelper

    private lateinit var historyManager:
            RecognitionHistoryManager

    private val datasetLoaderHelper =
        DatasetLoaderHelper()

    private var lensFacing =
        CameraSelector.LENS_FACING_BACK

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_main
        )
        faceDatabaseHelper =
            FaceDatabaseHelper(
                ThresholdManager(this)
            )
        historyManager =
            RecognitionHistoryManager(this)
        FaceRecognitionHelper(this)

        mobileFaceNetHelper =
            MobileFaceNetHelper(this)

        faceDatabaseHelper =
            FaceDatabaseHelper(
                ThresholdManager(this)
            )

        assetsDatasetLoaderHelper =
            AssetsDatasetLoaderHelper(this)

        recognitionHistoryHelper =
            RecognitionHistoryHelper(this)

        faceEmbeddingHelper =
            FaceEmbeddingHelper(
                mobileFaceNetHelper.getInterpreter()
            )
        assetsDatasetLoaderHelper.loadDataset(
            faceEmbeddingHelper,
            faceDatabaseHelper
        )

        android.util.Log.d(
            "DATASET_COUNT",
            "Total Embeddings = ${
                faceDatabaseHelper.getAllEmbeddings().size
            }"
        )

        android.util.Log.d(
            "DATASET",
            "Dataset Loaded"
        )

        mobileFaceNetHelper.printTensorInfo()

        mobileFaceNetHelper.testInference()

        if (
            ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.CAMERA
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(
                    Manifest.permission.CAMERA
                ),
                100
            )
        }

        previewView =
            findViewById(
                R.id.previewView
            )

        faceOverlayView =
            findViewById(
                R.id.faceOverlayView
            )

        val btnFlipCamera =
            findViewById<ImageButton>(
                R.id.btnFlipCamera
            )

        val btnGallery =
            findViewById<ImageButton>(
                R.id.btnGallery
            )
        val btnFlash =
            findViewById<ImageButton>(
                R.id.btnFlash
            )

        val btnCapture =
            findViewById<FrameLayout>(
                R.id.btnCapture
            )

        tvStatus =
            findViewById(
                R.id.tvStatus
            )
        tvStatus.setTextColor(android.graphics.Color.WHITE)

        tvStatus.textSize = 32f
        tvStatus.text =
            "Camera Ready"

        btnFlipCamera.setOnClickListener {

            switchCamera()
        }
        btnGallery.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    GalleryActivity::class.java
                )
            )
        }
        btnFlash.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    SettingsActivity::class.java
                )
            )
        }
        btnCapture.setOnClickListener {

            latestFullFrame?.let { bitmap ->

                val personName =
                    currentRecognizedPerson

                val captureFolder = File(
                    filesDir,
                    "CapturedFaces"
                )

                if (!captureFolder.exists()) {

                    captureFolder.mkdirs()
                }

                val file = File(
                    captureFolder,
                    "${personName}_${System.currentTimeMillis()}.jpg"
                )

                val finalBitmap =
                    faceImageSaver.addNameToBitmap(
                        bitmap,
                        personName
                    )

                faceImageSaver.saveBitmap(
                    finalBitmap,
                    file
                )

                faceImageSaver.saveToPhoneGallery(
                    this,
                    finalBitmap,
                    "${personName}_${System.currentTimeMillis()}.jpg"
                )
                historyManager.saveRecognition(
                    personName
                )

                android.util.Log.d(
                    "CAPTURE_FACE",
                    "Saved = ${file.absolutePath}"
                )

                Toast.makeText(
                    this,
                    "Saved as $personName",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
        startCamera()
    }

    private fun startCamera() {

        val cameraProviderFuture =
            ProcessCameraProvider.getInstance(this)

        cameraProviderFuture.addListener({

            val cameraProvider =
                cameraProviderFuture.get()

            val preview =
                Preview.Builder().build()

            preview.setSurfaceProvider(
                previewView.surfaceProvider
            )

            val imageAnalysis =
                ImageAnalysis.Builder().build()

            val faceDetectorHelper =
                FaceDetectorHelper(
                    this,
                    faceOverlayView
                ) { faceData ->

                    if (
                        faceData.bitmap != null
                    ) {
                        latestFullFrame =
                            faceData.bitmap

                        try {

                            val croppedFace =
                                faceCropHelper.cropFace(
                                    faceData.bitmap,
                                    faceData.boundingBox
                                )

                            val processedFace =
                                facePreprocessingHelper.preprocessFace(
                                    croppedFace
                                )

                            val embedding =
                                faceEmbeddingHelper.generateEmbedding(
                                    processedFace
                                )

                            val recognizedPerson =
                                faceDatabaseHelper.findBestMatch(
                                    embedding
                                )

                            val stablePerson =
                                predictionStabilizer.getStableResult(
                                    recognizedPerson
                                )
                            tvStatus.text =
                                stablePerson

                            currentRecognizedPerson =
                                stablePerson

                            android.util.Log.d(
                                "FACE_RECOGNITION",
                                "Person = $recognizedPerson"
                            )
                            latestCroppedFace = croppedFace

                            android.util.Log.d(
                                "FACE_PREPROCESS",
                                "${processedFace.width} x ${processedFace.height}"
                            )

                        } catch (
                            e: Exception
                        ) {

                            android.util.Log.e(
                                "FACE_CROP",
                                "Crop Failed",
                                e
                            )
                        }
                    }
                }

            imageAnalysis.setAnalyzer(
                ContextCompat.getMainExecutor(
                    this
                ),
                FrameAnalyzer(
                    faceDetectorHelper
                )
            )

            val cameraSelector =
                CameraSelector.Builder()
                    .requireLensFacing(
                        lensFacing
                    )
                    .build()

            cameraProvider.unbindAll()

            cameraProvider.bindToLifecycle(
                this,
                cameraSelector,
                preview,
                imageAnalysis
            )

        }, ContextCompat.getMainExecutor(this))
    }

    private fun switchCamera() {

        lensFacing =
            if (
                lensFacing ==
                CameraSelector.LENS_FACING_BACK
            ) {

                CameraSelector.LENS_FACING_FRONT

            } else {

                CameraSelector.LENS_FACING_BACK
            }

        startCamera()
    }
}
