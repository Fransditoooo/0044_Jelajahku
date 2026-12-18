package com.example.jelajahku.ui.destination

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
import com.example.jelajahku.ui.components.SearchField

@Composable
fun DestinationScreen(destinations: List<Destination>, query: String, onQueryChange: (String) -> Unit, onDestinationClick: (Destination) -> Unit) {
    val filtered = destinations.filter {
        query.isBlank() || it.name.contains(query, true) || it.city.contains(query, true) ||
            it.category.contains(query, true)
    }
    LazyColumn(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { Text("Jelajah destinasi", style = MaterialTheme.typography.headlineSmall); SearchField(query, onQueryChange) }
        if (filtered.isEmpty() && query.isNotBlank()) {
            item { Text("Tidak ada destinasi yang cocok dengan \"$query\".", color = MaterialTheme.colorScheme.onSurfaceVariant) }
        }
        items(filtered, key = { it.id }) { destination ->
            Card(onClick = { onDestinationClick(destination) }, Modifier.fillMaxWidth()) {
                Row(Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
                    DestinationImage(
                        imageUrl = destination.imageUrl,
                        contentDescription = destination.name,
                        modifier = Modifier.size(72.dp),
                        cornerRadius = 10.dp,
                        iconSize = 28.dp
                    )
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text(destination.name, fontWeight = FontWeight.Bold)
                        Text(
                            "${destination.city} • ${destination.category}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            "Mulai Rp${destination.price}",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }
    }
}

