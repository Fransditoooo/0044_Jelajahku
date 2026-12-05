package com.example.jelajahku.ui.admin

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.jelajahku.data.model.Destination

@Composable
fun EditDestinationScreen(destination: Destination, onSave: (Destination) -> Unit, onBack: () -> Unit) {
    var name by remember { mutableStateOf(destination.name) }
    var city by remember { mutableStateOf(destination.city) }
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        Text("Edit destinasi", style = MaterialTheme.typography.headlineSmall)
        OutlinedTextField(name, { name = it }, Modifier.fillMaxWidth(), label = { Text("Nama") })
        OutlinedTextField(city, { city = it }, Modifier.fillMaxWidth(), label = { Text("Kota") })
        Spacer(Modifier.height(16.dp))
        Button({ onSave(destination.copy(name = name, city = city)) }, Modifier.fillMaxWidth()) { Text("Simpan") }
        TextButton(onBack, Modifier.fillMaxWidth()) { Text("Batal") }
    }
}

@Composable fun EditDestinationForm(onSubmit: () -> Unit) { Button(onSubmit) { Text("Simpan") } }

