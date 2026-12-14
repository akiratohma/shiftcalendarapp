package com.example.shiftcalendarapp

import com.example.shiftcalendarapp.domain.PayCalculator
import com.example.shiftcalendarapp.domain.Shift
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDateTime

class PayCalculatorTest {
    @Test
    fun nonBreakCalc() {
        // 17:00〜21:30のShift
        val shift = Shift(
            100,
            LocalDateTime.of(2026, 1, 1, 17, 0),
            LocalDateTime.of(2026, 1, 1, 23, 0),
            45,
            hourlyWage = 1200
        )
        // 時給1200円で計算する
        val payment =  PayCalculator()
        val result = payment.calc(shift)
        assertEquals(6600, result)
    }
}