package com.example.scamshield

import android.os.Bundle
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ReportActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_report)

        val scamType = findViewById<EditText>(R.id.editScamType)
        val contact = findViewById<EditText>(R.id.editContactInfo)
        val details = findViewById<EditText>(R.id.editScamDetails)
        findViewById<android.view.View>(R.id.btnSubmitReport).setOnClickListener {
            if (scamType.text.isBlank()) {
                scamType.error = getString(R.string.scam_type_required)
                return@setOnClickListener
            }
            if (details.text.isBlank()) {
                details.error = getString(R.string.details_required)
                return@setOnClickListener
            }
            Toast.makeText(this, R.string.report_saved, Toast.LENGTH_LONG).show()
            scamType.text.clear()
            contact.text.clear()
            details.text.clear()
        }
    }
}
