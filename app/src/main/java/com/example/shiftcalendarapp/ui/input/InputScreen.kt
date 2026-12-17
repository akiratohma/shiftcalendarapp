package com.example.shiftcalendarapp.ui.input

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.material3.Text
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.ui.text.input.KeyboardType
import java.time.LocalDateTime
import com.example.shiftcalendarapp.domain.Shift
import java.time.LocalDate

@Composable
fun InputScreen(onAdd: (Shift) -> Unit) {
    var wage by remember { mutableStateOf("") }
    var shiftDate by remember { mutableStateOf<LocalDate?>(null) }
    var startTime by remember { mutableStateOf("") }
    var endTime by remember { mutableStateOf("") }
    var breakMinutes by remember { mutableStateOf("") }


    Column {
        TextField(
            value = wage,
            onValueChange = { wage = it },
            label = { Text("時給") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )
        Text("入力中: $wage")

        TextField(
            value = startTime,
            onValueChange = { startTime = it },
            label = { Text("開始時刻") }
        )
        Text("入力中: $startTime")

        TextField(
            value = endTime,
            onValueChange = { endTime = it },
            label = { Text("終了時刻") }
        )
        Text("入力中: $endTime")

        TextField(
            value = breakMinutes,
            onValueChange = { breakMinutes = it },
            label = { Text("休憩時間") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )
        Text("入力中: $breakMinutes")

        DateTimePickers(shiftDate, {shiftDate = it})

        Button(onClick = {
            // 入力値を数値に変換して Shift を作り、onAdd(shift) を呼ぶ
            val wageInt = wage.toIntOrNull()
            val breakInt = breakMinutes.toIntOrNull()

            if (wageInt != null && breakInt != null) {
                val shift = Shift(
                    id = System.currentTimeMillis(),
                    start = LocalDateTime.of(2026, 1, 1, 17, 0),
                    end = LocalDateTime.of(2026, 1, 1, 23, 0),
                    breakMinutes = breakInt,
                    hourlyWage = wageInt
                )
                onAdd(shift)
            }
        }) {
            Text("追加")
        }
    }
}
