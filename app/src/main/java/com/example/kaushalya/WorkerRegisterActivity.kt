package com.example.kaushalya

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class WorkerRegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_worker_register)

        val spinner = findViewById<Spinner>(R.id.spinnerJobs)

        val jobs = arrayOf(
            "Plumber",
            "Electrician",
            "Carpenter",
            "Painter",
            "Mason"
        )

        spinner.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            jobs
        )
    }
}