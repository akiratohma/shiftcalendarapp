package com.example.shiftcalendarapp.domain

class PayCalculator {
    fun calc(shift: Shift, hourlyWage: Int, premium: NightPremium = NightPremium()):Int {
        var points:  Int = 0
        var  current = shift.start
        while ( current < shift.end) {
            if(current.hour >= premium.start || current.hour < premium.end) {
                points += (100 + premium.rate)
            }
            else {
                points += 100
            }
            current = current.plusMinutes(1)
        }
        val salary = hourlyWage * points / (60 * 100 )
        return salary
    }
}