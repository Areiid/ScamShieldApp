package com.example.scamshield

data class ScanResult(val level: String, val message: String)

object ScamAnalyzer {
    private val warningTerms = listOf(
        "urgent", "act now", "immediately", "verify your account", "password",
        "security code", "gift card", "wire transfer", "crypto", "bitcoin",
        "you won", "winner", "prize", "lottery", "click here", "limited time",
        "account suspended", "bank account", "social security", "send money"
    )

    fun analyze(content: String): ScanResult {
        val normalized = content.lowercase()
        var score = warningTerms.count { normalized.contains(it) }
        if (Regex("https?://|www\\.").containsMatchIn(normalized)) score++
        if (Regex("\\b\\d{6}\\b").containsMatchIn(normalized)) score++
        if (Regex("[$£€]\\s?\\d+").containsMatchIn(normalized)) score++

        return when {
            score >= 3 -> ScanResult("HIGH RISK", "Several common scam warning signs were found. Do not reply, click links, share codes, or send money.")
            score >= 1 -> ScanResult("MEDIUM RISK", "Some suspicious language was found. Verify the sender through an official phone number or website before acting.")
            else -> ScanResult("LOW RISK", "No common scam warning signs were detected, but automated checks cannot guarantee that content is safe.")
        }
    }
}
