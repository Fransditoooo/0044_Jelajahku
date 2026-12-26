package com.example.jelajahku.ui.trip

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.jelajahku.data.model.Trip
import com.example.jelajahku.ui.components.DateField

@Composable
fun EditTripScreen(trip: Trip, onSave: (Trip) -> Unit, onBack: () -> Unit) {
    var title by remember { mutableStateOf(trip.title) }
    var destination by remember { mutableStateOf(trip.destination.orEmpty()) }
    var startDate by remember { mutableStateOf(trip.startDate) }
    var endDate by remember { mutableStateOf(trip.endDate) }
    val tanggalTerbalik = startDate != null && endDate != null && endDate!! < startDate!!
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
            IconButton(onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali") }
            Text("Edit trip", style = MaterialTheme.typography.headlineSmall)
        }
        Spacer(Modifier.height(16.dp))
        OutlinedTextField(title, { title = it }, Modifier.fillMaxWidth(), label = { Text("Judul trip") })
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(destination, { destination = it }, Modifier.fillMaxWidth(), label = { Text("Tujuan") })
        Spacer(Modifier.height(12.dp))
        DateField("Tanggal mulai", startDate, { startDate = it })
        Spacer(Modifier.height(12.dp))
        DateField("Tanggal selesai", endDate, { endDate = it })
        if (tanggalTerbalik) {
            Spacer(Modifier.height(8.dp))
            Text(
                "Tanggal selesai tidak boleh lebih awal dari tanggal mulai",
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall
            )
        }
        Spacer(Modifier.height(20.dp))
        Button(
            { onSave(trip.copy(title = title.trim(), destination = destination.trim(), startDate = startDate, endDate = endDate)) },
            Modifier.fillMaxWidth(),
            enabled = title.isNotBlank() && destination.isNotBlank() && !tanggalTerbalik
        ) { Text("Simpan perubahan") }
        TextButton(onBack, Modifier.fillMaxWidth()) { Text("Batal") }
    }
}

@Composable
fun EditTripForm(onSubmit: () -> Unit) { Button(onSubmit) { Text("Simpan") } }

