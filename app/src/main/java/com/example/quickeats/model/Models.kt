package com.example.quickeats.model

data class MenuItem(
    val id: String,
    val name: String,
    val price: String,
    val description: String = ""
)

data class Restaurant(
    val id: String,
    val name: String,
    val imageUrl: String,
    val rating: String,
    val time: String,
    val tags: String,
    val menu: List<MenuItem>
)