package com.example.jelajahku.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.Place
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jelajahku.data.model.Destination
import com.example.jelajahku.ui.components.CategoryChip
import com.example.jelajahku.ui.components.DestinationImage
import com.example.jelajahku.ui.components.InitialsAvatar
import com.example.jelajahku.ui.components.JelajahCard
import com.example.jelajahku.ui.components.SearchField
import com.example.jelajahku.ui.components.SectionHeader
import com.example.jelajahku.ui.components.StatusBadge
import com.example.jelajahku.ui.components.formatRupiah
import com.example.jelajahku.ui.theme.JelajahBlue
import com.example.jelajahku.ui.theme.JelajahOrange
import com.example.jelajahku.ui.theme.JelajahTeal

@Composable
fun HomeScreen(destinations: List<Destination>, query: String, onQueryChange: (String) -> Unit, onExploreClick: () -> Unit, onCategoryClick: (String) -> Unit = {}, onFavoriteClick: (Destination) -> Unit = {}, message: String = "", isLoading: Boolean = false, userName: String? = null, modifier: Modifier = Modifier) {
    // Saat pengguna mengetik, beranda langsung menyaring destinasi agar hasilnya terlihat.
    val hasilCari = if (query.isBlank()) destinations else destinations.filter {
        it.name.contains(query, true) || it.city.contains(query, true) || it.category.contains(query, true)
    }
    val tampil = if (query.isBlank()) hasilCari.take(5) else hasilCari.take(20)
    LazyColumn(
        modifier = modifier.fillMaxSize().padding(horizontal = 20.dp),
        contentPadding = PaddingValues(top = 12.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(
                        if (userName.isNullOrBlank()) "Halo, Jelajahers!"
                        else "Halo, ${userName.trim().substringBefore(' ')}!",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Medium
                    )
                    Text(
                        "Mau menjelajah ke mana hari ini?",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                }
                InitialsAvatar(
                    name = userName ?: "JelajahKu",
                    size = 44.dp,
                    background = if (userName.isNullOrBlank()) MaterialTheme.colorScheme.surfaceVariant
                    else MaterialTheme.colorScheme.primary,
                    contentColor = if (userName.isNullOrBlank()) MaterialTheme.colorScheme.onSurfaceVariant
                    else MaterialTheme.colorScheme.onPrimary,
                    textStyle = MaterialTheme.typography.titleSmall
                )
            }
            Spacer(Modifier.height(14.dp))
            SearchField(query, onQueryChange)
        }

        if (message.isNotBlank()) {
            item {
                Surface(
                    color = MaterialTheme.colorScheme.errorContainer,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        message,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                        color = MaterialTheme.colorScheme.onErrorContainer,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
        if (isLoading) {
            item {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                    CircularProgressIndicator(strokeWidth = 3.dp)
                }
            }
        }

        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(22.dp))
                    .background(Brush.linearGradient(listOf(JelajahBlue, JelajahTeal)))
                    .clickable(onClick = onExploreClick)
            ) {
                Box(
                    Modifier
                        .size(140.dp)
                        .offset(x = 240.dp, y = (-40).dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.10f))
                )
                Row(
                    modifier = Modifier.fillMaxWidth().padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(Modifier.weight(1f)) {
                        Text(
                            "Rencanakan perjalananmu",
                            color = Color.White,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            "Simpan itinerary agar liburan lebih teratur.",
                            color = Color.White.copy(alpha = 0.88f),
                            style = MaterialTheme.typography.bodySmall
                        )
                        Spacer(Modifier.height(12.dp))
                        Surface(color = Color.White, shape = RoundedCornerShape(50)) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    Icons.Outlined.Explore,
                                    contentDescription = null,
                                    tint = JelajahBlue,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(6.dp))
                                Text(
                                    "Mulai jelajah",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.SemiBold,
                                    color = JelajahBlue
                                )
                            }
                        }
                    }
                    Icon(
                        Icons.Outlined.Explore,
                        contentDescription = null,
                        tint = Color.White.copy(alpha = 0.9f),
                        modifier = Modifier.size(56.dp)
                    )
                }
            }
        }

        item {
            SectionHeader(
                if (query.isBlank()) "Destinasi populer" else "Hasil pencarian \"$query\"",
                "Lihat semua",
                onExploreClick
            )
        }
        if (tampil.isEmpty() && query.isNotBlank()) {
            item {
                Text(
                    "Tidak ada destinasi yang cocok dengan \"$query\".",
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        items(tampil.size) { index -> DestinationPreview(tampil[index], onFavoriteClick) }

        item { SectionHeader("Kategori") }
        item {
            Row(
                Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                listOf("Pantai", "Gunung", "Budaya", "Kuliner").forEach { category ->
                    CategoryChip(category, onClick = { onCategoryClick(category) })
                }
            }
        }
    }
}

@Composable
private fun DestinationPreview(destination: Destination, onFavoriteClick: (Destination) -> Unit) {
    JelajahCard(Modifier.fillMaxWidth(), onClick = { onFavoriteClick(destination) }) {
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


