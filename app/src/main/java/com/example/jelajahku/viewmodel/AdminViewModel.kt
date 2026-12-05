package com.example.jelajahku.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class AdminViewModel : ViewModel() {
    private val _destinationCount = MutableStateFlow(0)
    val destinationCount: StateFlow<Int> = _destinationCount
    private val _bookingCount = MutableStateFlow(0)
    val bookingCount: StateFlow<Int> = _bookingCount

    fun updateSummary(destinations: Int, bookings: Int) {
        _destinationCount.value = destinations
        _bookingCount.value = bookings
    }
}


