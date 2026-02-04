package com.example.exercise_2

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.exercise_2.R

class MainActivity : AppCompatActivity() {

    private var count = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val tvCount : TextView = findViewById(R.id.tvCount)
        val btnCheckIn = findViewById<Button>(R.id.btnCheckIn)
        val btnCheckOut = findViewById<Button>(R.id.btnCheckOut)

        val prefs = getSharedPreferences("TechLoungePrefs", Context.MODE_PRIVATE)
        count = prefs.getInt("student_count", 0)
        tvCount.text = "Students Inside: $count"

        btnCheckIn.setOnClickListener {
            count++
            prefs.edit().putInt("student_count", count).apply()
            tvCount.text = "Students Inside: $count"
        }

        btnCheckOut.setOnClickListener {
            if (count > 0) {
                count--
                prefs.edit().putInt("student_count", count).apply()
                tvCount.text = "Students Inside: $count"
            }
        }
    }
}
