package com.example.jelajahku.ui.home

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.TravelExplore
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.jelajahku.data.model.Destination
import com.example.jelajahku.ui.components.CategoryChip
import com.example.jelajahku.ui.components.SearchField
import com.example.jelajahku.ui.components.SectionHeader

@Composable
fun HomeScreen(destinations: List<Destination>, query: String, onQueryChange: (String) -> Unit, onExploreClick: () -> Unit, onCategoryClick: (String) -> Unit = {}, onFavoriteClick: (Destination) -> Unit = {}, message: String = "", modifier: Modifier = Modifier) {
    LazyColumn(modifier.fillMaxSize().padding(horizontal = 20.dp), verticalArrangement = Arrangement.spacedBy(18.dp)) {
        item { Spacer(Modifier.height(12.dp)); Text("Halo, Jelajahers!", color = MaterialTheme.colorScheme.primary); Text("Mau menjelajah ke mana hari ini?", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold); Spacer(Modifier.height(12.dp)); SearchField(query, onQueryChange) }
        if (message.isNotBlank()) item { Text(message, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodyMedium) }
        item { Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary)) { Row(Modifier.fillMaxWidth().padding(20.dp), verticalAlignment = Alignment.CenterVertically) { Column(Modifier.weight(1f)) { Text("Rencanakan perjalananmu", color = Color.White, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold); Text("Simpan itinerary agar liburan lebih teratur.", color = Color.White.copy(alpha = .85f)) }; Icon(Icons.Default.TravelExplore, null, Modifier.size(58.dp), tint = Color.White) } } }
        item { SectionHeader("Destinasi populer", "Lihat semua", onExploreClick) }
        items(destinations.take(2).size) { index -> DestinationPreview(destinations[index], onFavoriteClick) }
        item { SectionHeader("Kategori") }
        item { Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(10.dp)) { listOf("Pantai", "Gunung", "Budaya", "Kuliner").forEach { category -> CategoryChip(category, onClick = { onCategoryClick(category) }) } } }
    }
}

@Composable
private fun DestinationPreview(destination: Destination, onFavoriteClick: (Destination) -> Unit) {
    Card(Modifier.fillMaxWidth()) { Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) { Icon(Icons.Default.TravelExplore, null, Modifier.size(52.dp), tint = MaterialTheme.colorScheme.primary); Spacer(Modifier.width(14.dp)); Column(Modifier.weight(1f)) { Text(destination.name, fontWeight = FontWeight.Bold); Text(destination.city, color = MaterialTheme.colorScheme.onSurfaceVariant); Text("Mulai Rp${destination.price}", color = MaterialTheme.colorScheme.primary) }; TextButton(onClick = { onFavoriteClick(destination) }) { Text("Lihat") } } }
}

