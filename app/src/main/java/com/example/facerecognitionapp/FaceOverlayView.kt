package com.example.facerecognitionapp

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Rect
import android.util.AttributeSet
import android.view.View

class FaceOverlayView(
    context: Context,
    attrs: AttributeSet? = null
) : View(context, attrs) {

    private val paint = Paint().apply {
        color = Color.WHITE
        style = Paint.Style.STROKE
        strokeWidth = 10f
        isAntiAlias = true
    }

    var faceRect: Rect? = null

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        faceRect?.let { rect ->

            val cornerLength = 50f

            // Top Left
            canvas.drawLine(
                rect.left.toFloat(),
                rect.top.toFloat(),
                rect.left + cornerLength,
                rect.top.toFloat(),
                paint
            )

            canvas.drawLine(
                rect.left.toFloat(),
                rect.top.toFloat(),
                rect.left.toFloat(),
                rect.top + cornerLength,
                paint
            )

            // Top Right
            canvas.drawLine(
                rect.right.toFloat(),
                rect.top.toFloat(),
                rect.right - cornerLength,
                rect.top.toFloat(),
                paint
            )

            canvas.drawLine(
                rect.right.toFloat(),
                rect.top.toFloat(),
                rect.right.toFloat(),
                rect.top + cornerLength,
                paint
            )

            // Bottom Left
            canvas.drawLine(
                rect.left.toFloat(),
                rect.bottom.toFloat(),
                rect.left + cornerLength,
                rect.bottom.toFloat(),
                paint
            )

            canvas.drawLine(
                rect.left.toFloat(),
                rect.bottom.toFloat(),
                rect.left.toFloat(),
                rect.bottom - cornerLength,
                paint
            )

            // Bottom Right
            canvas.drawLine(
                rect.right.toFloat(),
                rect.bottom.toFloat(),
                rect.right - cornerLength,
                rect.bottom.toFloat(),
                paint
            )

            canvas.drawLine(
                rect.right.toFloat(),
                rect.bottom.toFloat(),
                rect.right.toFloat(),
                rect.bottom - cornerLength,
                paint
            )
        }
    }
}