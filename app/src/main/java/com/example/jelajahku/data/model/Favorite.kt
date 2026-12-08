package com.example.jelajahku.data.model

import com.google.gson.annotations.SerializedName

data class Favorite(
    val id: Int,
    @SerializedName("user_id") val userId: Int = 0,
    @SerializedName("destination_id") val destinationId: Int = 0,
    val name: String = "",
    val city: String = "",
    val category: String = "",
    val price: Int = 0,
    @SerializedName("image_url") val imageUrl: String? = null,
    val note: String? = null
) {
    val destination: Destination
        get() = Destination(destinationId, name, city, category, "", price, imageUrl)
}

