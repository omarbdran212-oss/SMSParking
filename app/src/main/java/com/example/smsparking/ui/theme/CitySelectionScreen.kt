package com.example.smsparking.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.smsparking.ui.theme.SMSParkingTheme

@Composable
fun CitySelectionScreen(onCitySelected: (String) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "UAE SMS Parking",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(80.dp))

        Text(text = "Please select where you live.", fontSize = 20.sp)
        Spacer(modifier = Modifier.height(165.dp))

        Button(
            onClick = { onCitySelected("Abu Dhabi") },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFC000000) // Change this to any button color
            ),
            contentPadding = PaddingValues(horizontal = 30.dp, vertical = 15.dp) // Adjust padding here
        ) {
            Text(
                text = "Abu Dhabi",
                color = Color.White,         // Text color
                fontSize = 16.sp,            // Text size
            )
        }

        Spacer(modifier = Modifier.height(80.dp))

        Button(
            onClick = { onCitySelected("Dubai") },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black
            ),
            contentPadding = PaddingValues(horizontal = 47.dp, vertical = 15.dp)
            ) {
            Text(
                "Dubai",
                color=Color.White,
                fontSize = 16.sp,
            )

        }
        Spacer(modifier = Modifier.height(80.dp))

        Button(
            onClick = { onCitySelected("Sharjah") },
            colors= ButtonDefaults.buttonColors(
                containerColor =Color.Black
            ),
            contentPadding = PaddingValues(horizontal =39.dp,vertical = 15.dp)

            ) {
            Text(
                "Sharjah",
                color = Color.White,
                fontSize = 16.sp,
            )
        }
    }
}
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun CitySelectionScreenPreview() {
    SMSParkingTheme {
        CitySelectionScreen(onCitySelected = { /* Do nothing for preview */ })
    }
}
