package com.example.facerecognitionapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import com.example.facerecognitionapp.DatasetInfoHelper

class SettingsActivity : ComponentActivity() {

    private lateinit var thresholdManager:
            ThresholdManager

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_settings
        )

        thresholdManager =
            ThresholdManager(this)

        val etThreshold =
            findViewById<EditText>(
                R.id.etThreshold
            )

        val btnSaveThreshold =
            findViewById<Button>(
                R.id.btnSaveThreshold
            )

        val btnHistory =
            findViewById<Button>(
                R.id.btnHistory
            )

        val tvPersons =
            findViewById<TextView>(
                R.id.tvPersons
            )

        val tvImages =
            findViewById<TextView>(
                R.id.tvImages
            )

        etThreshold.setText(
            thresholdManager
                .getThreshold()
                .toString()
        )

        val datasetInfoHelper =
            DatasetInfoHelper(this)

        tvPersons.text =
            "Total Persons = ${
                datasetInfoHelper.getTotalPersons()
            }"

        tvImages.text =
            "Total Images = ${
                datasetInfoHelper.getTotalImages()
            }"

        btnSaveThreshold.setOnClickListener {

            try {

                val threshold =
                    etThreshold.text
                        .toString()
                        .toFloat()

                thresholdManager
                    .saveThreshold(
                        threshold
                    )

                Toast.makeText(
                    this,
                    "Threshold Saved",
                    Toast.LENGTH_SHORT
                ).show()

            } catch (
                e: Exception
            ) {

                Toast.makeText(
                    this,
                    "Invalid Value",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        btnHistory.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    HistoryActivity::class.java
                )
            )
        }
    }
}