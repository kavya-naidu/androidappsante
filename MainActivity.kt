package com.example.santepriceindex

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Connect XML
        setContentView(R.layout.activity_main)

        // Calculator Button
        val btnCalculator = findViewById<Button>(R.id.btnCalculator)

        btnCalculator.setOnClickListener {
            startActivity(Intent(this, CalculatorActivity::class.java))
        }

        // Price Watch Button
        val btnPriceWatch = findViewById<Button>(R.id.btnPriceWatch)

        btnPriceWatch.setOnClickListener {
            startActivity(Intent(this, PriceWatchActivity::class.java))
        }

        // Price Board Button
        val btnPriceBoard = findViewById<Button>(R.id.btnPriceBoard)

        btnPriceBoard.setOnClickListener {
            startActivity(Intent(this, PriceBoardActivity::class.java))
        }

        // Trend Button
        val btnTrend = findViewById<Button>(R.id.btnTrend)

        btnTrend.setOnClickListener {
            startActivity(Intent(this, TrendActivity::class.java))
        }
        val btnAdmin = findViewById<Button>(R.id.btnAdmin)

        btnAdmin.setOnClickListener {
            startActivity(Intent(this, AdminActivity::class.java))
        }
    }
}