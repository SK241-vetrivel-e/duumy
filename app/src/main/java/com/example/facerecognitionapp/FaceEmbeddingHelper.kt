package com.example.facerecognitionapp

import android.graphics.Bitmap
import android.util.Log
import org.tensorflow.lite.Interpreter

class FaceEmbeddingHelper(
    private val interpreter: Interpreter
) {

    fun generateEmbedding(
        bitmap: Bitmap
    ): FloatArray {
        val resizedBitmap =
            Bitmap.createScaledBitmap(
                bitmap,
                112,
                112,
                true
            )

        val input =
            Array(2) {
                Array(112) {
                    Array(112) {
                        FloatArray(3)
                    }
                }
            }

        for (y in 0 until 112) {

            for (x in 0 until 112) {

                val pixel =
                    resizedBitmap.getPixel(x, y)

                val r =
                    ((pixel shr 16 and 0xFF) - 127.5f) / 128f

                val g =
                    ((pixel shr 8 and 0xFF) - 127.5f) / 128f

                val b =
                    ((pixel and 0xFF) - 127.5f) / 128f

                input[0][y][x][0] = r
                input[0][y][x][1] = g
                input[0][y][x][2] = b

                input[1][y][x][0] = r
                input[1][y][x][1] = g
                input[1][y][x][2] = b
            }
        }

        val output =
            Array(2) {
                FloatArray(192)
            }

        interpreter.run(
            input,
            output
        )

        Log.d(
            "FACE_EMBEDDING",
            "First Embedding Value = ${output[0][0]}"
        )

        return output[0]
    }
}