package com.example.kaushalya

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class ServiceWorkersActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_service_workers)

        val btn1 = findViewById<Button>(R.id.btnBookWorker)
        val btn2 = findViewById<Button>(R.id.btnBookWorker2)
        val btn3 = findViewById<Button>(R.id.btnBookWorker3)

        btn1.setOnClickListener {
            openBookingScreen()
        }

        btn2.setOnClickListener {
            openBookingScreen()
        }

        btn3.setOnClickListener {
            openBookingScreen()
        }
    }

    private fun openBookingScreen() {
        val intent = Intent(this, BookingActivity::class.java)
        startActivity(intent)
    }
}