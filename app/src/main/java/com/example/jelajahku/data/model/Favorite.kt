package com.example.jelajahku.data.model

data class Favorite(
    val id: Int,
    val userId: Int = 0,
    val destinationId: Int = 0,
    val name: String = "",
    val city: String = "",
    val category: String = "",
    val price: Int = 0,
    val imageUrl: String? = null,
    val note: String? = null
) {
    val destination: Destination
        get() = Destination(destinationId, name, city, category, "", price, imageUrl)
}

