package com.example.kaushalya

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class BookingConfirmationActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_booking_confirmation)

        val txtStatus = findViewById<TextView>(R.id.txtStatus)

        val worker = intent.getStringExtra("worker")
        val date = intent.getStringExtra("date")
        val time = intent.getStringExtra("time")
        val problem = intent.getStringExtra("problem")

        txtStatus.text = "Booking your service ⏳"

        Handler(Looper.getMainLooper()).postDelayed({

            txtStatus.text = "✅ Booking Successful!"

            Handler(Looper.getMainLooper()).postDelayed({

                val intent = Intent(
                    this,
                    YourBookingsActivity::class.java
                )

                intent.putExtra("worker", worker)
                intent.putExtra("date", date)
                intent.putExtra("time", time)
                intent.putExtra("problem", problem)

                startActivity(intent)
                finish()

            }, 2000)

        }, 5000)
    }
}