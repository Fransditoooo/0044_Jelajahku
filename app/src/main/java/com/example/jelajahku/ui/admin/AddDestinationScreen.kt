package com.example.jelajahku.ui.admin

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AddDestinationScreen(onSave: (String, String, String) -> Unit, onBack: () -> Unit) {
    var name by remember { mutableStateOf("") }; var city by remember { mutableStateOf("") }; var category by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().padding(20.dp)) { Text("Tambah destinasi", style = MaterialTheme.typography.headlineSmall); Spacer(Modifier.height(16.dp)); OutlinedTextField(name, { name = it }, Modifier.fillMaxWidth(), label = { Text("Nama") }); OutlinedTextField(city, { city = it }, Modifier.fillMaxWidth(), label = { Text("Kota") }); OutlinedTextField(category, { category = it }, Modifier.fillMaxWidth(), label = { Text("Kategori") }); Spacer(Modifier.height(20.dp)); Button({ onSave(name, city, category) }, Modifier.fillMaxWidth(), enabled = name.isNotBlank() && city.isNotBlank()) { Text("Simpan") }; TextButton(onBack, Modifier.fillMaxWidth()) { Text("Batal") } }
}

@Composable fun DestinationForm(onSubmit: () -> Unit) { Button(onSubmit) { Text("Simpan") } }

