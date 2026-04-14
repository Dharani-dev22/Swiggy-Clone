package com.example.quickeats.screens

import android.content.SharedPreferences
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrdersScreen(navController: NavController, prefs: SharedPreferences) {
    val history = prefs.getString("order_history", "") ?: ""
    val orders = history.split("\n").filter { it.isNotBlank() }

    Scaffold(topBar = { TopAppBar(title = { Text("My Orders") }) }) { padding ->
        if (orders.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("No orders yet")
            }
        } else {
            LazyColumn(modifier = Modifier.padding(padding)) {
                items(orders) { order ->
                    Card(modifier = Modifier.fillMaxWidth().padding(16.dp, 8.dp)) {
                        Text(order, modifier = Modifier.padding(16.dp))
                    }
                }
            }
        }
    }
}