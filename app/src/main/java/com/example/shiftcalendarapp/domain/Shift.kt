package com.example.shiftcalendarapp.domain

import java.time.Duration
import java.time.LocalDateTime

data class Shift(
    val id: Long,
    val start: LocalDateTime,
    val end: LocalDateTime,
    val breakMinutes: Int,
    val hourlyWage: Int,
    val premium: NightPremium = NightPremium()
) {
    init {
        require(start < end) {"終了は開始後にしてください"}
        require(breakMinutes >= 0) {"負の休憩時間になっています"}
        val length: Duration = Duration.between(start, end)
        val minutes: Long = length.toMinutes()
        require(minutes > breakMinutes) {"休憩時間が労働時間以上です"}
        require(hourlyWage > 0) {"時給は一円以上にしてください"}

    }
}
