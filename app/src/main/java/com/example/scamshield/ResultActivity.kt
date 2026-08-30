package com.example.scamshield

import android.os.Bundle
import android.content.Intent
import android.graphics.Color
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val level = intent.getStringExtra(EXTRA_LEVEL) ?: "UNKNOWN"
        val message = intent.getStringExtra(EXTRA_MESSAGE) ?: getString(R.string.unavailable_result)
        val color = when (level) {
            "HIGH RISK" -> Color.rgb(183, 28, 28)
            "MEDIUM RISK" -> Color.rgb(245, 124, 0)
            else -> Color.rgb(46, 125, 50)
        }
        findViewById<TextView>(R.id.txtRiskLevel).apply {
            text = level
            setTextColor(color)
        }
        findViewById<TextView>(R.id.txtResultMessage).text = message
        findViewById<android.view.View>(R.id.btnScanAnother).setOnClickListener {
            startActivity(Intent(this, ScanActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            })
            finish()
        }
    }

    companion object {
        const val EXTRA_LEVEL = "risk_level"
        const val EXTRA_MESSAGE = "result_message"
    }
}
