package com.example.jelajahku.ui.admin

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun AddDestinationScreen(
    onSave: (name: String, city: String, category: String, description: String, price: Int) -> Unit,
    onBack: () -> Unit
) {
    var name by remember { mutableStateOf("") }
    var city by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }

    val kategori = listOf("Pantai", "Gunung", "Budaya", "Kuliner")

    Column(Modifier.fillMaxSize().padding(20.dp).verticalScroll(rememberScrollState())) {
        Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
            IconButton(onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali") }
            Text("Tambah destinasi", style = MaterialTheme.typography.headlineSmall)
        }
        Spacer(Modifier.height(12.dp))

        OutlinedTextField(name, { name = it }, Modifier.fillMaxWidth(), label = { Text("Nama destinasi") }, singleLine = true)
        Spacer(Modifier.height(10.dp))
        OutlinedTextField(city, { city = it }, Modifier.fillMaxWidth(), label = { Text("Kota") }, singleLine = true)
        Spacer(Modifier.height(10.dp))
        Text("Kategori", style = MaterialTheme.typography.labelLarge)
        Spacer(Modifier.height(6.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            kategori.forEach { item ->
                FilterChip(
                    selected = category == item,
                    onClick = { category = item },
                    label = { Text(item) }
                )
            }
        }
        Spacer(Modifier.height(10.dp))
        OutlinedTextField(description, { description = it }, Modifier.fillMaxWidth(), label = { Text("Deskripsi") })
        Spacer(Modifier.height(10.dp))
        OutlinedTextField(
            price,
            { price = it.filter { c -> c.isDigit() } },
            Modifier.fillMaxWidth(),
            label = { Text("Harga tiket (Rp)") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        Spacer(Modifier.height(20.dp))
        Button(
            onClick = { onSave(name.trim(), city.trim(), category, description.trim(), price.toIntOrNull() ?: 0) },
            Modifier.fillMaxWidth(),
            enabled = name.isNotBlank() && city.isNotBlank() && category.isNotBlank()
        ) { Text("Simpan") }
        TextButton(onBack, Modifier.fillMaxWidth()) { Text("Batal") }
    }
}

@Composable fun DestinationForm(onSubmit: () -> Unit) { Button(onSubmit) { Text("Simpan") } }

