package com.example.santepriceindex

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.*

class PriceWatchActivity : AppCompatActivity() {

    lateinit var database: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_price_watch)

        // UI references
        val onion = findViewById<TextView>(R.id.tvOnion)
        val tomato = findViewById<TextView>(R.id.tvTomato)
        val potato = findViewById<TextView>(R.id.tvPotato)
        val carrot = findViewById<TextView>(R.id.tvCarrot)
        val cabbage = findViewById<TextView>(R.id.tvCabbage)
        val beans = findViewById<TextView>(R.id.tvBeans)

        // Firebase reference
        database = FirebaseDatabase.getInstance()
            .getReference("vegetables")

        // Read and display mandi prices
        database.addValueEventListener(object : ValueEventListener {

            override fun onDataChange(snapshot: DataSnapshot) {

                val onionPrice =
                    snapshot.child("onion")
                        .getValue(Int::class.java) ?: 0

                val tomatoPrice =
                    snapshot.child("tomato")
                        .getValue(Int::class.java) ?: 0

                val potatoPrice =
                    snapshot.child("potato")
                        .getValue(Int::class.java) ?: 0

                onion.text = "Onion: ₹$onionPrice/kg"
                tomato.text = "Tomato: ₹$tomatoPrice/kg"
                potato.text = "Potato: ₹$potatoPrice/kg"

                carrot.text = "Carrot: Not Available"
                cabbage.text = "Cabbage: Not Available"
                beans.text = "Beans: Not Available"
            }

            override fun onCancelled(error: DatabaseError) {

                onion.text = "Error loading data"
            }
        })
    }
}