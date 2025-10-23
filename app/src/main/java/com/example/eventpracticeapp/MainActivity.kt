package com.example.eventpracticeapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var nameInput: EditText
    private lateinit var ageInput: EditText
    private lateinit var submitButton: Button
    private lateinit var outputText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Bind views
        nameInput = findViewById(R.id.name_input)
        ageInput = findViewById(R.id.age_input)
        submitButton = findViewById(R.id.button_submit)
        outputText = findViewById(R.id.output_text)

        // Button Event Handler
        submitButton.setOnClickListener {
            val name = nameInput.text.toString().trim()
            val ageStr = ageInput.text.toString().trim()

            if (name.isEmpty() || ageStr.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            try {
                val age = ageStr.toInt()
                outputText.text = "Name: $name\nAge: $age"
            } catch (e: NumberFormatException) {
                Toast.makeText(this, "Invalid age. Please enter a number.", Toast.LENGTH_SHORT).show()
            }
        }
    }
}