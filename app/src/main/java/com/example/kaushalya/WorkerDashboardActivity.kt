package com.example.kaushalya

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class WorkerDashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_worker_dashboard)

        findViewById<Button>(R.id.btnWorksForMe).setOnClickListener {
            startActivity(Intent(this, ViewJobRequestsActivity::class.java))
        }

        findViewById<Button>(R.id.btnProfileSettings).setOnClickListener {
            startActivity(Intent(this, UpdateProfileActivity::class.java))
        }
    }
}