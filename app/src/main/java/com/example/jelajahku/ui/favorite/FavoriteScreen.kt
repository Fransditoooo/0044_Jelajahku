package com.example.jelajahku.ui.favorite

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.jelajahku.data.model.Destination
import com.example.jelajahku.ui.components.DestinationImage

@Composable
fun FavoriteScreen(
    favorites: List<Destination>,
    onDestinationClick: (Destination) -> Unit,
    onRemove: (Destination) -> Unit = {}
) {
    LazyColumn(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        item {
            Text("Favorit saya", style = MaterialTheme.typography.headlineSmall)
            Text("Destinasi yang kamu simpan untuk dikunjungi nanti.", color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        items(favorites, key = { it.id }) { destination ->
            Card(onClick = { onDestinationClick(destination) }, modifier = Modifier.fillMaxWidth()) {
                Row(Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
                    DestinationImage(
                        imageUrl = destination.imageUrl,
                        contentDescription = destination.name,
                        modifier = Modifier.size(64.dp),
                        cornerRadius = 10.dp,
                        iconSize = 26.dp
                    )
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text(destination.name, fontWeight = FontWeight.Bold)
                        Text(destination.city, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    TextButton({ onRemove(destination) }) { Text("Hapus") }
                }
            }
        }
    }
}

@Composable
fun EmptyFavoriteScreen() {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Belum ada destinasi favorit", style = MaterialTheme.typography.titleMedium)
            Text("Simpan destinasi dari halaman detail.", color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

