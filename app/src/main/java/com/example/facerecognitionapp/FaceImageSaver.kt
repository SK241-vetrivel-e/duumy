package com.example.facerecognitionapp

import android.content.ContentValues
import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.os.Environment
import android.provider.MediaStore
import android.util.Log
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class FaceImageSaver {

    fun saveBitmap(
        bitmap: Bitmap,
        file: File
    ) {

        Log.d(
            "SAVE_IMAGE",
            "saveBitmap called"
        )

        Log.d(
            "SAVE_IMAGE",
            "Width=${bitmap.width} Height=${bitmap.height}"
        )

        val outputStream =
            FileOutputStream(file)

        bitmap.compress(
            Bitmap.CompressFormat.JPEG,
            100,
            outputStream
        )

        outputStream.flush()
        outputStream.close()
    }

    fun saveToPhoneGallery(
        context: Context,
        bitmap: Bitmap,
        fileName: String
    ) {

        val values = ContentValues().apply {

            put(
                MediaStore.Images.Media.DISPLAY_NAME,
                fileName
            )

            put(
                MediaStore.Images.Media.MIME_TYPE,
                "image/jpeg"
            )

            put(
                MediaStore.Images.Media.RELATIVE_PATH,
                Environment.DIRECTORY_PICTURES +
                        "/FaceRecognitionApp"
            )
        }

        val uri =
            context.contentResolver.insert(
                MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
                values
            )

        uri?.let {

            context.contentResolver
                .openOutputStream(it)
                ?.use { outputStream ->

                    bitmap.compress(
                        Bitmap.CompressFormat.JPEG,
                        100,
                        outputStream
                    )
                }

            Log.d(
                "PHONE_GALLERY",
                "Saved to Phone Gallery: $fileName"
            )
        }
    }

    fun addNameToBitmap(
        bitmap: Bitmap,
        personName: String
    ): Bitmap {

        val mutableBitmap =
            bitmap.copy(
                Bitmap.Config.ARGB_8888,
                true
            )

        val canvas =
            Canvas(mutableBitmap)

        val paint =
            Paint()

        paint.color =
            Color.WHITE

        paint.textSize =
            22f

        paint.isAntiAlias =
            true

        paint.setShadowLayer(
            3f,
            1f,
            1f,
            Color.BLACK
        )

        val currentTime =
            SimpleDateFormat(
                "dd.MM.yyyy - HH:mm",
                Locale.getDefault()
            ).format(
                Date()
            )

        canvas.drawText(
            personName,
            15f,
            (mutableBitmap.height - 45).toFloat(),
            paint
        )

        canvas.drawText(
            currentTime,
            15f,
            (mutableBitmap.height - 15).toFloat(),
            paint
        )

        return mutableBitmap
    }
}