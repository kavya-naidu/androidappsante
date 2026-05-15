package com.example.santepriceindex

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.*

class PriceBoardActivity : AppCompatActivity() {

    lateinit var database: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_price_board)

        val onion = findViewById<TextView>(R.id.tvBoardOnion)
        val tomato = findViewById<TextView>(R.id.tvBoardTomato)
        val potato = findViewById<TextView>(R.id.tvBoardPotato)

        // Read from priceBoard
        database = FirebaseDatabase.getInstance().getReference("priceBoard")

        database.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {

                if (snapshot.exists()) {

                    // 🔥 SAFE reading
                    val onionPrice = snapshot.child("onion").getValue(Double::class.java)
                    val tomatoPrice = snapshot.child("tomato").getValue(Double::class.java)
                    val potatoPrice = snapshot.child("potato").getValue(Double::class.java)

                    onion.text = "Onion: ₹${onionPrice ?: "--"}/kg"
                    tomato.text = "Tomato: ₹${tomatoPrice ?: "--"}/kg"
                    potato.text = "Potato: ₹${potatoPrice ?: "--"}/kg"

                } else {
                    onion.text = "No data"
                    tomato.text = ""
                    potato.text = ""
                }
            }

            override fun onCancelled(error: DatabaseError) {
                onion.text = "Error: ${error.message}"
            }
        })
    }
}