package com.example.jelajahku.data.remote

import com.google.gson.JsonParser
import retrofit2.HttpException
import java.io.IOException

/** Dilempar saat backend membalas dengan status error atau tidak dapat dihubungi. */
class ApiException(message: String) : Exception(message)

/**
 * Menjalankan panggilan Retrofit dan mengubah error HTTP/koneksi menjadi
 * [ApiException] dengan pesan dari backend agar bisa ditampilkan di UI.
 */
suspend fun <T> apiCall(block: suspend () -> T): T = try {
    block()
} catch (error: HttpException) {
    throw ApiException(error.messageFromBody())
} catch (error: IOException) {
    throw ApiException("Tidak dapat terhubung ke backend di ${RetrofitClient.BASE_URL}. Pastikan server JelajahKu berjalan.")
}

private fun HttpException.messageFromBody(): String {
    val body = runCatching { response()?.errorBody()?.string() }.getOrNull().orEmpty()
    val message = runCatching { JsonParser.parseString(body).asJsonObject.get("message").asString }.getOrNull()
    return message ?: "Permintaan gagal (HTTP ${code()})"
}
