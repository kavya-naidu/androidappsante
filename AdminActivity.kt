package com.example.santepriceindex

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.FirebaseDatabase

class AdminActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin)

        val etOnion = findViewById<EditText>(R.id.etOnion)
        val etTomato = findViewById<EditText>(R.id.etTomato)
        val etPotato = findViewById<EditText>(R.id.etPotato)

        val btnUpdate = findViewById<Button>(R.id.btnUpdate)

        val vegRef = FirebaseDatabase.getInstance()
            .getReference("vegetables")

        val trendRef = FirebaseDatabase.getInstance()
            .getReference("trends")

        btnUpdate.setOnClickListener {

            val onionPrice =
                etOnion.text.toString().toIntOrNull() ?: 0

            val tomatoPrice =
                etTomato.text.toString().toIntOrNull() ?: 0

            val potatoPrice =
                etPotato.text.toString().toIntOrNull() ?: 0

            // ONION
            vegRef.child("onion").get()
                .addOnSuccessListener {

                    val oldPrice =
                        it.getValue(Int::class.java) ?: 0

                    trendRef.child("onion")
                        .child("yesterday")
                        .setValue(oldPrice)

                    trendRef.child("onion")
                        .child("today")
                        .setValue(onionPrice)

                    vegRef.child("onion")
                        .setValue(onionPrice)
                }

            // TOMATO
            vegRef.child("tomato").get()
                .addOnSuccessListener {

                    val oldPrice =
                        it.getValue(Int::class.java) ?: 0

                    trendRef.child("tomato")
                        .child("yesterday")
                        .setValue(oldPrice)

                    trendRef.child("tomato")
                        .child("today")
                        .setValue(tomatoPrice)

                    vegRef.child("tomato")
                        .setValue(tomatoPrice)
                }

            // POTATO
            vegRef.child("potato").get()
                .addOnSuccessListener {

                    val oldPrice =
                        it.getValue(Int::class.java) ?: 0

                    trendRef.child("potato")
                        .child("yesterday")
                        .setValue(oldPrice)

                    trendRef.child("potato")
                        .child("today")
                        .setValue(potatoPrice)

                    vegRef.child("potato")
                        .setValue(potatoPrice)
                }

            Toast.makeText(
                this,
                "Prices Updated Successfully",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}