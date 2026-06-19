package com.example.facerecognitionapp

import android.content.Context
import android.util.Log
import org.tensorflow.lite.Interpreter
import java.nio.MappedByteBuffer
import java.nio.channels.FileChannel

class MobileFaceNetHelper(
    private val context: Context
) {

    private var interpreter: Interpreter

    init {

        interpreter = Interpreter(
            loadModelFile()
        )

        val inputShape =
            interpreter.getInputTensor(0).shape()

        val outputShape =
            interpreter.getOutputTensor(0).shape()

        Log.d(
            "MODEL_INFO",
            "INPUT = ${inputShape.contentToString()}"
        )

        Log.d(
            "MODEL_INFO",
            "OUTPUT = ${outputShape.contentToString()}"
        )
    }

    private fun loadModelFile(): MappedByteBuffer {

        val fileDescriptor =
            context.assets.openFd(
                "MobileFaceNet.tflite"
            )

        val inputStream =
            fileDescriptor.createInputStream()

        val fileChannel =
            inputStream.channel

        return fileChannel.map(
            FileChannel.MapMode.READ_ONLY,
            fileDescriptor.startOffset,
            fileDescriptor.declaredLength
        )
    }

    fun printTensorInfo() {

        Log.d(
            "MODEL_INFO",
            "Input Type = ${
                interpreter.getInputTensor(0).dataType()
            }"
        )

        Log.d(
            "MODEL_INFO",
            "Output Type = ${
                interpreter.getOutputTensor(0).dataType()
            }"
        )
    }
    fun testInference() {

        try {

            val input =
                Array(2) {
                    Array(112) {
                        Array(112) {
                            FloatArray(3)
                        }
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
                "MODEL_TEST",
                "Inference Success"
            )

            Log.d(
                "MODEL_TEST",
                "First Value = ${output[0][0]}"
            )

        } catch (e: Exception) {

            Log.e(
                "MODEL_TEST",
                "Inference Failed",
                e
            )
        }
    }
    fun getInterpreter(): Interpreter {
        return interpreter
    }
}