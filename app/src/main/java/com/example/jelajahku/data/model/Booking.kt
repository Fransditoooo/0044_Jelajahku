package com.example.jelajahku.data.model

import com.google.gson.annotations.SerializedName

/**
 * Kolom `booking_date` boleh NULL di MySQL, dan Gson akan menuliskan null apa adanya.
 * Karena itu tipe field ini nullable agar tidak memicu NullPointerException.
 */
data class Booking(
    val id: Int,
    @SerializedName("destination_id") val destinationId: Int = 0,
    val destination: String = "",
    @SerializedName("booking_date") val date: String? = null,
    val status: String = "",
    @SerializedName("total_price") val totalPrice: Int = 0,
    @SerializedName("created_at") val bookedAt: String? = null
)

