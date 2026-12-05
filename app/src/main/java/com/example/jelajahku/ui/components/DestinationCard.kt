package com.example.jelajahku.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.jelajahku.data.model.Destination

@Composable
fun DestinationCard(destination: Destination, onClick: () -> Unit = {}, onFavoriteClick: () -> Unit = {}) {
    Card(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        ListItem(
            headlineContent = { Text(destination.name) },
            supportingContent = { Text("${destination.city} • ${destination.category}\nMulai Rp${destination.price}") },
            trailingContent = { TextButton(onClick = onFavoriteClick) { Text("Simpan") } }
        )
    }
}


