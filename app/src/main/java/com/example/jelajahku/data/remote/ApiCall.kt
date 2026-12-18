package com.example.jelajahku.data.remote

import com.example.jelajahku.data.local.TokenManager
import com.google.gson.JsonParser
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import retrofit2.HttpException
import java.io.IOException

/** Dilempar saat backend membalas dengan status error atau tidak dapat dihubungi. */
class ApiException(message: String) : Exception(message)

/**
 * Memperbarui accessToken memakai refreshToken. Dipanggil otomatis ketika
 * backend membalas 401 karena token sudah kedaluwarsa.
 */
object SessionRefresher {
    private val mutex = Mutex()

    @Volatile
    private var tokenManager: TokenManager? = null

    fun attach(manager: TokenManager) {
        tokenManager = manager
    }

    suspend fun refresh(): Boolean = mutex.withLock {
        val manager = tokenManager ?: return@withLock false
        val refresh = manager.refreshToken?.takeIf { it.isNotBlank() } ?: return@withLock false
        val response = runCatching {
            RetrofitClient.publicApi.refresh(mapOf("refreshToken" to refresh))
        }.getOrNull()
        val token = response?.accessToken?.takeIf { it.isNotBlank() } ?: return@withLock false
        manager.saveAccessToken(token)
        SessionTokenStore.accessToken = token
        true
    }
}

/**
 * Menjalankan panggilan Retrofit dan mengubah error HTTP/koneksi menjadi
 * [ApiException] dengan pesan dari backend agar bisa ditampilkan di UI.
 * Bila backend membalas 401, token diperbarui lalu permintaan diulang sekali.
 */
suspend fun <T> apiCall(block: suspend () -> T): T {
    return try {
        block()
    } catch (error: HttpException) {
        if (error.code() == 401 && SessionRefresher.refresh()) {
            try {
                block()
            } catch (retry: HttpException) {
                throw ApiException(retry.messageFromBody())
            } catch (retry: IOException) {
                throw ApiException(connectionMessage())
            }
        } else {
            throw ApiException(error.messageFromBody())
        }
    } catch (error: IOException) {
        throw ApiException(connectionMessage())
    }
}

private fun connectionMessage() =
    "Tidak dapat terhubung ke backend di ${RetrofitClient.BASE_URL}. Pastikan server JelajahKu berjalan."

private fun HttpException.messageFromBody(): String {
    val body = runCatching { response()?.errorBody()?.string() }.getOrNull().orEmpty()
    val message = runCatching { JsonParser.parseString(body).asJsonObject.get("message").asString }.getOrNull()
    return message ?: "Permintaan gagal (HTTP ${code()})"
}
