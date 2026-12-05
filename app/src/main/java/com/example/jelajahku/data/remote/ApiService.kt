package com.example.jelajahku.data.remote

import com.example.jelajahku.data.model.*

interface ApiService {
    suspend fun getDestinations(query: String = ""): List<Destination>
    suspend fun getTrips(): List<Trip>
    suspend fun getBookings(): List<Booking>
    suspend fun getFavorites(): List<Favorite>
}

class DemoApiService : ApiService {
    private val destinations = listOf(
        Destination(1, "Pantai Kelingking", "Nusa Penida", "Pantai", "Tebing ikonik dengan pemandangan laut.", 250000),
        Destination(2, "Gunung Bromo", "Probolinggo", "Gunung", "Nikmati matahari terbit.", 35000),
        Destination(3, "Lawang Sewu", "Semarang", "Budaya", "Bangunan bersejarah.", 20000),
        Destination(4, "Pantai Parangtritis", "Yogyakarta", "Pantai", "Pantai dengan gumuk pasir dan sunset indah.", 15000),
        Destination(5, "Pantai Pink", "Lombok", "Pantai", "Pasir pantai berwarna merah muda.", 100000),
        Destination(6, "Pantai Tanjung Tinggi", "Belitung", "Pantai", "Batu granit besar dan air jernih.", 10000),
        Destination(7, "Gunung Rinjani", "Lombok", "Gunung", "Pendakian dengan pemandangan Danau Segara Anak.", 150000),
        Destination(8, "Gunung Prau", "Wonosobo", "Gunung", "Jalur pendakian ramah pemula dengan golden sunrise.", 25000),
        Destination(9, "Gunung Semeru", "Lumajang", "Gunung", "Gunung tertinggi di Pulau Jawa.", 150000),
        Destination(10, "Candi Borobudur", "Magelang", "Budaya", "Warisan budaya dunia dengan relief bersejarah.", 50000),
        Destination(11, "Keraton Yogyakarta", "Yogyakarta", "Budaya", "Pusat budaya dan sejarah Kesultanan Yogyakarta.", 15000),
        Destination(12, "Tanah Lot", "Tabanan", "Budaya", "Pura di atas batu karang dengan sunset ikonik.", 60000),
        Destination(13, "Pempek", "Palembang", "Kuliner", "Kuliner khas Palembang dengan kuah cuko.", 25000),
        Destination(14, "Gudeg Yu Djum", "Yogyakarta", "Kuliner", "Gudeg khas Yogyakarta dengan cita rasa manis.", 30000),
        Destination(15, "Sate Maranggi", "Purwakarta", "Kuliner", "Sate sapi khas Sunda dengan bumbu tradisional.", 35000),
        Destination(16, "Rendang Padang", "Padang", "Kuliner", "Masakan daging khas Minangkabau.", 40000)
    )
    override suspend fun getDestinations(query: String) = destinations.filter { query.isBlank() || it.name.contains(query, true) || it.city.contains(query, true) }
    override suspend fun getTrips() = listOf(Trip(1, title = "Liburan Semarang", destination = "Kota Lama", startDate = "12 Juni 2026", endDate = "14 Juni 2026", budget = 1000000))
    override suspend fun getBookings() = listOf(Booking(1, destinationId = 1, destination = "Pantai Kelingking", date = "20 Juni 2026", status = "Menunggu", totalPrice = 25000))
    override suspend fun getFavorites() = listOf(Favorite(1, destinationId = destinations.first().id, name = destinations.first().name, city = destinations.first().city, category = destinations.first().category, price = destinations.first().price))
}


