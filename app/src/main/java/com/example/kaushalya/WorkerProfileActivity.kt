package com.example.kaushalya

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class WorkerProfileActivity : AppCompatActivity() {

    private lateinit var etName: EditText
    private lateinit var etPhone: EditText
    private lateinit var etWorkType: EditText
    private lateinit var btnSaveProfile: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Make sure this layout file exists
        setContentView(R.layout.activity_worker_profile)

        etName = findViewById(R.id.etName)
        etPhone = findViewById(R.id.etPhone)
        etWorkType = findViewById(R.id.etWorkType)
        btnSaveProfile = findViewById(R.id.btnSaveProfile)

        btnSaveProfile.setOnClickListener {
            val name = etName.text.toString()
            val phone = etPhone.text.toString()
            val workType = etWorkType.text.toString()

            Toast.makeText(
                this,
                "Profile Updated Successfully",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}