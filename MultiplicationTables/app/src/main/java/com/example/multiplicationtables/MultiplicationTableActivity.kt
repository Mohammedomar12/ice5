package com.example.multiplicationtables

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MultiplicationTableActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_multiplication_table)

        val tableNumber = intent.getIntExtra("tableNumber", 1)

        val titleTextView = findViewById<TextView>(R.id.titleTextView)
        val resultTextView = findViewById<TextView>(R.id.multiplicationTableTextView)
        val backButton = findViewById<Button>(R.id.backButton)

        titleTextView.text = "$tableNumber × Table"

        var tableDisplay = ""
        var counter = 1

        while (counter <= 20) {
            val answer = tableNumber * counter
            tableDisplay += "$tableNumber × $counter = $answer\n"
            counter++
        }

        resultTextView.text = tableDisplay

        backButton.setOnClickListener {
            finish()
        }
    }
}