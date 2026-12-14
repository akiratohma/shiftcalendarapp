package com.example.shiftcalendarapp.domain

import java.time.Duration

class PayCalculator {
    fun calc(shift: Shift, hourlyWage: Int):Int {
        val length: Duration = Duration.between(shift.start, shift.end)
        val minutes: Int = length.toMinutes().toInt() - shift.breakMinutes
        val salary: Int = hourlyWage * minutes / 60
        return salary
    }
}