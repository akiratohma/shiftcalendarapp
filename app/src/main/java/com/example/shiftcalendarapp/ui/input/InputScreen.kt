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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.text.input.KeyboardType
import com.example.shiftcalendarapp.domain.Shift
import java.time.LocalDate
import java.time.LocalTime

@Composable
fun InputScreen(onAdd: (Shift) -> Unit) {
    var wage by remember { mutableStateOf("") }
    var shiftDate by remember { mutableStateOf<LocalDate?>(null) }
    var startTime by remember { mutableStateOf<LocalTime?>(null) }
    var endTime by remember { mutableStateOf<LocalTime?>(null) }
    var breakMinutes by remember { mutableStateOf("") }
    var errorState by remember {mutableStateOf<String?>(null)}


    Column {
        DatePickers({shiftDate = it})

        Text("日付: ${shiftDate?:"未選択"}")

        TimePickers({startTime = it}, "開始")

        Text("開始時刻: ${startTime?:"未選択"}")

        TimePickers({endTime = it},"終了")

        Text("終了時刻: ${endTime?:"未選択"}")

        TextField(
            value = wage,
            onValueChange = { wage = it },
            label = { Text("時給") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        TextField(
            value = breakMinutes,
            onValueChange = { breakMinutes = it },
            label = { Text("休憩時間") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        errorState?.let {
            Surface(
                color = MaterialTheme.colorScheme.errorContainer,
                contentColor = MaterialTheme.colorScheme.onErrorContainer
            ) {
                Text(text = it)
            }
        }


        Button(onClick = {
            // 入力値を数値に変換して Shift を作り、onAdd(shift) を呼ぶ

            val date = shiftDate ?: run{
                errorState = "日付が入力されていません"
                return@Button
            }
            val start = startTime ?: run{
                errorState = "開始時刻入力されていません"
                return@Button
            }
            val end = endTime ?: run{
                errorState = "終了時刻入力されていません"
                return@Button
            }
            val wageInt = wage.toIntOrNull() ?: run{
                errorState = "時給入力されていません"
                return@Button
            }
            val breakInt = breakMinutes.toIntOrNull() ?: run{
                errorState = "休憩時間入力されていません"
                return@Button
            }

            val startDateTime = date.atTime(start)
            val endDate = if( start >=  end ) date.plusDays(1) else date
            val endDateTime = endDate.atTime(end)
            try {
                val shift = Shift(
                    id = System.currentTimeMillis(),
                    start = startDateTime,
                    end = endDateTime,
                    breakMinutes = breakInt,
                    hourlyWage = wageInt
                )
                onAdd(shift)

            } catch(e: IllegalArgumentException) {
                errorState = e.message
                return@Button
            }

        }) {
            Text("追加")
        }
    }
}
