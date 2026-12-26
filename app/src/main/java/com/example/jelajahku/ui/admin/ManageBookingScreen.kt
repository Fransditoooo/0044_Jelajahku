package com.example.jelajahku.ui.admin

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.jelajahku.data.model.Booking
import com.example.jelajahku.ui.components.bookingStatusLabel
import com.example.jelajahku.ui.components.isBookingApproved
import com.example.jelajahku.ui.components.isBookingRejected
import com.example.jelajahku.ui.components.toDisplayDate

@Composable
fun ManageBookingScreen(
    bookings: List<Booking>,
    onStatusChange: (Booking, String) -> Unit,
    onBack: () -> Unit = {}
) {
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
            IconButton(onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali") }
            Text("Kelola booking", style = MaterialTheme.typography.headlineSmall)
        }
        Spacer(Modifier.height(12.dp))
        if (bookings.isEmpty()) Text("Belum ada booking masuk.")
        bookings.forEach { booking ->
            Card(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                ListItem(
                    headlineContent = { Text(booking.destination) },
                    supportingContent = { Text("${booking.date.toDisplayDate()} • ${bookingStatusLabel(booking.status)} • ${com.example.jelajahku.ui.components.formatRupiah(booking.totalPrice)}") },
                    trailingContent = {
                        Row {
                            TextButton({ onStatusChange(booking, "Approved") }, enabled = !isBookingApproved(booking.status)) { Text("Setujui") }
                            TextButton({ onStatusChange(booking, "Rejected") }, enabled = !isBookingRejected(booking.status)) { Text("Tolak") }
                        }
                    }
                )
            }
        }
    }
}

@Composable fun BookingManagementList() { Text("Kelola data booking") }

