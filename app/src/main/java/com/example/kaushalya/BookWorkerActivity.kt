package com.example.kaushalya

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import java.util.*

class BookWorkerActivity : AppCompatActivity() {

    private lateinit var btnDate: Button
    private lateinit var spinnerTime: Spinner
    private lateinit var etProblem: EditText
    private lateinit var btnConfirm: Button
    private lateinit var tvDate: TextView

    private var selectedDate = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_book_worker)

        btnDate = findViewById(R.id.btnDate)
        spinnerTime = findViewById(R.id.spinnerTime)
        etProblem = findViewById(R.id.etProblem)
        btnConfirm = findViewById(R.id.btnConfirm)
        tvDate = findViewById(R.id.tvDate)

        val timeSlots = arrayOf(
            "9 AM - 11 AM",
            "11 AM - 1 PM",
            "2 PM - 4 PM",
            "5 PM - 7 PM"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            timeSlots
        )

        spinnerTime.adapter = adapter

        btnDate.setOnClickListener {
            openDatePicker()
        }

        btnConfirm.setOnClickListener {

            val problem = etProblem.text.toString()

            if (selectedDate.isEmpty()) {
                Toast.makeText(this, "Select date", Toast.LENGTH_SHORT).show()
            }
            else if (problem.isEmpty()) {
                Toast.makeText(this, "Describe your problem", Toast.LENGTH_SHORT).show()
            }
            else {
                Toast.makeText(
                    this,
                    "Booking Confirmed Successfully",
                    Toast.LENGTH_LONG
                ).show()

                finish()
            }
        }
    }

    private fun openDatePicker() {
        val calendar = Calendar.getInstance()

        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        val dialog = DatePickerDialog(
            this,
            { _, y, m, d ->
                selectedDate = "$d/${m + 1}/$y"
                tvDate.text = "Selected Date: $selectedDate"
            },
            year,
            month,
            day
        )

        dialog.show()
    }
}