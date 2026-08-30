package com.example.scamshield

import android.os.Bundle
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<android.view.View>(R.id.btnScanContent).setOnClickListener {
            startActivity(Intent(this, ScanActivity::class.java))
        }
        findViewById<android.view.View>(R.id.btnScanHistory).setOnClickListener {
            startActivity(Intent(this, HistoryActivity::class.java))
        }
        findViewById<android.view.View>(R.id.btnSafetyTips).setOnClickListener {
            startActivity(Intent(this, TipsActivity::class.java))
        }
        findViewById<android.view.View>(R.id.btnReportScam).setOnClickListener {
            startActivity(Intent(this, ReportActivity::class.java))
        }
    }
}
