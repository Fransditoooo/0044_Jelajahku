package com.example.jelajahku.ui.trip

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.jelajahku.ui.components.DateField

@Composable
fun AddTripScreen(
    onSave: (String, String, String?, String?) -> Unit,
    onBack: () -> Unit
) {
    var title by remember { mutableStateOf("") }
    var destination by remember { mutableStateOf("") }
    var startDate by remember { mutableStateOf<String?>(null) }
    var endDate by remember { mutableStateOf<String?>(null) }
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        Text("Tambah trip", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(20.dp))
        OutlinedTextField(title, { title = it }, Modifier.fillMaxWidth(), label = { Text("Judul trip") })
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(destination, { destination = it }, Modifier.fillMaxWidth(), label = { Text("Tujuan") })
        Spacer(Modifier.height(12.dp))
        DateField("Tanggal mulai", startDate, { startDate = it })
        Spacer(Modifier.height(12.dp))
        DateField("Tanggal selesai", endDate, { endDate = it })
        Spacer(Modifier.height(20.dp))
        Button(
            { onSave(title, destination, startDate, endDate) },
            Modifier.fillMaxWidth(),
            enabled = title.isNotBlank() && destination.isNotBlank()
        ) { Text("Simpan trip") }
        TextButton(onBack, Modifier.fillMaxWidth()) { Text("Batal") }
    }
}

@Composable
fun TripForm(onSubmit: () -> Unit) { Button(onSubmit) { Text("Simpan") } }


