package com.example.studentregistrationapp

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import java.util.*

class MainActivity : AppCompatActivity() {

    private lateinit var etId: EditText
    private lateinit var etName: EditText
    private lateinit var etEmail: EditText
    private lateinit var etPass: EditText
    private lateinit var etAge: EditText
    private lateinit var rgGender: RadioGroup
    private lateinit var cbFootball: CheckBox
    private lateinit var cbCricket: CheckBox
    private lateinit var cbBasketball: CheckBox
    private lateinit var cbBadminton: CheckBox
    private lateinit var spinnerCountry: Spinner
    private lateinit var btnDate: Button
    private lateinit var btnSubmit: Button
    private lateinit var btnReset: Button

    private var selectedDate: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etId = findViewById(R.id.etStudentId)
        etName = findViewById(R.id.etFullName)
        etEmail = findViewById(R.id.etEmail)
        etPass = findViewById(R.id.etPassword)
        etAge = findViewById(R.id.etAge)
        rgGender = findViewById(R.id.rgGender)
        cbFootball = findViewById(R.id.cbFootball)
        cbCricket = findViewById(R.id.cbCricket)
        cbBasketball = findViewById(R.id.cbBasketball)
        cbBadminton = findViewById(R.id.cbBadminton)
        spinnerCountry = findViewById(R.id.spinnerCountry)
        btnDate = findViewById(R.id.btnDatePicker)
        btnSubmit = findViewById(R.id.btnSubmit)
        btnReset = findViewById(R.id.btnReset)

        val countries = arrayOf("Bangladesh", "India", "USA", "UK", "Canada")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, countries)
        spinnerCountry.adapter = adapter

        btnDate.setOnClickListener {
            val calendar = Calendar.getInstance()
            val dialog = DatePickerDialog(
                this,
                { _, year, month, day ->
                    selectedDate = "$day/${month + 1}/$year"
                    btnDate.text = selectedDate
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            )

            dialog.datePicker.maxDate = System.currentTimeMillis()

            dialog.show()
        }

        btnSubmit.setOnClickListener { validateAndSubmit() }

        btnReset.setOnClickListener { resetForm() }
    }

    private fun validateAndSubmit() {
        val id = etId.text.toString()
        val name = etName.text.toString()
        val email = etEmail.text.toString()
        val pass = etPass.text.toString()
        val age = etAge.text.toString()
        val genderId = rgGender.checkedRadioButtonId

        if (id.isEmpty() || name.isEmpty() || email.isEmpty() || pass.isEmpty() ||
            age.isEmpty() || genderId == -1 || selectedDate.isEmpty()) {
            Toast.makeText(this, "Please complete all required fields", Toast.LENGTH_SHORT).show()
            return
        }

        if (age.toInt() <= 0) {
            Toast.makeText(this, "Age must be greater than 0", Toast.LENGTH_SHORT).show()
            return
        }

        if (!email.contains("@")) {
            Toast.makeText(this, "Email must contain '@'", Toast.LENGTH_SHORT).show()
            return
        }

        // Collect Sports
        val sports = mutableListOf<String>()
        if (cbFootball.isChecked) sports.add("Football")
        if (cbCricket.isChecked) sports.add("Cricket")
        if (cbBasketball.isChecked) sports.add("Basketball")
        if (cbBadminton.isChecked) sports.add("Badminton")

        val gender = findViewById<RadioButton>(genderId).text.toString()
        val country = spinnerCountry.selectedItem.toString()

        val toastMessage = """
            ID: $id
            Name: $name
            Gender: $gender
            Sports: ${sports.joinToString(", ")}
            Country: $country
            DOB: $selectedDate
        """.trimIndent()

        Toast.makeText(this, toastMessage, Toast.LENGTH_LONG).show()
    }

    private fun resetForm() {
        etId.text.clear()
        etName.text.clear()
        etEmail.text.clear()
        etPass.text.clear()
        etAge.text.clear()
        rgGender.clearCheck()
        cbFootball.isChecked = false
        cbCricket.isChecked = false
        cbBasketball.isChecked = false
        cbBadminton.isChecked = false
        spinnerCountry.setSelection(0)
        selectedDate = ""
        btnDate.text = "Select Date"
    }
}
