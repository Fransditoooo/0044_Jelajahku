package com.example.jelajahku.ui.favorite

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.jelajahku.data.model.Destination

@Composable
fun FavoriteScreen(
    favorites: List<Destination>,
    onDestinationClick: (Destination) -> Unit,
    onRemove: (Destination) -> Unit = {}
) {
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        Text("Favorit saya", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(16.dp))
        favorites.forEach { destination ->
            Card(onClick = { onDestinationClick(destination) }, modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp)) {
                ListItem(headlineContent = { Text(destination.name) }, supportingContent = { Text(destination.city) })
            }
        }
    }
}

@Composable
fun EmptyFavoriteScreen() {
    Box(Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) { Text("Belum ada destinasi favorit") }
}

