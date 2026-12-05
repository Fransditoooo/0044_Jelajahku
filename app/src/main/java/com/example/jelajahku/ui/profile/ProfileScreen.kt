package com.example.jelajahku.ui.profile

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ProfileScreen(onTrips: () -> Unit, onBookings: () -> Unit, onLogin: () -> Unit, onAdmin: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        Text("Profil", style = MaterialTheme.typography.headlineSmall)
        Text("Pengguna JelajahKu", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(20.dp))
        listOf("Trip saya" to onTrips, "Riwayat booking" to onBookings, "Masuk / ganti akun" to onLogin, "Dashboard Admin" to onAdmin).forEach { (label, action) ->
            Card(onClick = action, modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp)) { ListItem(headlineContent = { Text(label) }) }
        }
    }
}

