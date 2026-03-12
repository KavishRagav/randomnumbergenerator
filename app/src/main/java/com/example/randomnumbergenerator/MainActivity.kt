package com.example.randomnumbergenerator

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editMin = findViewById<EditText>(R.id.editMin)
        val editMax = findViewById<EditText>(R.id.editMax)
        val btnGenerate = findViewById<Button>(R.id.btnGenerate)
        val txtResult = findViewById<TextView>(R.id.txtResult)

        btnGenerate.setOnClickListener {

            val minValue = editMin.text.toString()
            val maxValue = editMax.text.toString()

            if (minValue.isNotEmpty() && maxValue.isNotEmpty()) {

                val min = minValue.toInt()
                val max = maxValue.toInt()

                if (min < max) {

                    val randomNumber = Random.nextInt(min, max + 1)
                    txtResult.text = "Random Number: $randomNumber"

                } else {
                    txtResult.text = "Minimum must be less than Maximum"
                }

            } else {
                txtResult.text = "Please enter both values"
            }
        }
    }
}