package com.example.scamshield

import android.content.Context
import java.text.DateFormat
import java.util.Date

object ScanHistoryStore {
    private const val PREFS = "scamshield_history"
    private const val KEY = "items"
    private const val SEPARATOR = "\u001E"

    fun add(context: Context, content: String, level: String) {
        val preview = content.replace("\n", " ").take(55)
        val time = DateFormat.getDateTimeInstance(DateFormat.SHORT, DateFormat.SHORT).format(Date())
        val item = "$level • $preview\n$time"
        val updated = (listOf(item) + get(context)).take(3)
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit().putString(KEY, updated.joinToString(SEPARATOR)).apply()
    }

    fun get(context: Context): List<String> = context
        .getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        .getString(KEY, "").orEmpty()
        .split(SEPARATOR)
        .filter { it.isNotBlank() }
}
