package com.example.jelajahku.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jelajahku.data.model.Destination
import com.example.jelajahku.data.remote.apiService
import com.example.jelajahku.data.repository.DestinationRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DestinationViewModel(private val repository: DestinationRepository = DestinationRepository(apiService())) : ViewModel() {
    private val _destinations = MutableStateFlow<List<Destination>>(emptyList())
    val destinations: StateFlow<List<Destination>> = _destinations
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    fun load(query: String = "") {
        viewModelScope.launch {
            _isLoading.value = true
            _destinations.value = repository.getAll(query)
            _isLoading.value = false
        }
    }
}

