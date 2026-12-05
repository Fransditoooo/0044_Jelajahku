package com.example.jelajahku.data.repository

import com.example.jelajahku.data.model.Booking
import com.example.jelajahku.data.remote.BookingRequest

class BookingRepository(private val api: BackendBookingRepository = BackendBookingRepository()) {
    suspend fun getAll(): List<Booking> = api.getAll()
    suspend fun create(request: BookingRequest): Booking? = api.create(request)
    suspend fun delete(id: Int): Boolean = api.delete(id)
}
