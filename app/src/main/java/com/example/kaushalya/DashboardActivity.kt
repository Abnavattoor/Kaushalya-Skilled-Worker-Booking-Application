package com.example.kaushalya

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class DashboardActivity : AppCompatActivity() {

    private lateinit var btnBookService: Button
    private lateinit var btnYourBookings: Button
    private lateinit var btnUpdateProfile: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        btnBookService = findViewById(R.id.btnBookService)
        btnYourBookings = findViewById(R.id.btnYourBookings)
        btnUpdateProfile = findViewById(R.id.btnUpdateProfile)

        btnBookService.setOnClickListener {
            startActivity(Intent(this, BookingActivity::class.java))
        }

        btnYourBookings.setOnClickListener {
            startActivity(Intent(this, YourBookingsActivity::class.java))
        }

        btnUpdateProfile.setOnClickListener {
            startActivity(Intent(this, UpdateProfileActivity::class.java))
        }
    }
}