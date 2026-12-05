package com.example.jelajahku.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jelajahku.data.model.Trip
import com.example.jelajahku.data.remote.TripRequest
import com.example.jelajahku.data.repository.TripRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class TripViewModel(private val repository: TripRepository = TripRepository()) : ViewModel() {
    private val _trips = MutableStateFlow<List<Trip>>(emptyList())
    val trips: StateFlow<List<Trip>> = _trips
    private val _message = MutableStateFlow("")
    val message: StateFlow<String> = _message
    fun load() = viewModelScope.launch { runCatching { repository.getAll() }.onSuccess { _trips.value = it }.onFailure { _message.value = it.message ?: "Gagal memuat trip" } }
    fun create(request: TripRequest) = viewModelScope.launch { runCatching { repository.create(request) }.onSuccess { if (it != null) _trips.value = listOf(it) + _trips.value }.onFailure { _message.value = it.message ?: "Gagal membuat trip" } }
    fun delete(id: Int) = viewModelScope.launch { runCatching { repository.delete(id) }.onSuccess { if (it) _trips.value = _trips.value.filterNot { trip -> trip.id == id } }.onFailure { _message.value = it.message ?: "Gagal menghapus trip" } }
}
