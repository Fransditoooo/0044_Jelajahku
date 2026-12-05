package com.example.jelajahku.data.model

data class Trip(
    val id: Int,
    val title: String = "",
    val destination: String = "",
    val startDate: String? = null,
    val endDate: String? = null,
    val budget: Int = 0,
    val notes: String = "",
    val name: String = ""
)

