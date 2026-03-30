package com.example.strawberryconverter

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val inputKg = findViewById<EditText>(R.id.inputKg)
        val tombol = findViewById<Button>(R.id.btnConvert)
        val hasil = findViewById<TextView>(R.id.resultText)

        tombol.setOnClickListener {

            val kg = inputKg.text.toString().toDoubleOrNull()

            if (kg != null) {

                val gram = kg * 1000
                val ons = kg * 10
                val pound = kg * 2.20462

                hasil.text = "🍓 Gram: $gram g\n🍓 Ons: $ons ons\n🍓 Pound: %.2f lb".format(pound)

            } else {
                hasil.text = "Input tidak valid!"
            }
        }
    }
