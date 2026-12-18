package com.example.jelajahku.ui.admin

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.jelajahku.data.model.Destination

@Composable
fun EditDestinationScreen(destination: Destination, onSave: (Destination) -> Unit, onBack: () -> Unit) {
    var name by remember { mutableStateOf(destination.name) }
    var city by remember { mutableStateOf(destination.city) }
    var category by remember { mutableStateOf(destination.category) }
    var description by remember { mutableStateOf(destination.description.orEmpty()) }
    var price by remember { mutableStateOf(destination.price.toString()) }
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
            IconButton(onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali") }
            Text("Edit destinasi", style = MaterialTheme.typography.headlineSmall)
        }
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(name, { name = it }, Modifier.fillMaxWidth(), label = { Text("Nama") })
        Spacer(Modifier.height(10.dp))
        OutlinedTextField(city, { city = it }, Modifier.fillMaxWidth(), label = { Text("Kota") })
        Spacer(Modifier.height(10.dp))
        OutlinedTextField(category, { category = it }, Modifier.fillMaxWidth(), label = { Text("Kategori") })
        Spacer(Modifier.height(10.dp))
        OutlinedTextField(description, { description = it }, Modifier.fillMaxWidth(), label = { Text("Deskripsi") })
        Spacer(Modifier.height(10.dp))
        OutlinedTextField(
            price,
            { price = it.filter { c -> c.isDigit() } },
            Modifier.fillMaxWidth(),
            label = { Text("Harga tiket (Rp)") },
            keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(
                keyboardType = androidx.compose.ui.text.input.KeyboardType.Number
            )
        )
        Spacer(Modifier.height(16.dp))
        Button(
            {
                onSave(
                    destination.copy(
                        name = name.trim(),
                        city = city.trim(),
                        category = category.trim(),
                        description = description.trim(),
                        price = price.toIntOrNull() ?: 0
                    )
                )
            },
            Modifier.fillMaxWidth(),
            enabled = name.isNotBlank() && city.isNotBlank() && category.isNotBlank()
        ) { Text("Simpan") }
        TextButton(onBack, Modifier.fillMaxWidth()) { Text("Batal") }
    }
}

@Composable fun EditDestinationForm(onSubmit: () -> Unit) { Button(onSubmit) { Text("Simpan") } }

