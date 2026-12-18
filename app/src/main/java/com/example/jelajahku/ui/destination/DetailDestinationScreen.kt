package com.example.jelajahku.ui.destination

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Landscape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.jelajahku.data.model.Destination

@Composable
fun DetailDestinationScreen(destination: Destination, onBack: () -> Unit, onAddToTrip: () -> Unit, onBook: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, "Kembali") }
        Text(destination.name, style = MaterialTheme.typography.headlineMedium)
        Text("${destination.city} • ${destination.category}", color = MaterialTheme.colorScheme.primary)
        Spacer(Modifier.height(18.dp))
        Card(Modifier.fillMaxWidth().height(180.dp)) { Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Icon(Icons.Default.Landscape, null, Modifier.size(72.dp)) } }
        Spacer(Modifier.height(18.dp))
        Text(destination.description.orEmpty(), style = MaterialTheme.typography.bodyLarge)
        Text("Harga tiket mulai Rp${destination.price}", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(20.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Button(onClick = onAddToTrip, modifier = Modifier.weight(1f)) { Text("Tambah ke Trip") }
            OutlinedButton(onClick = onBook, modifier = Modifier.weight(1f)) { Text("Pesan") }
        }
    }
}

