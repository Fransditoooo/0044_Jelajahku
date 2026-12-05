package com.example.jelajahku.ui.admin

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ManageUserScreen(users: List<String> = emptyList(), onUserClick: (String) -> Unit = {}) {
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        Text("Kelola pengguna", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(12.dp))
        users.forEach { user -> Card(onClick = { onUserClick(user) }, modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) { ListItem(headlineContent = { Text(user) }, supportingContent = { Text("Role: user") }) } }
    }
}

@Composable fun UserManagementList() { Text("Kelola data pengguna") }

