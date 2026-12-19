package com.example.shiftcalendarapp.ui.input

import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimeInput
import androidx.compose.material3.TimePicker
import androidx.compose.material3.TimePickerDialog
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import java.time.LocalTime



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimePickers(
    onConfirm :(LocalTime) -> Unit,
    startOrEnd :String
) {
    val initialTime: LocalTime = LocalTime.now()
    var showDialog by remember { mutableStateOf<Boolean>(false) }
    var isDialModel by remember { mutableStateOf<Boolean>(true) }
    val timePickerState = rememberTimePickerState(
        initialHour = initialTime.hour,
        initialMinute = initialTime.minute,
        is24Hour = true,
    )

    Button(onClick = { showDialog = true }) {
         Text("$startOrEnd :時刻を入力") /*スペース開けたくない*/

    }

    if(showDialog) {
        TimePickerDialog(
            onDismissRequest = {showDialog = false},
            confirmButton = {
                TextButton(onClick = {
                    showDialog = false
                    val selectedTime :LocalTime = LocalTime.of(timePickerState.hour, timePickerState.minute)
                    onConfirm(selectedTime)
                }) {
                    Text("OK")
                }
            },
            title = {Text("時間設定")},
            dismissButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text("取り消し")
                }
            }
            ) {
            if(isDialModel) {
                Button(onClick = {isDialModel = !isDialModel}) {
                    Text("入力に")
                }
                TimePicker(timePickerState)
            } else {
                    Button(onClick = {isDialModel = !isDialModel}) {
                        Text("ダイアルに")
                    }
                TimeInput(timePickerState)
            }
        }
    }
}




@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimeInput(
    onConfirm :(LocalTime) -> Unit,
    startOrEnd :String
) {
    val initialTime: LocalTime = LocalTime.now()
    var showDialog by remember { mutableStateOf(false) }
    val timePickerState = rememberTimePickerState(
        initialHour = initialTime.hour,
        initialMinute = initialTime.minute,
        is24Hour = true,
    )

    Button(onClick = { showDialog = true }) {
        Text("$startOrEnd :時刻を入力") /*スペース開けたくない*/

    }

    if(showDialog) {
        TimePickerDialog(
            onDismissRequest = {showDialog = false},
            confirmButton = {
                TextButton(onClick = {
                    showDialog = false
                    val selectedTime :LocalTime = LocalTime.of(timePickerState.hour, timePickerState.minute)
                    onConfirm(selectedTime)
                }) {
                    Text("OK")
                }
            },
            title = {Text("時間設定")},
            dismissButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text("取り消し")
                }
            }
        ) {
            TimeInput(timePickerState)
        }
    }

}