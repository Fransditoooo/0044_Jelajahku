package com.example.jelajahku.ui.components

import java.text.SimpleDateFormat
import java.util.Locale

private val isoDate = SimpleDateFormat("yyyy-MM-dd", Locale.US)
private val displayDate = SimpleDateFormat("d MMM yyyy", Locale("id", "ID"))

/** Mengubah "2026-06-12" atau "2026-06-12 10:00:00" menjadi "12 Jun 2026". */
fun String?.toDisplayDate(fallback: String = "belum diatur"): String {
    val raw = this?.trim().orEmpty()
    if (raw.length < 10) return fallback
    val datePart = raw.take(10)
    return runCatching { isoDate.parse(datePart)?.let { displayDate.format(it) } }.getOrNull() ?: datePart
}

fun String?.toDisplayDateTime(): String {
    val raw = this?.trim().orEmpty()
    if (raw.length < 10) return "-"
    val date = raw.take(10).toDisplayDate()
    val time = raw.drop(11).take(5)
    return if (time.length == 5) "$date • $time" else date
}

fun tripDateRange(start: String?, end: String?): String =
    if (start.isNullOrBlank() && end.isNullOrBlank()) "Tanggal belum diatur"
    else "${start.toDisplayDate()} - ${end.toDisplayDate()}"

fun bookingStatusLabel(status: String): String = when (status.lowercase()) {
    "draft" -> "Masih draft"
    "pending" -> "Menunggu persetujuan admin"
    "approved" -> "Booking Anda sudah disetujui"
    "rejected" -> "Booking Anda ditolak oleh admin"
    else -> status
}

fun isBookingApproved(status: String): Boolean = status.equals("Approved", true) || status.equals("Disetujui", true)

fun isBookingRejected(status: String): Boolean = status.equals("Rejected", true) || status.equals("Ditolak", true)

fun isBookingDraft(status: String): Boolean = status.equals("Draft", true)

/** Mengubah angka menjadi format rupiah, mis. 250000 menjadi "Rp250.000". */
fun formatRupiah(value: Number?): String {
    val angka = value?.toLong() ?: 0L
    return "Rp" + String.format(Locale("id", "ID"), "%,d", angka)
}
