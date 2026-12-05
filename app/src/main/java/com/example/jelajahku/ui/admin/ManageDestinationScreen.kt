package com.example.jelajahku.ui.admin

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.jelajahku.data.model.Destination

@Composable
fun ManageDestinationScreen(destinations: List<Destination>, onAdd: () -> Unit, onEdit: (Destination) -> Unit, onDelete: (Destination) -> Unit) {
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) { Text("Kelola destinasi", style = MaterialTheme.typography.headlineSmall); Button(onAdd) { Text("Tambah") } }
        Spacer(Modifier.height(12.dp))
        destinations.forEach { destination -> Card(Modifier.fillMaxWidth().padding(vertical = 4.dp)) { ListItem(headlineContent = { Text(destination.name) }, supportingContent = { Text(destination.city) }, trailingContent = { Row { TextButton({ onEdit(destination) }) { Text("Edit") }; TextButton({ onDelete(destination) }) { Text("Hapus") } } }) } }
    }
}

@Composable fun DestinationManagementList() { Text("Kelola data destinasi") }

