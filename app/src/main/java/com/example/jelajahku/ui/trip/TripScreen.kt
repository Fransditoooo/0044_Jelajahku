package com.example.jelajahku.ui.trip

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.outlined.DateRange
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.Luggage
import androidx.compose.material.icons.outlined.Place
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.jelajahku.data.model.Trip
import com.example.jelajahku.ui.components.EmptyStateCard
import com.example.jelajahku.ui.components.IconTile
import com.example.jelajahku.ui.components.JelajahCard
import com.example.jelajahku.ui.components.ScreenHeader
import com.example.jelajahku.ui.components.StatusBadge
import com.example.jelajahku.ui.components.tripDateRange

@Composable
fun TripScreen(
    trips: List<Trip>,
    onAddTrip: () -> Unit,
    onTripClick: (Trip) -> Unit,
    onDelete: (Trip) -> Unit = {},
    onBack: () -> Unit = {}
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp),
        contentPadding = PaddingValues(top = 8.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            ScreenHeader(
                title = "Trip saya",
                subtitle = if (trips.isEmpty()) "Belum ada rencana perjalanan"
                else "${trips.size} rencana perjalanan tersimpan",
                onBack = onBack,
                action = {
                    Button(
                        onClick = onAddTrip,
                        shape = RoundedCornerShape(14.dp),
                        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp)
                    ) {
                        Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Tambah")
                    }
                }
            )
        }

        if (trips.isEmpty()) {
            item {
                EmptyStateCard(
                    icon = Icons.Outlined.Luggage,
                    title = "Belum ada rencana perjalanan",
                    message = "Susun destinasi dan tanggal liburanmu supaya perjalanan lebih teratur.",
                    actionLabel = "Buat trip pertama",
                    onAction = onAddTrip
                )
            }
        } else {
            items(trips, key = { it.id }) { trip ->
                JelajahCard(Modifier.fillMaxWidth(), onClick = { onTripClick(trip) }) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconTile(Icons.Outlined.Luggage)
                        Spacer(Modifier.width(14.dp))
                        Column(Modifier.weight(1f)) {
                            Text(
                                trip.title,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            if (!trip.destination.isNullOrBlank()) {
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
                                        trip.destination.orEmpty(),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            Spacer(Modifier.height(6.dp))
                            StatusBadge(
                                text = tripDateRange(trip.startDate, trip.endDate),
                                color = MaterialTheme.colorScheme.secondary,
                                icon = Icons.Outlined.DateRange
                            )
                        }
                        IconButton(onClick = { onDelete(trip) }) {
                            Icon(
                                Icons.Outlined.DeleteOutline,
                                contentDescription = "Hapus trip",
                                tint = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                }
            }
        }
    }
}

