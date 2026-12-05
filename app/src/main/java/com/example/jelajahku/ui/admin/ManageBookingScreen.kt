package com.example.jelajahku.ui.admin

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.jelajahku.data.model.Booking

@Composable
fun ManageBookingScreen(bookings: List<Booking>, onStatusChange: (Booking, String) -> Unit) {
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        Text("Kelola booking", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(12.dp))
        bookings.forEach { booking -> Card(Modifier.fillMaxWidth().padding(vertical = 4.dp)) { ListItem(headlineContent = { Text(booking.destination) }, supportingContent = { Text("${booking.date} • ${booking.status}") }, trailingContent = { TextButton({ onStatusChange(booking, "Dikonfirmasi") }) { Text("Konfirmasi") } }) } }
    }
}

@Composable fun BookingManagementList() { Text("Kelola data booking") }

