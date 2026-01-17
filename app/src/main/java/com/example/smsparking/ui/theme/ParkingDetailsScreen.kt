package com.example.smsparking.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.smsparking.ui.theme.SMSParkingTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

@Composable
fun ParkingDetailsScreen(onSubmit: (String, String, String) -> Unit) {
    var zone by rememberSaveable { mutableStateOf("") }
    var plateNumber by rememberSaveable { mutableStateOf("") }
    var duration by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(35.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier=Modifier.height(15.dp))
        Text(
            text = "Enter Parking Details",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier=Modifier.height(30.dp))
        Text(
            text = "Please Enter this Information",
            fontSize = 20.sp,

        )
        Spacer(modifier=Modifier.height(30.dp))

        OutlinedTextField(
            value = zone,
            onValueChange = { zone = it },
            label = { Text("Parking Zone") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = plateNumber,
            onValueChange = { plateNumber = it },
            label = { Text("Car Plate Number") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = duration,
            onValueChange = { duration = it },
            label = { Text("Duration (in hours)") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier= Modifier.height(3.dp))
        Button(
            onClick = {
                onSubmit(zone, plateNumber, duration)
            },
            modifier = Modifier
                .width(270.dp)
                .height(60.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF00BBFF), // Button background
                contentColor = Color.Blue // Default text color
            )
        ) {
            Text(
                text = "Pay for Parking",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black // You can change this to contentColor if needed
            )
        }
    }
}

// ✅ This must be outside all other composable functions
@Preview(showBackground = true)
@Composable
fun ParkingDetailsPreview() {
    SMSParkingTheme {
        ParkingDetailsScreen { _, _, _ ->
            // No-op for preview
        }
    }
}
