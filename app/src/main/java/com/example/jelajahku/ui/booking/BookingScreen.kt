package com.example.jelajahku.ui.booking

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.jelajahku.data.model.Booking
import com.example.jelajahku.ui.components.DateField
import com.example.jelajahku.ui.components.bookingStatusLabel
import com.example.jelajahku.ui.components.isBookingApproved
import com.example.jelajahku.ui.components.isBookingDraft
import com.example.jelajahku.ui.components.isBookingRejected
import com.example.jelajahku.ui.components.toDisplayDate
import com.example.jelajahku.ui.components.toDisplayDateTime

@Composable
fun BookingScreen(
    bookings: List<Booking>,
    onBookingClick: (Booking) -> Unit,
    onDelete: (Booking) -> Unit,
    onConfirm: (Booking) -> Unit,
    onDateChange: (Booking, String) -> Unit = { _, _ -> },
    onBack: () -> Unit = {}
) {
    // Booking yang sedang diubah tanggal perjalanannya.
    var editing by remember { mutableStateOf<Booking?>(null) }

    LazyColumn(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                IconButton(onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali") }
                Column {
                    Text("Booking saya", style = MaterialTheme.typography.headlineSmall)
                    Text("Periksa dan konfirmasi destinasi sebelum dikirim ke admin.")
                }
            }
        }
        if (bookings.isEmpty()) item { Text("Belum ada destinasi di booking.") }
        else items(bookings, key = { it.id }) { booking ->
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Text(booking.destination, style = MaterialTheme.typography.titleMedium)
                    Text("Tanggal perjalanan: ${booking.date.toDisplayDate()}")
                    val statusColor = when {
                        isBookingApproved(booking.status) -> Color(0xFF1565C0)
                        isBookingRejected(booking.status) -> Color(0xFFC62828)
                        else -> MaterialTheme.colorScheme.tertiary
                    }
                    Text(
                        text = bookingStatusLabel(booking.status),
                        color = statusColor,
                        style = MaterialTheme.typography.labelLarge
                    )
                    Text("Harga: Rp${booking.totalPrice}")
                    booking.bookedAt?.let { Text("Dipesan pada: ${it.toDisplayDateTime()}") }
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton({ editing = booking }, enabled = isBookingDraft(booking.status)) { Text("Atur tanggal") }
                        OutlinedButton({ onBookingClick(booking) }) { Text("Detail") }
                        OutlinedButton({ onDelete(booking) }, enabled = isBookingDraft(booking.status)) { Text("Hapus") }
                    }
                    Spacer(Modifier.height(8.dp))
                    Button({ onConfirm(booking) }, Modifier.fillMaxWidth(), enabled = isBookingDraft(booking.status)) { Text("Konfirmasi Booking") }
                }
            }
        }
    }

    editing?.let { booking ->
        var date by remember(booking.id) { mutableStateOf(booking.date?.takeIf { it.isNotBlank() }) }
        AlertDialog(
            onDismissRequest = { editing = null },
            title = { Text("Tanggal perjalanan") },
            text = {
                Column {
                    Text(booking.destination)
                    Spacer(Modifier.height(12.dp))
                    DateField("Tanggal", date, { date = it })
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    date?.let { onDateChange(booking, it) }
                    editing = null
                }) { Text("Simpan") }
            },
            dismissButton = { TextButton({ editing = null }) { Text("Batal") } }
        )
    }
}

@Composable
fun EmptyBookingScreen() { Box(Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) { Text("Belum ada booking") } }

