package com.example.jelajahku.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

private val isoFormat = SimpleDateFormat("yyyy-MM-dd", Locale.US).apply {
    timeZone = TimeZone.getTimeZone("UTC")
}

/** Mengubah tanggal ISO (yyyy-MM-dd) menjadi milidetik untuk DatePicker. */
fun String?.toPickerMillis(): Long? {
    val raw = this?.take(10)?.trim().orEmpty()
    if (raw.length != 10) return null
    return runCatching { isoFormat.parse(raw)?.time }.getOrNull()
}

/** Mengubah pilihan DatePicker menjadi tanggal ISO (yyyy-MM-dd). */
fun Long.toIsoDate(): String = isoFormat.format(Date(this))

/**
 * Kolom tanggal hanya-baca yang membuka DatePicker Material 3.
 * Nilai yang dihasilkan selalu berformat yyyy-MM-dd agar sesuai kolom DATE di MySQL.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DateField(
    label: String,
    value: String?,
    onValueChange: (String?) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    var showPicker by remember { mutableStateOf(false) }
    val state = rememberDatePickerState(initialSelectedDateMillis = value.toPickerMillis())

    OutlinedTextField(
        value = value?.takeIf { it.isNotBlank() }?.let { it.toDisplayDate() } ?: "",
        onValueChange = {},
        readOnly = true,
        enabled = enabled,
        modifier = modifier.fillMaxWidth(),
        label = { Text(label) },
        placeholder = { Text("Pilih tanggal") },
        trailingIcon = {
            IconButton(onClick = { if (enabled) showPicker = true }) {
                Icon(Icons.Default.DateRange, contentDescription = "Pilih tanggal")
            }
        }
    )

    if (showPicker) {
        // Judul dan nama bulan pada DatePicker mengikuti bahasa perangkat,
        // sedangkan tombol konfirmasi memakai bahasa aplikasi.
        DatePickerDialog(
            onDismissRequest = { showPicker = false },
            confirmButton = {
                TextButton(onClick = {
                    state.selectedDateMillis?.let { onValueChange(it.toIsoDate()) }
                    showPicker = false
                }) { Text("Pilih") }
            },
            dismissButton = {
                TextButton(onClick = { showPicker = false }) { Text("Batal") }
            }
        ) {
            DatePicker(state = state)
        }
    }
}
