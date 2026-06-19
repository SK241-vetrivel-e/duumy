//package com.example.facerecognitionapp
//
//import android.content.Context
//import android.content.res.AssetFileDescriptor
//import android.util.Log
////import org.tensorflow.lite.Interpreter
//import java.io.FileInputStream
//import java.nio.MappedByteBuffer
//import java.nio.channels.FileChannel
//
//class FaceRecognitionHelper(
//    private val context: Context
//) {
//
//    //private var interpreter: Interpreter? = null
//
//    init {
//        loadModel()
//    }
//
//    private fun loadModel() {
//
//        val fileDescriptor: AssetFileDescriptor =
//            context.assets.openFd("MobileFaceNet.tflite")
//
//        val inputStream =
//            FileInputStream(fileDescriptor.fileDescriptor)
//
//        val fileChannel =
//            inputStream.channel
//
//        val startOffset =
//            fileDescriptor.startOffset
//
//        val declaredLength =
//            fileDescriptor.declaredLength
//
//        val modelBuffer: MappedByteBuffer =
//            fileChannel.map(
//                FileChannel.MapMode.READ_ONLY,
//                startOffset,
//                declaredLength
//            )
//
//       // interpreter = Interpreter(modelBuffer)
//
//        Log.d(
//            "FACE_RECOGNITION",
//            "MobileFaceNet Loaded Successfully"
//        )
//    }
//}
package com.example.facerecognitionapp

import android.content.Context
import android.util.Log

class FaceRecognitionHelper(
    private val context: Context
) {

    init {
        Log.d(
            "FACE_RECOGNITION",
            "FaceRecognitionHelper Initialized"
        )
    }
}