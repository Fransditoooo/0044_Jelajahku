package com.example.jelajahku.ui.booking

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.jelajahku.data.model.Booking

@Composable
fun BookingScreen(bookings: List<Booking>, onBookingClick: (Booking) -> Unit, onDelete: (Booking) -> Unit, onConfirm: (Booking) -> Unit) {
    LazyColumn(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { Text("Booking saya", style = MaterialTheme.typography.headlineSmall); Text("Periksa dan konfirmasi destinasi sebelum dikirim ke admin.") }
        if (bookings.isEmpty()) item { Text("Belum ada destinasi di booking.") }
        else items(bookings, key = { it.id }) { booking ->
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Text(booking.destination, style = MaterialTheme.typography.titleMedium)
                    Text("Tanggal perjalanan: ${booking.date}")
                    val statusColor = when {
                        booking.status.contains("Disetujui", true) -> Color(0xFF1565C0)
                        booking.status.contains("Ditolak", true) -> Color(0xFFC62828)
                        else -> MaterialTheme.colorScheme.tertiary
                    }
                    Text(
                        text = when {
                            booking.status.contains("Disetujui", true) -> "Booking Anda sudah disetujui"
                            booking.status.contains("Ditolak", true) -> "Booking Anda ditolak oleh admin"
                            else -> "Booking menunggu persetujuan admin"
                        },
                        color = statusColor,
                        style = MaterialTheme.typography.labelLarge
                    )
                    Text("Harga: Rp${booking.totalPrice}")
                    booking.bookedAt?.let { Text("Dipesan pada: $it") }
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton({ onBookingClick(booking) }, enabled = booking.status == "Draft") { Text("Edit") }
                        OutlinedButton({ onDelete(booking) }, enabled = booking.status == "Draft") { Text("Hapus") }
                    }
                    Spacer(Modifier.height(8.dp))
                    Button({ onConfirm(booking) }, Modifier.fillMaxWidth(), enabled = booking.status == "Draft") { Text("Konfirmasi Booking") }
                }
            }
        }
    }
}

@Composable
fun EmptyBookingScreen() { Box(Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) { Text("Belum ada booking") } }

