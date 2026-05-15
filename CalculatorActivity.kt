package com.example.santepriceindex

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.*

class CalculatorActivity : AppCompatActivity() {

    lateinit var database: DatabaseReference
    lateinit var priceBoardRef: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_calculator)

        val transport = findViewById<EditText>(R.id.etTransport)
        val margin = findViewById<EditText>(R.id.etMargin)
        val result = findViewById<TextView>(R.id.tvResult)
        val btn = findViewById<Button>(R.id.btnCalculate)

        // Firebase references
        database = FirebaseDatabase.getInstance().getReference("vegetables")
        priceBoardRef = FirebaseDatabase.getInstance().getReference("priceBoard")

        btn.setOnClickListener {

            val t = transport.text.toString().toDoubleOrNull() ?: 0.0
            val m = margin.text.toString().toDoubleOrNull() ?: 0.0

            database.addListenerForSingleValueEvent(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {

                    val onionBase = snapshot.child("onion").getValue(Double::class.java) ?: 0.0
                    val tomatoBase = snapshot.child("tomato").getValue(Double::class.java) ?: 0.0
                    val potatoBase = snapshot.child("potato").getValue(Double::class.java) ?: 0.0

                    val onionFinal = (onionBase + t) * (1 + m / 100)
                    val tomatoFinal = (tomatoBase + t) * (1 + m / 100)
                    val potatoFinal = (potatoBase + t) * (1 + m / 100)

                    // Show result
                    result.text = """
                        Onion: ₹%.2f
                        Tomato: ₹%.2f
                        Potato: ₹%.2f
                    """.format(onionFinal, tomatoFinal, potatoFinal)

                    // 🔥 SAVE TO FIREBASE (THIS IS THE MAIN FIX)
                    priceBoardRef.child("onion").setValue(onionFinal)
                    priceBoardRef.child("tomato").setValue(tomatoFinal)
                    priceBoardRef.child("potato").setValue(potatoFinal)

                    Toast.makeText(this@CalculatorActivity, "Saved to Price Board", Toast.LENGTH_SHORT).show()
                }

                override fun onCancelled(error: DatabaseError) {
                    result.text = "Error fetching data"
                }
            })
        }
    }
}