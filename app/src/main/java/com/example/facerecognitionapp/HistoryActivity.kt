package com.example.facerecognitionapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity

class HistoryActivity : ComponentActivity() {

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_history
        )

        val historyManager =
            RecognitionHistoryManager(this)

        val tvHistory =
            findViewById<TextView>(
                R.id.tvHistory
            )

        val btnClearHistory =
            findViewById<Button>(
                R.id.btnClearHistory
            )

        tvHistory.text =
            historyManager.getHistory()

        btnClearHistory.setOnClickListener {

            historyManager.clearHistory()

            tvHistory.text = ""

            Toast.makeText(
                this,
                "History Cleared",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}