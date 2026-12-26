package com.example.jelajahku.ui.booking

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DateRange
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.EventBusy
import androidx.compose.material.icons.outlined.Payments
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.jelajahku.data.model.Booking
import com.example.jelajahku.ui.components.DateField
import com.example.jelajahku.ui.components.EmptyStateCard
import com.example.jelajahku.ui.components.JelajahCard
import com.example.jelajahku.ui.components.ScreenHeader
import com.example.jelajahku.ui.components.StatusBadge
import com.example.jelajahku.ui.components.bookingStatusLabel
import com.example.jelajahku.ui.components.formatRupiah
import com.example.jelajahku.ui.components.isBookingApproved
import com.example.jelajahku.ui.components.isBookingDraft
import com.example.jelajahku.ui.components.isBookingRejected
import com.example.jelajahku.ui.components.toDisplayDate
import com.example.jelajahku.ui.components.toDisplayDateTime

@Composable
fun BookingScreen(
    bookings: List<Booking>,
    onBookingClick: (Booking) -> Unit,
    onDelete: (Booking) -> Unit,
    onConfirm: (Booking) -> Unit,
    onDateChange: (Booking, String) -> Unit = { _, _ -> },
    onBack: () -> Unit = {}
) {
    // Booking yang sedang diubah tanggal perjalanannya.
    var editing by remember { mutableStateOf<Booking?>(null) }

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp),
        contentPadding = PaddingValues(top = 8.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            ScreenHeader(
                title = "Booking saya",
                subtitle = if (bookings.isEmpty()) "Belum ada destinasi di booking"
                else "${bookings.size} destinasi siap dikonfirmasi ke admin",
                onBack = onBack
            )
        }

        if (bookings.isEmpty()) {
            item {
                EmptyStateCard(
                    icon = Icons.Outlined.EventBusy,
                    title = "Belum ada booking",
                    message = "Tambahkan destinasi ke booking dari halaman detail destinasi."
                )
            }
        } else items(bookings, key = { it.id }) { booking ->
            JelajahCard(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text(
                                booking.destination,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                "Dipesan ${booking.bookedAt?.toDisplayDateTime() ?: "-"}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        val statusColor = when {
                            isBookingApproved(booking.status) -> Color(0xFF1565C0)
                            isBookingRejected(booking.status) -> Color(0xFFC62828)
                            else -> MaterialTheme.colorScheme.tertiary
                        }
                        StatusBadge(
                            text = bookingStatusLabel(booking.status),
                            color = statusColor
                        )
                    }

                    Spacer(Modifier.height(12.dp))
                    HorizontalDivider(
                        thickness = 0.6.dp,
                        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f)
                    )
                    Spacer(Modifier.height(12.dp))

                    InfoRow(
                        icon = Icons.Outlined.DateRange,
                        label = "Tanggal perjalanan",
                        value = booking.date.toDisplayDate()
                    )
                    Spacer(Modifier.height(8.dp))
                    InfoRow(
                        icon = Icons.Outlined.Payments,
                        label = "Harga",
                        value = formatRupiah(booking.totalPrice)
                    )
                    if (booking.bookedAt != null) {
                        Spacer(Modifier.height(8.dp))
                        InfoRow(
                            icon = Icons.Outlined.Schedule,
                            label = "Dipesan pada",
                            value = booking.bookedAt.toDisplayDateTime()
                        )
                    }

                    Spacer(Modifier.height(14.dp))
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedButton(
                            onClick = { editing = booking },
                            enabled = isBookingDraft(booking.status),
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp)
                        ) { Text("Atur tanggal") }
                        OutlinedButton(
                            onClick = { onBookingClick(booking) },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp)
                        ) { Text("Detail") }
                        IconButton(
                            onClick = { onDelete(booking) },
                            enabled = isBookingDraft(booking.status)
                        ) {
                            Icon(
                                Icons.Outlined.DeleteOutline,
                                contentDescription = "Hapus booking",
                                tint = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                    Spacer(Modifier.height(10.dp))
                    Button(
                        onClick = { onConfirm(booking) },
                        modifier = Modifier.fillMaxWidth().height(48.dp),
                        enabled = isBookingDraft(booking.status),
                        shape = RoundedCornerShape(14.dp)
                    ) { Text("Konfirmasi Booking", fontWeight = FontWeight.SemiBold) }
                }
            }
        }
    }

    editing?.let { booking ->
        var date by remember(booking.id) { mutableStateOf(booking.date?.takeIf { it.isNotBlank() }) }
        AlertDialog(
            onDismissRequest = { editing = null },
            title = { Text("Tanggal perjalanan") },
            text = {
                Column {
                    Text(booking.destination)
                    Spacer(Modifier.height(12.dp))
                    DateField("Tanggal", date, { date = it })
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    date?.let { onDateChange(booking, it) }
                    editing = null
                }) { Text("Simpan") }
            },
            dismissButton = { TextButton({ editing = null }) { Text("Batal") } }
        )
    }
}

/** Satu baris informasi berikon pada kartu booking. */
@Composable
private fun InfoRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    value: String
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(16.dp)
        )
        Spacer(Modifier.width(8.dp))
        Text(
            label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.weight(1f))
        Text(
            value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
fun EmptyBookingScreen() { Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("Belum ada booking") } }

