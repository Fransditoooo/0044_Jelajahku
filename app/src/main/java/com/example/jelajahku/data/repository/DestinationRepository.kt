package com.example.jelajahku.data.repository

import com.example.jelajahku.data.model.Destination
import com.example.jelajahku.data.remote.ApiService

class DestinationRepository(private val api: ApiService) {
    suspend fun getAll(query: String = ""): List<Destination> = api.getDestinations(query)
}

