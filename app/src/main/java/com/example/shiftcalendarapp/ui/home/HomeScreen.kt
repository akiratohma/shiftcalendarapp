package com.example.shiftcalendarapp.ui.home

import androidx.compose.runtime.Composable
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.tooling.preview.Preview
import com.example.shiftcalendarapp.domain.PayCalculator
import com.example.shiftcalendarapp.domain.Shift
import androidx.compose.material3.Text
import androidx.compose.foundation.layout.Column
import java.time.LocalDateTime
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.ui.unit.dp
import kotlin.collections.listOf


@Composable
fun HomeScreen(shifts: List<Shift>, onAddClick: () -> Unit) {
    val calc = PayCalculator()
    val sum = shifts.sumOf {calc.calc(it)}

    Column{
        LazyColumn (modifier = Modifier.weight(1f)) {
            item { Text("合計：${sum}円") }
            items(shifts, key = { it.id }) { shift ->
                ShiftItem(shift)
            }
        }

        Button(onClick = onAddClick) { Text("シフトを追加") }
    }
}

@Composable
private fun ShiftItem(shift: Shift,) {
    val paycalc = PayCalculator()

    Column {
        Text("${shift.start.toLocalDate()}")
        Text("${shift.start.toLocalTime()} ~ ${shift.end.toLocalTime()}")
        Text("${paycalc.calc(shift)}円")
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    HomeScreen(sampleShifts(), onAddClick = {})
}

fun sampleShifts(): List<Shift> = listOf(
    // Previewで使っている仮データ4件をここに移す

    Shift(
        id = 1,
        start = LocalDateTime.of(2026, 12, 14, 17, 0),
        end = LocalDateTime.of(2026, 12, 14, 21, 30),
        breakMinutes = 0,
        hourlyWage = 1200
    ),
    Shift(
        id = 2,
        start = LocalDateTime.of(2026, 12, 16, 20, 0),
        end = LocalDateTime.of(2026, 12, 16, 23, 0),
        breakMinutes = 0,
        hourlyWage = 1200
    ),
    Shift(
        id = 3,
        start = LocalDateTime.of(2026, 12, 19, 17, 0),
        end = LocalDateTime.of(2026, 12, 19, 23, 0),
        breakMinutes = 45,
        hourlyWage = 1200
    ),
    Shift(
        id = 4,
        start = LocalDateTime.of(2026, 12, 20, 22, 0),
        end = LocalDateTime.of(2026, 12, 21, 2, 0),
        breakMinutes = 0,
        hourlyWage = 1200
    )


)