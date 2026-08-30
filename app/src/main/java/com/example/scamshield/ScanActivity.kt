package com.example.scamshield

import android.os.Bundle
import android.content.Intent
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ScanActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_scan)

        val contentInput = findViewById<EditText>(R.id.editScamContent)
        findViewById<android.view.View>(R.id.btnScan).setOnClickListener {
            val content = contentInput.text.toString().trim()
            if (content.isBlank()) {
                contentInput.error = getString(R.string.content_required)
                return@setOnClickListener
            }

            val result = ScamAnalyzer.analyze(content)
            ScanHistoryStore.add(this, content, result.level)
            startActivity(Intent(this, ResultActivity::class.java).apply {
                putExtra(ResultActivity.EXTRA_LEVEL, result.level)
                putExtra(ResultActivity.EXTRA_MESSAGE, result.message)
            })
        }
    }
}
