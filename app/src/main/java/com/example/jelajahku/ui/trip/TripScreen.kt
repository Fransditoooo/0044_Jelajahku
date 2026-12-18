package com.example.jelajahku.ui.trip

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.jelajahku.data.model.Trip
import com.example.jelajahku.ui.components.tripDateRange

@Composable
fun TripScreen(
    trips: List<Trip>,
    onAddTrip: () -> Unit,
    onTripClick: (Trip) -> Unit,
    onDelete: (Trip) -> Unit = {},
    onBack: () -> Unit = {}
) {
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
            IconButton(onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali") }
            Text("Trip saya", Modifier.weight(1f), style = MaterialTheme.typography.headlineSmall)
            Button(onClick = onAddTrip) { Text("Tambah") }
        }
        Spacer(Modifier.height(16.dp))
        if (trips.isEmpty()) Text("Belum ada trip. Tekan Tambah untuk membuat rencana perjalanan.")
        trips.forEach { trip ->
            Card(onClick = { onTripClick(trip) }, modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp)) {
                ListItem(
                    headlineContent = { Text(trip.title) },
                    supportingContent = { Text("${trip.destination}\n${tripDateRange(trip.startDate, trip.endDate)}") },
                    trailingContent = { TextButton({ onDelete(trip) }) { Text("Hapus") } }
                )
            }
        }
    }
}

