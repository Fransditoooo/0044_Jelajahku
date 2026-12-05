package com.example.jelajahku.ui.destination

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.jelajahku.data.model.Destination
import com.example.jelajahku.ui.components.SearchField

@Composable
fun DestinationScreen(destinations: List<Destination>, query: String, onQueryChange: (String) -> Unit, onDestinationClick: (Destination) -> Unit) {
    val filtered = destinations.filter { query.isBlank() || it.name.contains(query, true) || it.city.contains(query, true) }
    LazyColumn(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { Text("Jelajah destinasi", style = MaterialTheme.typography.headlineSmall); SearchField(query, onQueryChange) }
        items(filtered) { destination -> Card(onClick = { onDestinationClick(destination) }, Modifier.fillMaxWidth()) { ListItem(headlineContent = { Text(destination.name) }, supportingContent = { Text("${destination.city} • ${destination.category}") }) } }
    }
}

