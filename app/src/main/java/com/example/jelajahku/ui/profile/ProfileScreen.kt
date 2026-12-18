package com.example.jelajahku.ui.profile

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.jelajahku.data.model.User

@Composable
fun ProfileScreen(
    user: User?,
    isLoggedIn: Boolean,
    isAdmin: Boolean,
    onTrips: () -> Unit,
    onBookings: () -> Unit,
    onFavorites: () -> Unit,
    onLogin: () -> Unit,
    onLogout: () -> Unit,
    onAdmin: () -> Unit,
    onManageUsers: () -> Unit
) {
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        Text("Profil", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(8.dp))
        if (isLoggedIn && user != null) {
            Text(user.name, style = MaterialTheme.typography.titleLarge)
            Text(user.email, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(
                if (isAdmin) "Peran: Admin" else "Peran: Pengguna",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )
        } else {
            Text("Belum masuk", style = MaterialTheme.typography.titleLarge)
            Text("Masuk untuk menyimpan favorit, booking, dan trip.", color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Spacer(Modifier.height(20.dp))

        val menu = buildList {
            add("Trip saya" to onTrips)
            add("Riwayat booking" to onBookings)
            add("Favorit saya" to onFavorites)
            if (isAdmin) {
                add("Dashboard Admin" to onAdmin)
                add("Kelola pengguna" to onManageUsers)
            }
            if (isLoggedIn) add("Keluar" to onLogout) else add("Masuk / ganti akun" to onLogin)
        }
        menu.forEach { (label, action) ->
            Card(onClick = action, modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp)) {
                ListItem(headlineContent = { Text(label) })
            }
        }
    }
}

