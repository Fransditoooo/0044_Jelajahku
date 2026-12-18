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
import com.example.jelajahku.ui.components.DestinationImage
import com.example.jelajahku.ui.components.SearchField
import com.example.jelajahku.ui.components.SectionHeader

@Composable
fun HomeScreen(destinations: List<Destination>, query: String, onQueryChange: (String) -> Unit, onExploreClick: () -> Unit, onCategoryClick: (String) -> Unit = {}, onFavoriteClick: (Destination) -> Unit = {}, message: String = "", isLoading: Boolean = false, modifier: Modifier = Modifier) {
    // Saat pengguna mengetik, beranda langsung menyaring destinasi agar hasilnya terlihat.
    val hasilCari = if (query.isBlank()) destinations else destinations.filter {
        it.name.contains(query, true) || it.city.contains(query, true) || it.category.contains(query, true)
    }
    val tampil = if (query.isBlank()) hasilCari.take(5) else hasilCari.take(20)
    LazyColumn(modifier.fillMaxSize().padding(horizontal = 20.dp), verticalArrangement = Arrangement.spacedBy(18.dp)) {
        item { Spacer(Modifier.height(12.dp)); Text("Halo, Jelajahers!", color = MaterialTheme.colorScheme.primary); Text("Mau menjelajah ke mana hari ini?", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold); Spacer(Modifier.height(12.dp)); SearchField(query, onQueryChange) }
        if (message.isNotBlank()) item { Text(message, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodyMedium) }
        if (isLoading) item { Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) { CircularProgressIndicator() } }
        item { Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary)) { Row(Modifier.fillMaxWidth().padding(20.dp), verticalAlignment = Alignment.CenterVertically) { Column(Modifier.weight(1f)) { Text("Rencanakan perjalananmu", color = Color.White, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold); Text("Simpan itinerary agar liburan lebih teratur.", color = Color.White.copy(alpha = .85f)) }; Icon(Icons.Default.TravelExplore, null, Modifier.size(58.dp), tint = Color.White) } } }
        item {
            SectionHeader(
                if (query.isBlank()) "Destinasi populer" else "Hasil pencarian \"$query\"",
                "Lihat semua",
                onExploreClick
            )
        }
        if (tampil.isEmpty() && query.isNotBlank()) {
            item { Text("Tidak ada destinasi yang cocok dengan \"$query\".", color = MaterialTheme.colorScheme.onSurfaceVariant) }
        }
        items(tampil.size) { index -> DestinationPreview(tampil[index], onFavoriteClick) }
        item { SectionHeader("Kategori") }
        item { Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(10.dp)) { listOf("Pantai", "Gunung", "Budaya", "Kuliner").forEach { category -> CategoryChip(category, onClick = { onCategoryClick(category) }) } } }
    }
}

@Composable
private fun DestinationPreview(destination: Destination, onFavoriteClick: (Destination) -> Unit) {
    Card(Modifier.fillMaxWidth()) {
        Row(Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
            DestinationImage(
                imageUrl = destination.imageUrl,
                contentDescription = destination.name,
                modifier = Modifier.size(84.dp),
                cornerRadius = 12.dp,
                iconSize = 30.dp
            )
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(destination.name, fontWeight = FontWeight.Bold)
                Text("${destination.city} • ${destination.category}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text("Mulai Rp${destination.price}", color = MaterialTheme.colorScheme.primary)
            }
            TextButton(onClick = { onFavoriteClick(destination) }) { Text("Lihat") }
        }
    }
}

