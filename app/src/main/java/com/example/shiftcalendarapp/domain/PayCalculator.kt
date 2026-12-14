package com.example.shiftcalendarapp.domain

class PayCalculator {
    fun calc(shift: Shift):Int {
        var points:  Int = 0
        var  current = shift.start

        while ( current < shift.end) {
            points += if(current.hour >= shift.premium.start || current.hour < shift.premium.end) {
                100 + shift.premium.rate
            }else {
                100
            }
            current = current.plusMinutes(1)
        }
        val salary = shift.hourlyWage * (points - shift.breakMinutes * 100) / (60 * 100)
        //val length: Duration = Duration.between(shift.start, shift.end)
        //val minutes: Int = length.toMinutes().toInt() - shift.breakMinutes
        //salary= hourlyWage * minutes / 60
        return salary
    }
}