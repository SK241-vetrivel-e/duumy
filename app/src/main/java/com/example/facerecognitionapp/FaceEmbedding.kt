package com.example.facerecognitionapp

data class FaceEmbedding(
    val personName: String,
    val embedding: FloatArray
)