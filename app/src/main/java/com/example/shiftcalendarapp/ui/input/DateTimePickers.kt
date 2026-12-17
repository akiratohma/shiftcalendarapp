package com.example.shiftcalendarapp.ui.input

import androidx.compose.material3.Button
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

@Composable
fun DateTimePickers() {
    var showDialog by remember { mutableStateOf(false) }
    Button(onClick = { showDialog = true }) {
        Text("シフトを追加")
    }

    if(showDialog) {
        DatePickerDialog(
            onDismissRequest = {showDialog = false},
            confirmButton = {
                TextButton(onClick = {
                    showDialog = false
                }) {
                    Text("OK")
                }
            },

        ) { }
    }

}
