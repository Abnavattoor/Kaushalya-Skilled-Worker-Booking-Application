package com.example.kaushalya

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class YourBookingsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_your_bookings)

        val txtBookingDetails = findViewById<TextView>(R.id.txtBookingDetails)

        val worker = intent.getStringExtra("worker")
        val date = intent.getStringExtra("date")
        val time = intent.getStringExtra("time")
        val problem = intent.getStringExtra("problem")

        txtBookingDetails.text = """
            
            Booking Details
            
            Worker: $worker
            
            Date: $date
            
            Time: $time
            
            Problem: $problem
            
            Status: Confirmed ✅
            
        """.trimIndent()
    }
}