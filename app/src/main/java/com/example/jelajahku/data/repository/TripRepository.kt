package com.example.jelajahku.data.repository

import com.example.jelajahku.data.model.Trip
import com.example.jelajahku.data.remote.TripRequest

class TripRepository(private val api: BackendTripRepository = BackendTripRepository()) {
    suspend fun getAll(): List<Trip> = api.getAll()
    suspend fun create(request: TripRequest): Trip? = api.create(request)
    suspend fun delete(id: Int): Boolean = api.delete(id)
}
