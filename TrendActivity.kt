package com.example.santepriceindex

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.*

class TrendActivity : AppCompatActivity() {

    lateinit var trendRef: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_trend)

        val onionTrend =
            findViewById<TextView>(R.id.tvOnionTrend)

        val tomatoTrend =
            findViewById<TextView>(R.id.tvTomatoTrend)

        val potatoTrend =
            findViewById<TextView>(R.id.tvPotatoTrend)

        // Firebase trends reference
        trendRef = FirebaseDatabase.getInstance()
            .getReference("trends")

        trendRef.addValueEventListener(object : ValueEventListener {

            override fun onDataChange(snapshot: DataSnapshot) {

                // Function to compare today and yesterday
                fun getTrend(item: String): String {

                    val today =
                        snapshot.child(item)
                            .child("today")
                            .getValue(Int::class.java) ?: 0

                    val yesterday =
                        snapshot.child(item)
                            .child("yesterday")
                            .getValue(Int::class.java) ?: 0

                    return when {

                        today > yesterday ->
                            "⬆ Increasing"

                        today < yesterday ->
                            "⬇ Decreasing"

                        else ->
                            "➡ Stable"
                    }
                }

                // Display trends
                onionTrend.text =
                    "Onion: ${getTrend("onion")}"

                tomatoTrend.text =
                    "Tomato: ${getTrend("tomato")}"

                potatoTrend.text =
                    "Potato: ${getTrend("potato")}"
            }

            override fun onCancelled(error: DatabaseError) {

                onionTrend.text = "Error loading trends"
            }
        })
    }
}