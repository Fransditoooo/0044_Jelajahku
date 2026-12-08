package com.example.jelajahku.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jelajahku.data.model.Destination
import com.example.jelajahku.data.repository.DestinationRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DestinationViewModel(private val repository: DestinationRepository = DestinationRepository()) : ViewModel() {
    private val _destinations = MutableStateFlow<List<Destination>>(emptyList())
    val destinations: StateFlow<List<Destination>> = _destinations
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading
    private val _message = MutableStateFlow("")
    val message: StateFlow<String> = _message

    fun load(query: String = "") {
        viewModelScope.launch {
            _isLoading.value = true
            runCatching { repository.getAll(query) }
                .onSuccess { _destinations.value = it; _message.value = "" }
                .onFailure { _message.value = it.message ?: "Gagal memuat destinasi" }
            _isLoading.value = false
        }
    }
}
