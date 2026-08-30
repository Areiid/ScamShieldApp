package com.example.scamshield

import org.junit.Test

import org.junit.Assert.*

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class ExampleUnitTest {
    @Test
    fun detectsHighRiskContent() {
        val result = ScamAnalyzer.analyze("Urgent! You won a prize. Click here and send money now.")
        assertEquals("HIGH RISK", result.level)
    }

    @Test
    fun detectsMediumRiskContent() {
        val result = ScamAnalyzer.analyze("Please verify your account today.")
        assertEquals("MEDIUM RISK", result.level)
    }

    @Test
    fun identifiesLowRiskContent() {
        val result = ScamAnalyzer.analyze("Dinner is ready at six tonight.")
        assertEquals("LOW RISK", result.level)
    }
}
