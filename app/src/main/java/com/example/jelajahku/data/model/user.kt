package com.example.jelajahku.data.model

import com.google.gson.annotations.SerializedName

data class User(
    val id: Int,
    val name: String,
    val email: String,
    val role: String = "user",
    @SerializedName("profile_image") val profileImage: String? = null
)
