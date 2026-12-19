package com.example.shiftcalendarapp.ui.input

import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneOffset


@Composable
fun DatePickers(
    onConfirm :(LocalDate) -> Unit
) {
    var showDialog by remember { mutableStateOf(false) }
    val datePickerState = rememberDatePickerState()
    val date : LocalDate

    Button(onClick = { showDialog = true }) {
        Text("日付を選択")
    }

    if(showDialog) {
        DatePickerDialog(
            onDismissRequest = {showDialog = false},
            confirmButton = {
                TextButton(onClick = {
                    showDialog = false
                    val millis = datePickerState.selectedDateMillis
                    if( millis != null ) {
                        onConfirm( Instant.ofEpochMilli(millis).atZone(ZoneOffset.UTC).toLocalDate() )
                    }
                }) {
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text("取り消し")
                }
            }

        ) {
            DatePicker(datePickerState)
        }
    }
}
