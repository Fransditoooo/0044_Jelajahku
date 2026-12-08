package com.example.jelajahku.data.model

import com.google.gson.annotations.SerializedName

data class Destination(
    val id: Int,
    val name: String,
    val city: String,
    val category: String,
    val description: String,
    val price: Int,
    @SerializedName("image_url") val imageUrl: String? = null
)

