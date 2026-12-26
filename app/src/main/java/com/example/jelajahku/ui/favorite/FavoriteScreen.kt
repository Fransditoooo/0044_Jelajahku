package com.example.jelajahku.ui.favorite

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Place
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.jelajahku.data.model.Destination
import com.example.jelajahku.ui.components.DestinationImage
import com.example.jelajahku.ui.components.EmptyStateCard
import com.example.jelajahku.ui.components.JelajahCard
import com.example.jelajahku.ui.components.StatusBadge
import com.example.jelajahku.ui.components.formatRupiah

@Composable
fun FavoriteScreen(
    favorites: List<Destination>,
    onDestinationClick: (Destination) -> Unit,
    onRemove: (Destination) -> Unit = {}
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp),
        contentPadding = PaddingValues(top = 12.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                "Favorit saya",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Text(
                if (favorites.isEmpty()) "Belum ada destinasi tersimpan."
                else "${favorites.size} destinasi kamu simpan untuk dikunjungi nanti.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        items(favorites, key = { it.id }) { destination ->
            JelajahCard(Modifier.fillMaxWidth(), onClick = { onDestinationClick(destination) }) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    DestinationImage(
                        imageUrl = destination.imageUrl,
                        contentDescription = destination.name,
                        modifier = Modifier.size(76.dp),
                        cornerRadius = 16.dp,
                        iconSize = 30.dp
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
                    IconButton(onClick = { onRemove(destination) }) {
                        Icon(
                            Icons.Filled.Favorite,
                            contentDescription = "Hapus dari favorit",
                            tint = Color(0xFFE53935)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun EmptyFavoriteScreen() {
    Box(Modifier.fillMaxSize().padding(20.dp), contentAlignment = Alignment.Center) {
        EmptyStateCard(
            icon = Icons.Outlined.FavoriteBorder,
            title = "Belum ada destinasi favorit",
            message = "Tekan Simpan ke Favorit di halaman detail destinasi agar mudah kamu temukan lagi."
        )
    }
}

