package com.example.jelajahku.data.remote

import com.example.jelajahku.data.model.*
import retrofit2.http.*

data class ApiEnvelope<T>(val success: Boolean = false, val data: T? = null, val message: String? = null)
data class AuthRequest(val email: String, val password: String)
data class RegisterRequest(val name: String, val email: String, val password: String)
data class AuthResponse(val success: Boolean = false, val user: User? = null, val accessToken: String? = null, val refreshToken: String? = null, val message: String? = null)
data class BookingRequest(val destinationId: Int, val bookingDate: String? = null, val status: String = "Draft", val totalPrice: Int = 0)
data class TripRequest(val name: String, val startDate: String? = null, val endDate: String? = null, val notes: String? = null)
data class FavoriteRequest(val destinationId: Int, val note: String? = null)
data class DestinationRequest(val name: String, val city: String, val category: String, val description: String = "", val price: Int = 0)

interface BackendApi {
    @POST("api/auth/register") suspend fun register(@Body body: RegisterRequest): AuthResponse
    @POST("api/auth/login") suspend fun login(@Body body: AuthRequest): AuthResponse
    @POST("api/auth/refresh") suspend fun refresh(@Body body: Map<String, String>): AuthResponse
    @GET("api/auth/me") suspend fun me(): ApiEnvelope<User>

    @GET("api/users") suspend fun getUsers(): ApiEnvelope<List<User>>

    @GET("api/destinations") suspend fun getDestinations(@Query("q") query: String = ""): ApiEnvelope<List<Destination>>
    @GET("api/destinations/{id}") suspend fun getDestination(@Path("id") id: Int): ApiEnvelope<Destination>
    @POST("api/destinations") suspend fun createDestination(@Body body: DestinationRequest): ApiEnvelope<Destination>
    @PUT("api/destinations/{id}") suspend fun updateDestination(@Path("id") id: Int, @Body body: DestinationRequest): ApiEnvelope<Destination>
    @DELETE("api/destinations/{id}") suspend fun deleteDestination(@Path("id") id: Int): ApiEnvelope<Any>
    @GET("api/bookings") suspend fun getBookings(): ApiEnvelope<List<Booking>>
    @POST("api/bookings") suspend fun createBooking(@Body body: BookingRequest): ApiEnvelope<Booking>
    @PUT("api/bookings/{id}") suspend fun updateBooking(@Path("id") id: Int, @Body body: BookingRequest): ApiEnvelope<Booking>
    @DELETE("api/bookings/{id}") suspend fun deleteBooking(@Path("id") id: Int): ApiEnvelope<Any>
    @PATCH("api/bookings/{id}/status") suspend fun updateBookingStatus(@Path("id") id: Int, @Body body: Map<String, String>): ApiEnvelope<Booking>
    @GET("api/trips") suspend fun getTrips(): ApiEnvelope<List<Trip>>
    @POST("api/trips") suspend fun createTrip(@Body body: TripRequest): ApiEnvelope<Trip>
    @PUT("api/trips/{id}") suspend fun updateTrip(@Path("id") id: Int, @Body body: TripRequest): ApiEnvelope<Trip>
    @DELETE("api/trips/{id}") suspend fun deleteTrip(@Path("id") id: Int): ApiEnvelope<Any>
    @GET("api/favorites") suspend fun getFavorites(): ApiEnvelope<List<Favorite>>
    @POST("api/favorites") suspend fun addFavorite(@Body body: FavoriteRequest): ApiEnvelope<Favorite>
    @DELETE("api/favorites/{destinationId}") suspend fun deleteFavorite(@Path("destinationId") destinationId: Int): ApiEnvelope<Any>
}
