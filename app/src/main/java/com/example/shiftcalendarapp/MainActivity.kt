package com.example.shiftcalendarapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.shiftcalendarapp.ui.theme.ShiftCalendarAppTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Button
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.shiftcalendarapp.ui.ShiftViewModel
import com.example.shiftcalendarapp.ui.home.HomeScreen
import com.example.shiftcalendarapp.ui.home.sampleShifts
import com.example.shiftcalendarapp.ui.input.InputScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ShiftCalendarAppTheme {
                val viewModel: ShiftViewModel = viewModel()
                InputScreen { shift -> viewModel.addShift(shift) }
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        val navController = rememberNavController()

                        NavHost(navController = navController, startDestination = "home") {
                            composable("home") {
                                HomeScreen(
                                    shifts = viewModel.items,
                                    onAddClick = { navController.navigate("input") }
                                )
                                // 「シフトを追加」ボタンで navController.navigate("input") を呼ぶ
                                Button(onClick = {
                                    navController.navigate("input")
                                }
                                ) {
                                    Text("シフトを追加")
                                }
                            }
                            composable("input") {
                                InputScreen { shift ->
                                    viewModel.addShift(shift)
                                    navController.popBackStack()
                                }
                            }
                        }
                    }
                }
            }
        }

    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ShiftCalendarAppTheme {
        Greeting("Android")
    }
}