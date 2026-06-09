package com.bmw.flyer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BMWFlyerTheme {
                FlyingControllerScreen()
            }
        }
    }
}

@Composable
fun BMWFlyerTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = darkColorScheme(primary = androidx.compose.ui.graphics.Color(0xFF0066CC))) {
        content()
    }
}

@Composable
fun FlyingControllerScreen() {
    var throttle by remember { mutableStateOf(50f) }
    var pitch by remember { mutableStateOf(0f) }
    var roll by remember { mutableStateOf(0f) }
    var yaw by remember { mutableStateOf(0f) }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("🚀 BMW M Flying Controller", style = MaterialTheme.typography.headlineLarge)
        Text("Make your BMW soar! (Simulation Only)", style = MaterialTheme.typography.titleMedium)

        Spacer(Modifier.height(32.dp))

        Text("Throttle: ${throttle.toInt()}%")
        Slider(value = throttle, onValueChange = { throttle = it }, valueRange = 0f..100f)

        Text("Pitch: ${pitch.toInt()}°")
        Slider(value = pitch, onValueChange = { pitch = it }, valueRange = -45f..45f)

        Text("Roll: ${roll.toInt()}°")
        Slider(value = roll, onValueChange = { roll = it }, valueRange = -45f..45f)

        Text("Yaw: ${yaw.toInt()}°")
        Slider(value = yaw, onValueChange = { yaw = it }, valueRange = -90f..90f)

        Button(onClick = { /* Simulate takeoff */ }) {
            Text("LAUNCH INTO THE SKY! 🏎️✈️")
        }

        Text("AR Mode: Point at your BMW and watch it fly!", modifier = Modifier.padding(top = 32.dp))
    }
}
