package com.example.jelajahku.data.model

data class User(
    val id: Int,
    val name: String,
    val email: String,
    val role: String = "user",
    val profileImage: String? = null
)
