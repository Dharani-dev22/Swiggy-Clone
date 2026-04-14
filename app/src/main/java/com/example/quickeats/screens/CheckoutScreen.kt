package com.example.quickeats.screens

import android.content.SharedPreferences
import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.quickeats.model.MenuItem

@Composable
fun CheckoutScreen(navController: NavController, cartItems: List<MenuItem>, prefs: SharedPreferences) {
    var address by remember { mutableStateOf(prefs.getString("user_address", "") ?: "") }
    var mobile by remember { mutableStateOf(prefs.getString("user_mobile", "") ?: "") }
    val context = LocalContext.current

    // FIXED: Convert price String to Int for calculation
    // use .toIntOrNull() ?: 0 to handle cases where a price might not be a valid number
    val totalPrice = cartItems.sumOf { it.price.toIntOrNull() ?: 0 }

    Column(modifier = Modifier.fillMaxSize().padding(24.dp)) {
        Text("Delivery Details", fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = address,
            onValueChange = { address = it },
            label = { Text("Address") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = mobile,
            onValueChange = { if (it.length <= 10) mobile = it },
            label = { Text("Mobile") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = {
                if (address.isBlank()) {
                    Toast.makeText(context, "Enter address", Toast.LENGTH_SHORT).show()
                } else if (mobile.length != 10) {
                    Toast.makeText(context, "Mobile must be 10 digits", Toast.LENGTH_SHORT).show()
                } else {
                    navController.navigate("order_success")
                }
            },
            modifier = Modifier.fillMaxWidth().height(56.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50))
        ) {
            // FIXED: Use the pre-calculated totalPrice variable
            Text("Place Order • ₹$totalPrice")
        }
    }
}