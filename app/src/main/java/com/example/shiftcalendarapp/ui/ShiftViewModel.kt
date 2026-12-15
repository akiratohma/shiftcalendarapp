package com.example.shiftcalendarapp.ui

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.shiftcalendarapp.domain.Shift

class ShiftViewModel : ViewModel(){
    val items = mutableStateListOf<Shift>()

    fun addShift(shift: Shift) {
        items.add(shift)
    }

}