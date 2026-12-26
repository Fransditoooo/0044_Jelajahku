package com.example.jelajahku.ui.admin

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Group
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.jelajahku.data.model.User
import com.example.jelajahku.ui.components.EmptyStateCard
import com.example.jelajahku.ui.components.InitialsAvatar
import com.example.jelajahku.ui.components.JelajahCard
import com.example.jelajahku.ui.components.ScreenHeader
import com.example.jelajahku.ui.components.StatusBadge
import com.example.jelajahku.ui.theme.JelajahOrange

@Composable
fun ManageUserScreen(users: List<User> = emptyList(), onBack: () -> Unit = {}) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp),
        contentPadding = PaddingValues(top = 8.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            ScreenHeader(
                title = "Kelola pengguna",
                subtitle = if (users.isEmpty()) "Belum ada akun terdaftar"
                else "${users.size} akun terdaftar di JelajahKu",
                onBack = onBack
            )
        }

        if (users.isEmpty()) {
            item {
                EmptyStateCard(
                    icon = Icons.Outlined.Group,
                    title = "Belum ada pengguna",
                    message = "Akun yang mendaftar lewat aplikasi akan muncul di sini."
                )
            }
        } else {
            items(users, key = { it.id }) { user ->
                JelajahCard(Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        InitialsAvatar(
                            name = user.name,
                            background = if (user.role.equals("admin", true)) JelajahOrange
                            else MaterialTheme.colorScheme.primary
                        )
                        Spacer(Modifier.width(14.dp))
                        Column(Modifier.weight(1f)) {
                            Text(
                                user.name,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                user.email,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        StatusBadge(
                            text = if (user.role.equals("admin", true)) "Admin" else "Pengguna",
                            color = if (user.role.equals("admin", true)) JelajahOrange
                            else MaterialTheme.colorScheme.secondary
                        )
                    }
                }
            }
        }
    }
}

@Composable fun UserManagementList() { Text("Kelola data pengguna") }

