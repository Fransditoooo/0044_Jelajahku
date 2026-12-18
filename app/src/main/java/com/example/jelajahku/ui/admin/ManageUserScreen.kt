package com.example.jelajahku.ui.admin

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.jelajahku.data.model.User

@Composable
fun ManageUserScreen(users: List<User> = emptyList(), onBack: () -> Unit = {}) {
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
            IconButton(onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali") }
            Text("Kelola pengguna", style = MaterialTheme.typography.headlineSmall)
        }
        Spacer(Modifier.height(12.dp))
        if (users.isEmpty()) Text("Belum ada data pengguna.")
        users.forEach { user ->
            Card(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                ListItem(
                    headlineContent = { Text(user.name) },
                    supportingContent = { Text("${user.email} • ${if (user.role == "admin") "Admin" else "Pengguna"}") }
                )
            }
        }
    }
}

@Composable fun UserManagementList() { Text("Kelola data pengguna") }

