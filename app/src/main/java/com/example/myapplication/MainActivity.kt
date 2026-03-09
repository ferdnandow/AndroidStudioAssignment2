package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ReviewForm()
        }
    }
}

@Composable
fun ReviewForm() {
    var email by remember { mutableStateOf("") }
    var daysStay by remember { mutableStateOf(1) }
    var location by remember { mutableStateOf(0f) }
    var valueForMoney by remember { mutableStateOf(0f) }
    var staff by remember { mutableStateOf(0f) }
    var score by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }

    val dayOptions = listOf(1, 2, 3, 4, 5, 6, 7)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1B6B7B))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // EMAIL FIELD
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Email", color = Color.White, modifier = Modifier.width(140.dp))
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White
                )
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // DAYS STAY DROPDOWN
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("No of Days Stay", color = Color.White, modifier = Modifier.width(140.dp))
            Box {
                Button(
                    onClick = { expanded = true },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White)
                ) {
                    Text("$daysStay", color = Color.Black)
                    Text(" ▼", color = Color.Black)
                }
                DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                    dayOptions.forEach { day ->
                        DropdownMenuItem(
                            text = { Text("$day") },
                            onClick = {
                                daysStay = day
                                expanded = false
                            }
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // LOCATION SLIDER
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Slider(
                value = location,
                onValueChange = { location = it },
                valueRange = 0f..10f,
                modifier = Modifier.weight(1f),
                colors = SliderDefaults.colors(thumbColor = Color.White, activeTrackColor = Color.White)
            )
            Text("  Location", color = Color.White)
        }

        Spacer(modifier = Modifier.height(8.dp))

        // VALUE FOR MONEY SLIDER
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Slider(
                value = valueForMoney,
                onValueChange = { valueForMoney = it },
                valueRange = 0f..10f,
                modifier = Modifier.weight(1f),
                colors = SliderDefaults.colors(thumbColor = Color.White, activeTrackColor = Color.White)
            )
            Text("  Value for Money", color = Color.White)
        }

        Spacer(modifier = Modifier.height(8.dp))

        // STAFF SLIDER
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Slider(
                value = staff,
                onValueChange = { staff = it },
                valueRange = 0f..10f,
                modifier = Modifier.weight(1f),
                colors = SliderDefaults.colors(thumbColor = Color.White, activeTrackColor = Color.White)
            )
            Text("  Staff", color = Color.White)
        }

        Spacer(modifier = Modifier.height(24.dp))

        // SUBMIT BUTTON
        Button(
            onClick = {
                if (email.isNotEmpty()) {
                    val review = Review(email, daysStay, location, valueForMoney, staff)
                    val result = review.calculateScore()
                    score = "Your score: %.1f / 10".format(result)
                    email = ""
                    daysStay = 1
                    location = 0f
                    valueForMoney = 0f
                    staff = 0f
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color.White),
            shape = RoundedCornerShape(4.dp)
        ) {
            Text("Send Review", color = Color.Black, fontWeight = FontWeight.Bold)
        }

        // SCORE DISPLAY
        if (score.isNotEmpty()) {
            Spacer(modifier = Modifier.height(16.dp))
            Text(score, color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }
    }
}