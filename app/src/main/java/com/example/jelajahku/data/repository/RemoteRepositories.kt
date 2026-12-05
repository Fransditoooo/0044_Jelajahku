package com.example.jelajahku.data.repository

import com.example.jelajahku.data.model.*
import com.example.jelajahku.data.remote.*

class BackendDestinationRepository(private val api: BackendApi = RetrofitClient.backend) {
    suspend fun getAll(query: String = ""): List<Destination> = api.getDestinations(query).data.orEmpty()
}

class BackendBookingRepository(private val api: BackendApi = RetrofitClient.backend) {
    suspend fun getAll(): List<Booking> = api.getBookings().data.orEmpty()
    suspend fun create(request: BookingRequest): Booking? = api.createBooking(request).data
    suspend fun update(id: Int, request: BookingRequest): Booking? = api.updateBooking(id, request).data
    suspend fun delete(id: Int) = api.deleteBooking(id).success
    suspend fun updateStatus(id: Int, status: String): Booking? = api.updateBookingStatus(id, mapOf("status" to status)).data
}

class BackendTripRepository(private val api: BackendApi = RetrofitClient.backend) {
    suspend fun getAll(): List<Trip> = api.getTrips().data.orEmpty()
    suspend fun create(request: TripRequest): Trip? = api.createTrip(request).data
    suspend fun update(id: Int, request: TripRequest): Trip? = api.updateTrip(id, request).data
    suspend fun delete(id: Int) = api.deleteTrip(id).success
}

class BackendFavoriteRepository(private val api: BackendApi = RetrofitClient.backend) {
    suspend fun getAll(): List<Favorite> = api.getFavorites().data.orEmpty()
    suspend fun add(request: FavoriteRequest): Favorite? = api.addFavorite(request).data
    suspend fun delete(destinationId: Int) = api.deleteFavorite(destinationId).success
}
