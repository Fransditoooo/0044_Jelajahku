package com.example.jelajahku.data.repository

import com.example.jelajahku.data.model.*
import com.example.jelajahku.data.remote.*

/** Mengambil `data` dari envelope backend dan melempar pesan asli bila gagal. */
private fun <T> ApiEnvelope<T>.requireData(fallback: String): T {
    if (!success) throw ApiException(message ?: fallback)
    return data ?: throw ApiException(fallback)
}

private fun <T> ApiEnvelope<T>.requireSuccess(fallback: String): Boolean {
    if (!success) throw ApiException(message ?: fallback)
    return true
}

class BackendDestinationRepository(private val api: BackendApi = RetrofitClient.backend) {
    suspend fun getAll(query: String = ""): List<Destination> =
        apiCall { api.getDestinations(query) }.let { envelope ->
            if (!envelope.success) throw ApiException(envelope.message ?: "Gagal memuat destinasi")
            envelope.data.orEmpty()
        }

    suspend fun create(request: DestinationRequest): Destination =
        apiCall { api.createDestination(request) }.requireData("Gagal menambah destinasi")

    suspend fun update(id: Int, request: DestinationRequest): Destination =
        apiCall { api.updateDestination(id, request) }.requireData("Gagal memperbarui destinasi")

    suspend fun delete(id: Int): Boolean = apiCall { api.deleteDestination(id) }.requireSuccess("Gagal menghapus destinasi")
}

class BackendBookingRepository(private val api: BackendApi = RetrofitClient.backend) {
    suspend fun getAll(): List<Booking> =
        apiCall { api.getBookings() }.let { envelope ->
            if (!envelope.success) throw ApiException(envelope.message ?: "Gagal memuat booking")
            envelope.data.orEmpty()
        }

    suspend fun create(request: BookingRequest): Booking =
        apiCall { api.createBooking(request) }.requireData("Gagal membuat booking")

    suspend fun update(id: Int, request: BookingRequest): Booking =
        apiCall { api.updateBooking(id, request) }.requireData("Gagal memperbarui booking")

    suspend fun delete(id: Int): Boolean = apiCall { api.deleteBooking(id) }.requireSuccess("Gagal menghapus booking")

    suspend fun updateStatus(id: Int, status: String): Booking =
        apiCall { api.updateBookingStatus(id, mapOf("status" to status)) }.requireData("Gagal mengubah status booking")
}

class BackendTripRepository(private val api: BackendApi = RetrofitClient.backend) {
    suspend fun getAll(): List<Trip> =
        apiCall { api.getTrips() }.let { envelope ->
            if (!envelope.success) throw ApiException(envelope.message ?: "Gagal memuat trip")
            envelope.data.orEmpty()
        }

    suspend fun create(request: TripRequest): Trip =
        apiCall { api.createTrip(request) }.requireData("Gagal membuat trip")

    suspend fun update(id: Int, request: TripRequest): Trip =
        apiCall { api.updateTrip(id, request) }.requireData("Gagal memperbarui trip")

    suspend fun delete(id: Int): Boolean = apiCall { api.deleteTrip(id) }.requireSuccess("Gagal menghapus trip")
}

class BackendFavoriteRepository(private val api: BackendApi = RetrofitClient.backend) {
    suspend fun getAll(): List<Favorite> =
        apiCall { api.getFavorites() }.let { envelope ->
            if (!envelope.success) throw ApiException(envelope.message ?: "Gagal memuat favorit")
            envelope.data.orEmpty()
        }

    suspend fun add(request: FavoriteRequest): Favorite =
        apiCall { api.addFavorite(request) }.requireData("Gagal menambah favorit")

    suspend fun delete(destinationId: Int): Boolean =
        apiCall { api.deleteFavorite(destinationId) }.requireSuccess("Gagal menghapus favorit")
}

class BackendUserRepository(private val api: BackendApi = RetrofitClient.backend) {
    suspend fun getAll(): List<User> =
        apiCall { api.getUsers() }.let { envelope ->
            if (!envelope.success) throw ApiException(envelope.message ?: "Gagal memuat pengguna")
            envelope.data.orEmpty()
        }
}
