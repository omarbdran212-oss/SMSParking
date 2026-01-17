package com.example.smsparking

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.telephony.SmsManager
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.navigation.NavType
import androidx.navigation.compose.*
import com.example.smsparking.ui.theme.SMSParkingTheme
import com.example.smsparking.ui.CitySelectionScreen
import com.example.smsparking.ui.ParkingDetailsScreen
import androidx.navigation.navArgument

class MainActivity : ComponentActivity() {

    private val smsNumbers = mapOf(
        "Dubai" to "7275",
        "Abu Dhabi" to "3009",
        "Sharjah" to "5566"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            SMSParkingTheme {
                val navController = rememberNavController()

                NavHost(navController = navController, startDestination = "city") {
                    composable("city") {
                        CitySelectionScreen { selectedCity ->
                            navController.navigate("parking/${selectedCity}")
                        }
                    }
                    composable(
                        "parking/{city}",
                        arguments = listOf(navArgument("city") { type = NavType.StringType })
                    ) { backStackEntry ->
                        val selectedCity = backStackEntry.arguments?.getString("city") ?: "Dubai"

                        ParkingDetailsScreen { zone, plate, duration ->
                            val phoneNumber = smsNumbers[selectedCity] ?: "7275"
                            sendParkingSMS(phoneNumber, zone, plate, duration)
                        }
                    }
                }
            }
        }
    }

    private fun sendParkingSMS(phoneNumber: String, zone: String, plate: String, duration: String) {
        val message = "$plate $zone $duration"
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.SEND_SMS)
            == PackageManager.PERMISSION_GRANTED
        ) {
            try {
                val smsManager = SmsManager.getDefault()
                smsManager.sendTextMessage(phoneNumber, null, message, null, null)
                Toast.makeText(this, "SMS sent to $phoneNumber", Toast.LENGTH_SHORT).show()
            } catch (e: Exception) {
                Toast.makeText(this, "SMS failed: ${e.message}", Toast.LENGTH_LONG).show()
            }
        } else {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.SEND_SMS),
                1001
            )
        }
    }
}


