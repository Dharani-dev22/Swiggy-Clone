package com.example.quickeats.screens

import android.content.SharedPreferences
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.quickeats.data.RestaurantRepository
import com.example.quickeats.model.MenuItem
import com.example.quickeats.model.Restaurant
import java.util.*

val BrandRed = Color(0xFFE53935)
val BgColor = Color(0xFFF8F9FA)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuickEatsHomeScreen(
    navController: NavController,
    savedRestaurants: MutableList<String>,
    cartItems: MutableList<MenuItem>,
    prefs: SharedPreferences
) {
    var searchQuery by remember { mutableStateOf("") }
    val restaurants = RestaurantRepository.allRestaurants

    val calendar = Calendar.getInstance()
    val dayOfWeek = calendar.get(Calendar.DAY_OF_WEEK)
    val isDealDay = dayOfWeek == Calendar.FRIDAY || dayOfWeek == Calendar.SATURDAY

    val filteredRestaurants = restaurants.filter {
        it.name.contains(searchQuery, ignoreCase = true) ||
                it.tags.contains(searchQuery, ignoreCase = true)
    }

    Scaffold(
        topBar = { TopLocationBar(navController, prefs) },
        containerColor = BgColor
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(bottom = 20.dp)
        ) {
            item { SearchBar(searchQuery) { searchQuery = it } }

            item {
                CategoryStrip(
                    selectedCategory = searchQuery,
                    onCategoryClick = { searchQuery = it }
                )
            }

            item {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = if (searchQuery.isBlank()) "Popular Near You" else "Showing: $searchQuery",
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 22.sp,
                        color = Color.Black
                    )

                    if (searchQuery.equals("Deals", ignoreCase = true)) {
                        if (isDealDay) {
                            Text("🔥 Weekend Special Offers are LIVE!", color = BrandRed, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        } else {
                            Text("Next Big Deals arrive on Friday & Saturday!", color = Color.Gray, fontSize = 14.sp)
                        }
                    }
                }
            }

            if (filteredRestaurants.isEmpty() && searchQuery.isNotEmpty()) {
                item {
                    Box(modifier = Modifier.fillMaxWidth().padding(50.dp), contentAlignment = Alignment.Center) {
                        Text("No restaurants found for '$searchQuery'", color = Color.Gray)
                    }
                }
            } else {
                items(filteredRestaurants) { restaurant ->
                    EnhancedRestaurantCard(restaurant, savedRestaurants, navController)
                }
            }
        }
    }
}

@Composable
fun TopLocationBar(navController: NavController, prefs: SharedPreferences) {
    val address = prefs.getString("user_address", "Antophill") ?: "Antophill"

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(Icons.Default.LocationOn, null, tint = BrandRed)

        // FIX: Added .clickable modifier here to make the dropdown work
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 8.dp)
                .clickable { navController.navigate("profile") }
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Deliver To", fontWeight = FontWeight.Black, fontSize = 16.sp, color = Color.Black)
                Icon(Icons.Default.KeyboardArrowDown, null, modifier = Modifier.size(20.dp), tint = Color.Black)
            }
            Text(address, fontSize = 12.sp, color = Color.Gray)
        }

        IconButton(onClick = { navController.navigate("profile") }) {
            Icon(Icons.Default.AccountCircle, null, modifier = Modifier.size(35.dp), tint = Color.LightGray)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchBar(query: String, onQueryChange: (String) -> Unit) {
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        placeholder = { Text("Search for dishes, restaurants") },
        leadingIcon = { Icon(Icons.Default.Search, null) },
        trailingIcon = { Icon(Icons.Default.Mic, null, tint = BrandRed) },
        shape = RoundedCornerShape(12.dp),
        colors = OutlinedTextFieldDefaults.colors(
            unfocusedContainerColor = Color.White,
            focusedContainerColor = Color.White,
            unfocusedBorderColor = Color(0xFFEEEEEE),
            focusedBorderColor = BrandRed
        )
    )
}

@Composable
fun CategoryStrip(selectedCategory: String, onCategoryClick: (String) -> Unit) {
    val cats = listOf("Deals" to "🔥", "Pizza" to "🍕", "Burger" to "🍔", "Asian" to "🍜", "Veg" to "🥗")
    LazyRow(contentPadding = PaddingValues(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(15.dp)) {
        items(cats) { (name, emoji) ->
            val isSelected = selectedCategory.equals(name, ignoreCase = true)
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.clickable { onCategoryClick(if(isSelected) "" else name) }
            ) {
                Box(
                    modifier = Modifier.size(70.dp).clip(CircleShape).background(if (isSelected) BrandRed.copy(alpha = 0.1f) else Color(0xFFF1F1F1)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(emoji, fontSize = 30.sp)
                }
                Text(name, fontWeight = FontWeight.Bold, fontSize = 12.sp, color = if (isSelected) BrandRed else Color.Black, modifier = Modifier.padding(top = 4.dp))
            }
        }
    }
}

@Composable
fun EnhancedRestaurantCard(restaurant: Restaurant, saved: MutableList<String>, navController: NavController) {
    val isSaved = saved.contains(restaurant.id)
    Card(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp).clickable { navController.navigate("restaurant_detail/${restaurant.id}") },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column {
            Box {
                AsyncImage(model = restaurant.imageUrl, contentDescription = null, modifier = Modifier.fillMaxWidth().height(180.dp), contentScale = ContentScale.Crop)
                Surface(modifier = Modifier.align(Alignment.BottomStart).padding(12.dp), color = Color.Black.copy(alpha = 0.6f), shape = RoundedCornerShape(4.dp)) {
                    Text("FREE DELIVERY", color = Color.White, modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp), fontWeight = FontWeight.Bold, fontSize = 12.sp)
                }
                IconButton(onClick = { if(isSaved) saved.remove(restaurant.id) else saved.add(restaurant.id) }, modifier = Modifier.align(Alignment.TopEnd).padding(8.dp).background(Color.White, CircleShape).size(36.dp)) {
                    Icon(if(isSaved) Icons.Default.Favorite else Icons.Default.FavoriteBorder, null, tint = if(isSaved) BrandRed else Color.Gray, modifier = Modifier.size(20.dp))
                }
            }
            Column(modifier = Modifier.padding(16.dp)) {
                Text(restaurant.name, fontWeight = FontWeight.Bold, fontSize = 20.sp, color = Color.Black)
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(top = 4.dp)) {
                    Icon(Icons.Default.Star, null, tint = Color(0xFF4CAF50), modifier = Modifier.size(16.dp))
                    Text(" ${restaurant.rating} • ${restaurant.time}", fontWeight = FontWeight.Bold, color = Color.Black)
                }
                Text(restaurant.tags, color = Color.Gray, fontSize = 14.sp)
            }
        }
    }
}