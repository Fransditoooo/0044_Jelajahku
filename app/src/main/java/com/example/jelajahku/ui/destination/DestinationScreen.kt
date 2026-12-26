package com.example.jelajahku.ui.destination

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Place
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.jelajahku.data.model.Destination
import com.example.jelajahku.ui.components.DestinationImage
import com.example.jelajahku.ui.components.EmptyStateCard
import com.example.jelajahku.ui.components.JelajahCard
import com.example.jelajahku.ui.components.SearchField
import com.example.jelajahku.ui.components.StatusBadge
import com.example.jelajahku.ui.components.formatRupiah

@Composable
fun DestinationScreen(destinations: List<Destination>, query: String, onQueryChange: (String) -> Unit, onDestinationClick: (Destination) -> Unit) {
    val filtered = destinations.filter {
        query.isBlank() || it.name.contains(query, true) || it.city.contains(query, true) ||
            it.category.contains(query, true)
    }
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp),
        contentPadding = PaddingValues(top = 12.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                "Jelajah destinasi",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Text(
                if (query.isBlank()) "${filtered.size} destinasi siap dikunjungi"
                else "${filtered.size} hasil untuk \"$query\"",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(12.dp))
            SearchField(query, onQueryChange)
        }

        if (filtered.isEmpty()) {
            item {
                EmptyStateCard(
                    icon = Icons.Outlined.Place,
                    title = "Destinasi tidak ditemukan",
                    message = "Coba kata kunci lain, misalnya nama kota atau kategori wisata."
                )
            }
        } else {
            items(filtered, key = { it.id }) { destination ->
                JelajahCard(Modifier.fillMaxWidth(), onClick = { onDestinationClick(destination) }) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        DestinationImage(
                            imageUrl = destination.imageUrl,
                            contentDescription = destination.name,
                            modifier = Modifier.size(84.dp),
                            cornerRadius = 16.dp,
                            iconSize = 32.dp
                        )
                        Spacer(Modifier.width(14.dp))
                        Column(Modifier.weight(1f)) {
                            Text(
                                destination.name,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                            Spacer(Modifier.height(2.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    Icons.Outlined.Place,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(14.dp)
                                )
                                Spacer(Modifier.width(4.dp))
                                Text(
                                    "${destination.city} • ${destination.category}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Spacer(Modifier.height(6.dp))
                            StatusBadge(
                                text = "Mulai ${formatRupiah(destination.price)}",
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }
        }
    }
}

