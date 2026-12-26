package com.example.jelajahku.ui.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Logout
import androidx.compose.material.icons.outlined.AdminPanelSettings
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.EventNote
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Luggage
import androidx.compose.material.icons.outlined.ManageAccounts
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jelajahku.data.model.User
import com.example.jelajahku.ui.components.InitialsAvatar
import com.example.jelajahku.ui.components.JelajahCard
import com.example.jelajahku.ui.components.MenuDivider
import com.example.jelajahku.ui.components.MenuRow
import com.example.jelajahku.ui.components.SectionLabel
import com.example.jelajahku.ui.theme.JelajahBlue
import com.example.jelajahku.ui.theme.JelajahOrange
import com.example.jelajahku.ui.theme.JelajahTeal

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
    onManageUsers: () -> Unit,
    tripsCount: Int = 0,
    bookingsCount: Int = 0,
    favoritesCount: Int = 0
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            ProfileHero(
                user = user,
                isLoggedIn = isLoggedIn,
                isAdmin = isAdmin,
                tripsCount = tripsCount,
                bookingsCount = bookingsCount,
                favoritesCount = favoritesCount,
                onLogin = onLogin
            )
        }

        item {
            Column(Modifier.padding(horizontal = 20.dp)) {
                SectionLabel("Menu saya")
                JelajahCard(Modifier.fillMaxWidth()) {
                    Column {
                        MenuRow(
                            icon = Icons.Outlined.Luggage,
                            title = "Trip saya",
                            subtitle = if (isLoggedIn) "$tripsCount rencana perjalanan tersimpan"
                            else "Susun rencana perjalananmu",
                            onClick = onTrips
                        )
                        MenuDivider()
                        MenuRow(
                            icon = Icons.Outlined.EventNote,
                            title = "Riwayat booking",
                            subtitle = if (isLoggedIn) "$bookingsCount booking tercatat"
                            else "Lihat status pemesanan destinasi",
                            onClick = onBookings,
                            tint = MaterialTheme.colorScheme.secondary
                        )
                        MenuDivider()
                        MenuRow(
                            icon = Icons.Outlined.FavoriteBorder,
                            title = "Favorit saya",
                            subtitle = if (isLoggedIn) "$favoritesCount destinasi disimpan"
                            else "Destinasi yang kamu simpan",
                            onClick = onFavorites,
                            tint = Color(0xFFE53935)
                        )
                    }
                }
            }
        }

        if (isAdmin) {
            item {
                Column(Modifier.padding(horizontal = 20.dp)) {
                    SectionLabel("Administrasi")
                    JelajahCard(Modifier.fillMaxWidth()) {
                        Column {
                            MenuRow(
                                icon = Icons.Outlined.AdminPanelSettings,
                                title = "Dashboard Admin",
                                subtitle = "Ringkasan dan pengelolaan data aplikasi",
                                onClick = onAdmin,
                                tint = JelajahOrange
                            )
                            MenuDivider()
                            MenuRow(
                                icon = Icons.Outlined.ManageAccounts,
                                title = "Kelola pengguna",
                                subtitle = "Lihat semua akun terdaftar",
                                onClick = onManageUsers,
                                tint = JelajahOrange
                            )
                        }
                    }
                }
            }
        }

        item {
            Column(Modifier.padding(horizontal = 20.dp)) {
                if (isLoggedIn) {
                    SectionLabel("Sesi")
                    JelajahCard(Modifier.fillMaxWidth()) {
                        MenuRow(
                            icon = Icons.AutoMirrored.Outlined.Logout,
                            title = "Keluar",
                            subtitle = "Akhiri sesi di perangkat ini",
                            onClick = onLogout,
                            tint = MaterialTheme.colorScheme.error
                        )
                    }
                } else {
                    JelajahCard(Modifier.fillMaxWidth()) {
                        MenuRow(
                            icon = Icons.Outlined.VerifiedUser,
                            title = "Masuk / ganti akun",
                            subtitle = "Gunakan akun lain di perangkat ini",
                            onClick = onLogin
                        )
                    }
                }
            }
        }

        item {
            Text(
                "JelajahKu • Jelajah Nusantara, satu tap saja",
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 4.dp),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
    }
}

/** Bagian atas profil: identitas pengguna dengan latar bergradien dan ringkasan data. */
@Composable
private fun ProfileHero(
    user: User?,
    isLoggedIn: Boolean,
    isAdmin: Boolean,
    tripsCount: Int,
    bookingsCount: Int,
    favoritesCount: Int,
    onLogin: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
            .background(Brush.linearGradient(listOf(JelajahBlue, JelajahTeal)))
    ) {
        // Ornamen lingkaran transparan agar latar tidak terlihat datar.
        Box(
            Modifier
                .size(190.dp)
                .offset(x = 250.dp, y = (-70).dp)
                .clip(CircleShape)
                .background(Color.White.copy(alpha = 0.08f))
        )

        Column(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 22.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text(
                    "Profil",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
            Spacer(Modifier.height(14.dp))

            if (isLoggedIn && user != null) {
                InitialsAvatar(
                    name = user.name,
                    size = 84.dp,
                    background = Color.White,
                    contentColor = JelajahBlue,
                    textStyle = MaterialTheme.typography.headlineMedium,
                    borderColor = Color.White.copy(alpha = 0.55f),
                    borderWidth = 3.dp
                )
                Spacer(Modifier.height(12.dp))
                Text(
                    user.name,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Outlined.Email,
                        contentDescription = null,
                        tint = Color.White.copy(alpha = 0.85f),
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        user.email,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.85f)
                    )
                }
                Spacer(Modifier.height(10.dp))
                Surface(
                    color = Color.White.copy(alpha = 0.18f),
                    shape = RoundedCornerShape(50)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Outlined.VerifiedUser,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(15.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            if (isAdmin) "Administrator" else "Pengguna",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = Color.White
                        )
                    }
                }
                Spacer(Modifier.height(18.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    StatTile("Trip", tripsCount, Modifier.weight(1f))
                    StatTile("Booking", bookingsCount, Modifier.weight(1f))
                    StatTile("Favorit", favoritesCount, Modifier.weight(1f))
                }
            } else {
                Box(
                    modifier = Modifier
                        .size(84.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.18f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Outlined.PersonOutline,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(42.dp)
                    )
                }
                Spacer(Modifier.height(12.dp))
                Text(
                    "Belum masuk",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    "Masuk untuk menyimpan favorit, booking,\ndan rencana perjalananmu.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.85f),
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(16.dp))
                Button(
                    onClick = onLogin,
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White,
                        contentColor = JelajahBlue
                    )
                ) {
                    Text("Masuk atau daftar", fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}

/** Kotak angka ringkas di dalam header profil. */
@Composable
private fun StatTile(label: String, value: Int, modifier: Modifier = Modifier) {
    Surface(
        color = Color.White.copy(alpha = 0.16f),
        shape = RoundedCornerShape(16.dp),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                value.toString(),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Text(
                label,
                style = MaterialTheme.typography.labelSmall,
                color = Color.White.copy(alpha = 0.85f),
                letterSpacing = 0.4.sp
            )
        }
    }
}

