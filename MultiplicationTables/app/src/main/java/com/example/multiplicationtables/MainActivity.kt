package com.example.multiplicationtables

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // ربط العناصر من التصميم
        val tableNumberEditText = findViewById<TextInputEditText>(R.id.tableNumberEditText)
        val multiplyButton = findViewById<Button>(R.id.multiplyButton)

        multiplyButton.setOnClickListener {
            val inputText = tableNumberEditText.text.toString()

            if (inputText.isEmpty()) {
                Toast.makeText(this, "Please enter a number!", Toast.LENGTH_SHORT).show()
            } else {
                val tableNumber = inputText.toInt()

                val intent = Intent(this, MultiplicationTableActivity::class.java)
                intent.putExtra("tableNumber", tableNumber)
                startActivity(intent)
            }
        }
    }
}