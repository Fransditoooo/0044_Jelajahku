package com.example.jelajahku.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jelajahku.data.model.Booking
import com.example.jelajahku.data.remote.BookingRequest
import com.example.jelajahku.data.repository.BackendBookingRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class BookingViewModel(private val repository: BackendBookingRepository = BackendBookingRepository()) : ViewModel() {
    private val _bookings = MutableStateFlow<List<Booking>>(emptyList())
    val bookings: StateFlow<List<Booking>> = _bookings
    private val _message = MutableStateFlow("")
    val message: StateFlow<String> = _message

    fun load() = viewModelScope.launch {
        runCatching { repository.getAll() }.onSuccess { _bookings.value = it }.onFailure { _message.value = it.message ?: "Gagal memuat booking" }
    }

    fun create(request: BookingRequest) = viewModelScope.launch {
        runCatching { repository.create(request) }.onSuccess { if (it != null) _bookings.value = listOf(it) + _bookings.value }.onFailure { _message.value = it.message ?: "Gagal membuat booking" }
    }

    fun delete(id: Int) = viewModelScope.launch {
        runCatching { repository.delete(id) }.onSuccess { if (it) _bookings.value = _bookings.value.filterNot { booking -> booking.id == id } }.onFailure { _message.value = it.message ?: "Gagal menghapus booking" }
    }
}
