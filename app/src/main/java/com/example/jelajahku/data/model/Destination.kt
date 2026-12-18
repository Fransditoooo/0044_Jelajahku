package com.example.jelajahku.data.model

import com.google.gson.annotations.SerializedName

/** `description` boleh NULL pada MySQL, jadi tipenya nullable agar aman dibaca Gson. */
data class Destination(
    val id: Int,
    val name: String,
    val city: String,
    val category: String,
    val description: String? = null,
    val price: Int = 0,
    @SerializedName("image_url") val imageUrl: String? = null
)

