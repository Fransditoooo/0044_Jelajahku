package com.example.jelajahku.ui.booking

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.jelajahku.data.model.Booking
import com.example.jelajahku.ui.components.toDisplayDate

@Composable
fun DetailBookingScreen(booking: Booking, onBack: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, "Kembali") }
        Text("Detail booking", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(20.dp))
        Text(booking.destination, style = MaterialTheme.typography.titleLarge)
        Text("Tanggal: ${booking.date.toDisplayDate()}")
        Text("Status: ${booking.status}")
        Text("Total: Rp${booking.totalPrice}")
    }
}


