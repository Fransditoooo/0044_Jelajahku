package com.example.jelajahku.data.model

import com.google.gson.annotations.SerializedName

/** Kontrak backend: `name`, `notes`, `start_date`, `end_date`. `notes` boleh NULL. */
data class Trip(
    val id: Int,
    @SerializedName("name") val title: String = "",
    @SerializedName("notes") val destination: String? = null,
    @SerializedName("start_date") val startDate: String? = null,
    @SerializedName("end_date") val endDate: String? = null,
    val budget: Int = 0
)

