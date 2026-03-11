package com.example.radiobutton

import android.graphics.Color
import android.os.Bundle
import android.widget.RadioGroup
import androidx.appcompat.app.AppCompatActivity
import android.widget.LinearLayout

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val radioGroup = findViewById<RadioGroup>(R.id.radioGroup)
        val mainLayout = findViewById<LinearLayout>(R.id.mainLayout)

        radioGroup.setOnCheckedChangeListener { _, checkedId ->

            when (checkedId) {

                R.id.radioRed -> {
                    mainLayout.setBackgroundColor(Color.RED)
                }

                R.id.radioGreen -> {
                    mainLayout.setBackgroundColor(Color.GREEN)
                }

                R.id.radioBlue -> {
                    mainLayout.setBackgroundColor(Color.BLUE)
                }
            }
        }
    }
}