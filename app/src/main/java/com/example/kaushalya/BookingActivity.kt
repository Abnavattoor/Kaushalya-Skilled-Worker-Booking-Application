package com.example.kaushalya

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.FirebaseDatabase
import java.util.*

class BookingActivity : AppCompatActivity() {

    private lateinit var spinnerWorker: Spinner
    private lateinit var etDescription: EditText
    private lateinit var btnDate: Button
    private lateinit var spinnerTime: Spinner
    private lateinit var btnConfirm: Button

    private var selectedDate = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_booking)

        spinnerWorker = findViewById(R.id.spinnerWorker)
        etDescription = findViewById(R.id.etDescription)
        btnDate = findViewById(R.id.btnDate)
        spinnerTime = findViewById(R.id.spinnerTime)
        btnConfirm = findViewById(R.id.btnConfirm)

        // Worker types
        val workers = arrayOf(
            "Plumber",
            "Electrician",
            "Carpenter",
            "Painter",
            "Cleaner"
        )

        val workerAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            workers
        )

        spinnerWorker.adapter = workerAdapter

        // Time slots
        val timeSlots = arrayOf(
            "7 AM",
            "8 AM",
            "9 AM",
            "10 AM",
            "11 AM",
            "12 PM",
            "1 PM",
            "2 PM",
            "3 PM",
            "4 PM",
            "5 PM",
            "6 PM"
        )

        val timeAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            timeSlots
        )

        spinnerTime.adapter = timeAdapter

        // Calendar popup
        btnDate.setOnClickListener {
            val calendar = Calendar.getInstance()

            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            val datePicker = DatePickerDialog(
                this,
                { _, y, m, d ->
                    selectedDate = "$d/${m + 1}/$y"
                    btnDate.text = selectedDate
                },
                year,
                month,
                day
            )

            datePicker.show()
        }

        // Save booking to Firebase
        btnConfirm.setOnClickListener {

            val workerType = spinnerWorker.selectedItem.toString()
            val description = etDescription.text.toString()
            val time = spinnerTime.selectedItem.toString()

            if (description.isEmpty() || selectedDate.isEmpty()) {
                Toast.makeText(
                    this,
                    "Fill all details",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val database = FirebaseDatabase.getInstance()
                .getReference("bookings")

            val bookingId = database.push().key!!

            val bookingData = HashMap<String, String>()
            bookingData["workerType"] = workerType
            bookingData["description"] = description
            bookingData["date"] = selectedDate
            bookingData["time"] = time
            bookingData["status"] = "Booked"

            database.child(bookingId)
                .setValue(bookingData)
                .addOnSuccessListener {

                    startActivity(
                        Intent(
                            this,
                            BookingConfirmationActivity::class.java
                        )
                    )
                }
        }
    }
}