package com.example.quickeats.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.quickeats.data.RestaurantRepository
import com.example.quickeats.model.MenuItem

@Composable
fun QuickEatsApp() {
    val navController = rememberNavController()
    val savedRestaurants = remember { mutableStateListOf<String>() }
    val cartItems = remember { mutableStateListOf<MenuItem>() }
    val context = LocalContext.current
    val sharedPrefs = remember { context.getSharedPreferences("QuickEatsPrefs", 0) }
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val showBottomBar = currentRoute !in listOf("login", "register", "order_success")

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(
                    containerColor = Color.White,
                    tonalElevation = 8.dp
                ) {
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Home, null, tint = if (currentRoute == "home") Color(0xFFE53935) else Color.Gray) },
                        label = { Text("Home", color = if (currentRoute == "home") Color(0xFFE53935) else Color.Gray) },
                        selected = currentRoute == "home",
                        colors = NavigationBarItemDefaults.colors(indicatorColor = Color.Transparent),
                        onClick = { navController.navigate("home") { popUpTo("home") { inclusive = true } } }
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Outlined.FavoriteBorder, null, tint = if (currentRoute == "wishlist") Color(0xFFE53935) else Color.Gray) },
                        label = { Text("Saved", color = if (currentRoute == "wishlist") Color(0xFFE53935) else Color.Gray) },
                        selected = currentRoute == "wishlist",
                        colors = NavigationBarItemDefaults.colors(indicatorColor = Color.Transparent),
                        onClick = { navController.navigate("wishlist") }
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Outlined.ShoppingCart, null, tint = if (currentRoute == "cart") Color(0xFFE53935) else Color.Gray) },
                        label = { Text("Cart", color = if (currentRoute == "cart") Color(0xFFE53935) else Color.Gray) },
                        selected = currentRoute == "cart",
                        colors = NavigationBarItemDefaults.colors(indicatorColor = Color.Transparent),
                        onClick = { navController.navigate("cart") }
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Person, null, tint = if (currentRoute == "profile") Color(0xFFE53935) else Color.Gray) },
                        label = { Text("Profile", color = if (currentRoute == "profile") Color(0xFFE53935) else Color.Gray) },
                        selected = currentRoute == "profile",
                        colors = NavigationBarItemDefaults.colors(indicatorColor = Color.Transparent),
                        onClick = { navController.navigate("profile") }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(navController = navController, startDestination = "home", modifier = Modifier.padding(innerPadding)) {
            composable("login") { LoginScreen(navController, sharedPrefs) }
            composable("register") { RegistrationScreen(navController, sharedPrefs) }
            composable("home") { QuickEatsHomeScreen(navController, savedRestaurants, cartItems, sharedPrefs) }
            composable("wishlist") { WishlistScreen(navController, savedRestaurants) }
            composable("orders") { OrdersScreen(navController, sharedPrefs) }
            composable("profile") { ProfileScreen(navController, sharedPrefs) }
            composable("cart") { CartScreen(navController, cartItems) }
            composable("checkout") { CheckoutScreen(navController, cartItems, sharedPrefs) }
            composable("order_success") {
                OrderSuccessScreen(navController)
                SideEffect { cartItems.clear() }
            }
            composable(
                route = "restaurant_detail/{id}",
                arguments = listOf(navArgument("id") { type = NavType.StringType })
            ) { backStackEntry ->
                val id = backStackEntry.arguments?.getString("id")
                val restaurant = RestaurantRepository.allRestaurants.find { it.id == id }
                if (restaurant != null) {
                    RestaurantDetailScreen(navController, restaurant, cartItems)
                }
            }
        }
    }
}