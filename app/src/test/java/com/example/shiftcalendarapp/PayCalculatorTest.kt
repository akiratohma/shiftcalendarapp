package com.example.shiftcalendarapp

import com.example.shiftcalendarapp.domain.PayCalculator
import com.example.shiftcalendarapp.domain.Shift
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test
import java.time.LocalDateTime

class PayCalculatorTest {
    @Test
    fun `17時から23時で休憩45分なら6600円`() {
        val shift = Shift(
            100,
            LocalDateTime.of(2026, 1, 1, 17, 0),
            LocalDateTime.of(2026, 1, 1, 23, 0),
            45,
            hourlyWage = 1200
        )
        // 時給1200円で計算する
        val payment = PayCalculator()
        val result = payment.calc(shift)
        assertEquals(6600, result)
    }

    @Test
    fun `22時から翌2時は全部深夜で6000円`() {
        // 22:00~2:00のShift
        val shift = Shift(
            100,
            LocalDateTime.of(2026, 1, 1, 22, 0),
            LocalDateTime.of(2026, 1, 2, 2, 0),
            0,
            hourlyWage = 1200
        )

        val payment = PayCalculator()
        val result = payment.calc(shift)
        assertEquals(6000, result)
    }


    @Test
    fun `深夜は5時で終わるので4時から6時は2700円`() {
        // 4:00~6:00のShift
        val shift = Shift(
            100,
            LocalDateTime.of(2026, 1, 1, 4, 0),
            LocalDateTime.of(2026, 1, 1, 6, 0),
            0,
            hourlyWage = 1200
        )

        val payment = PayCalculator()
        val result = payment.calc(shift)
        assertEquals(2700, result)
    }

    @Test
    fun `休憩が勤務時間以上なら例外`() {
        val exception = assertThrows(IllegalArgumentException::class.java) {
            val shift = Shift(
                100,
                LocalDateTime.of(2026, 1, 1, 4, 0),
                LocalDateTime.of(2026, 1, 1, 6, 0),
                1000,
                hourlyWage = 1200
            )
        }


        assertEquals("休憩時間が労働時間以上です", exception.message)
    }

}