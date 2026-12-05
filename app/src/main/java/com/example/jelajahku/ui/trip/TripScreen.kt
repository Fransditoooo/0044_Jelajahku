package com.example.jelajahku.ui.trip

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.jelajahku.data.model.Trip

@Composable
fun TripScreen(trips: List<Trip>, onAddTrip: () -> Unit, onTripClick: (Trip) -> Unit) {
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Trip saya", style = MaterialTheme.typography.headlineSmall)
            Button(onClick = onAddTrip) { Text("Tambah") }
        }
        Spacer(Modifier.height(16.dp))
        trips.forEach { trip ->
            Card(onClick = { onTripClick(trip) }, modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp)) {
                ListItem(headlineContent = { Text(trip.title) }, supportingContent = { Text("${trip.destination}\n${trip.startDate} - ${trip.endDate}") })
            }
        }
    }
}

