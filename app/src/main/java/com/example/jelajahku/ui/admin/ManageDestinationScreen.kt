package com.example.jelajahku.ui.admin

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.jelajahku.data.model.Destination

@Composable
fun ManageDestinationScreen(
    destinations: List<Destination>,
    onAdd: () -> Unit,
    onEdit: (Destination) -> Unit,
    onDelete: (Destination) -> Unit,
    onBack: () -> Unit = {}
) {
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
            IconButton(onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali") }
            Text("Kelola destinasi", Modifier.weight(1f), style = MaterialTheme.typography.headlineSmall)
            Button(onAdd) { Text("Tambah") }
        }
        Spacer(Modifier.height(12.dp))
        if (destinations.isEmpty()) Text("Belum ada destinasi pada basis data.")
        LazyColumn(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            items(destinations, key = { it.id }) { destination ->
                Card(Modifier.fillMaxWidth()) {
                    ListItem(
                        headlineContent = { Text(destination.name) },
                        supportingContent = { Text("${destination.city} • ${destination.category} • ${com.example.jelajahku.ui.components.formatRupiah(destination.price)}") },
                        trailingContent = {
                            Row {
                                TextButton({ onEdit(destination) }) { Text("Edit") }
                                TextButton({ onDelete(destination) }) { Text("Hapus") }
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable fun DestinationManagementList() { Text("Kelola data destinasi") }

