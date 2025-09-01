package com.example.lab_week_01_87631_alifnurfaiz

import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        supportActionBar?.title = "LAB WEEK 1 ALIF"

        val nameDisplay = findViewById<TextView>(R.id.name_display)
        val nameSubmit = findViewById<Button>(R.id.name_submit)
        val nameInput = findViewById<TextInputEditText>(R.id.name_input)
        val studentInput = findViewById<TextInputEditText>(R.id.student_input)

        nameSubmit.setOnClickListener {
            val inputName = nameInput.text?.toString()?.trim() ?: ""
            val inputStudent = studentInput.text?.toString()?.trim() ?: ""

            when {
                inputName.isEmpty() -> {
                    showToast(getString(R.string.name_empty))
                }
                inputStudent.length != 11 -> {
                    showToast(getString(R.string.student_invalid))
                }
                else -> {
                    nameDisplay.text =
                        "${getString(R.string.name_greet)} $inputName\n${getString(R.string.student_greet)} $inputStudent"
                }
            }
        }
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).apply {
            setGravity(Gravity.CENTER, 0, 0)
            show()
        }
    }
}
