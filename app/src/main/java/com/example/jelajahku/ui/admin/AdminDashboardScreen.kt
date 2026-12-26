package com.example.jelajahku.ui.admin

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
fun AdminDashboardScreen(
    bookings: List<Booking>,
    destinationCount: Int,
    onApproveBooking: (Booking) -> Unit,
    onRejectBooking: (Booking) -> Unit,
    onAddDestination: () -> Unit,
    onManageDestinations: () -> Unit = {},
    onManageBookings: () -> Unit = {},
    onManageUsers: () -> Unit = {},
    onBack: () -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("Dashboard Admin", style = MaterialTheme.typography.headlineSmall)
            Text("Kelola data aplikasi JelajahKu", color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                AdminMetric("Destinasi", destinationCount.toString(), Modifier.weight(1f))
                AdminMetric("Booking", bookings.size.toString(), Modifier.weight(1f))
            }
        }
        item {
            Button(onClick = onAddDestination, modifier = Modifier.fillMaxWidth()) {
                Text("+ Tambah Destinasi")
            }
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedButton(onManageDestinations, Modifier.weight(1f)) { Text("Kelola destinasi") }
                OutlinedButton(onManageBookings, Modifier.weight(1f)) { Text("Kelola booking") }
            }
        }
        item {
            OutlinedButton(onManageUsers, Modifier.fillMaxWidth()) { Text("Kelola pengguna") }
        }
        item {
            Text("Pesanan user", style = MaterialTheme.typography.titleLarge)
        }
        if (bookings.isEmpty()) {
            item { Text("Belum ada pesanan masuk.") }
        } else {
            items(bookings, key = { it.id }) { booking ->
                BookingAdminCard(
                    booking = booking,
                    onApprove = { onApproveBooking(booking) },
                    onReject = { onRejectBooking(booking) }
                )
            }
        }
        item {
            OutlinedButton(onClick = onBack, modifier = Modifier.fillMaxWidth()) {
                Text("Kembali ke Profil")
            }
        }
    }
}

@Composable
private fun BookingAdminCard(
    booking: Booking,
    onApprove: () -> Unit,
    onReject: () -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            Text(booking.destination, style = MaterialTheme.typography.titleMedium)
            Text("Tanggal: ${booking.date.toDisplayDate()}")
            Text("Status: ${bookingStatusLabel(booking.status)}")
            Text("Total: ${com.example.jelajahku.ui.components.formatRupiah(booking.totalPrice)}")
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = onApprove, enabled = !isBookingApproved(booking.status)) {
                    Text("Setujui")
                }
                OutlinedButton(onClick = onReject, enabled = !isBookingRejected(booking.status)) {
                    Text("Tolak")
                }
            }
        }
    }
}

@Composable
private fun AdminMetric(label: String, value: String, modifier: Modifier = Modifier) {
    Card(modifier) {
        Column(Modifier.padding(16.dp)) {
            Text(value, style = MaterialTheme.typography.headlineMedium)
            Text(label)
        }
    }
}

