package com.example.jelajahku.data.model

import com.google.gson.annotations.SerializedName

data class Booking(
    val id: Int,
    @SerializedName("destination_id") val destinationId: Int = 0,
    val destination: String = "",
    @SerializedName("booking_date") val date: String = "",
    val status: String = "",
    @SerializedName("total_price") val totalPrice: Int = 0,
    @SerializedName("created_at") val bookedAt: String? = null
)

