package com.example.kaushalya

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class AcceptedJobsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_accepted_jobs)

        findViewById<Button>(R.id.btnEarnings).setOnClickListener {
            startActivity(Intent(this, EarningsActivity::class.java))
        }
    }
}