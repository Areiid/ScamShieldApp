package com.example.scamshield

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class HistoryActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_history)

        val views = listOf<TextView>(
            findViewById(R.id.txtHistoryOne),
            findViewById(R.id.txtHistoryTwo),
            findViewById(R.id.txtHistoryThree)
        )
        val history = ScanHistoryStore.get(this)
        views.forEachIndexed { index, view ->
            view.text = history.getOrNull(index) ?: getString(R.string.no_scan_history)
            view.visibility = if (index == 0 || index < history.size) android.view.View.VISIBLE else android.view.View.GONE
        }
    }
}
