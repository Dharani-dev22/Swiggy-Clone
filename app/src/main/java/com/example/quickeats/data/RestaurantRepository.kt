package com.example.quickeats.data

import com.example.quickeats.model.MenuItem
import com.example.quickeats.model.Restaurant

object RestaurantRepository {
    val allRestaurants = listOf(
        Restaurant(
            id = "1",
            name = "Pizza Palace",
            imageUrl = "https://images.unsplash.com/photo-1513104890138-7c749659a591",
            rating = "4.5",
            time = "25-30 mins",
            tags = "Pizza • Italian • Fast Food",
            menu = listOf(
                MenuItem("101", "Margherita Pizza", "299", "Classic tomato and mozzarella"),
                MenuItem("102", "Pepperoni Feast", "449", "Spicy pepperoni with extra cheese"),
                MenuItem("103", "Garlic Breadsticks", "149", "With cheesy dip")
            )
        ),
        Restaurant(
            id = "2",
            name = "Biryani House",
            imageUrl = "https://images.unsplash.com/photo-1589302168068-964664d93dc0",
            rating = "4.3",
            time = "30-35 mins",
            tags = "Asian • Indian • Hyderabadi",
            menu = listOf(
                MenuItem("201", "Chicken Biryani", "350", "Fragrant basmati rice"),
                MenuItem("202", "Paneer Tikka", "220", "Grilled cottage cheese"),
                MenuItem("203", "Masala Dosa", "120", "Crispy crepe")
            )
        ),
        Restaurant(
            id = "3",
            name = "Burger Boss",
            imageUrl = "https://images.unsplash.com/photo-1568901346375-23c9450c58cd",
            rating = "4.7",
            time = "15-20 mins",
            tags = "Burger • American • Fast Food",
            menu = listOf(
                MenuItem("301", "Classic Cheeseburger", "250", "Beef patty and cheddar"),
                MenuItem("302", "Crispy Chicken Burger", "280", "Fried chicken and mayo")
            )
        ),
        Restaurant(
            id = "4",
            name = "Healthy Greens",
            imageUrl = "https://images.unsplash.com/photo-1512621776951-a57141f2eefd",
            rating = "4.8",
            time = "20-25 mins",
            tags = "Veg • Healthy • Salads",
            menu = listOf(
                MenuItem("401", "Avocado Salad", "280", "Fresh greens and lime"),
                MenuItem("402", "Quinoa Protein Bowl", "320", "Mixed veggies and tofu"),
                MenuItem("403", "Green Detox Juice", "150", "Spinach and apple")
            )
        )
    )
}