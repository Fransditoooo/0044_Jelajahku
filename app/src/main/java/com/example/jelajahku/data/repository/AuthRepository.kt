package com.example.jelajahku.data.repository

import com.example.jelajahku.data.local.TokenManager
import com.example.jelajahku.data.remote.AuthRequest
import com.example.jelajahku.data.remote.BackendApi
import com.example.jelajahku.data.remote.RegisterRequest
import com.example.jelajahku.data.remote.RetrofitClient

data class AuthResult(
    val success: Boolean,
    val message: String,
    val accessToken: String? = null,
    val role: String? = null,
    val user: com.example.jelajahku.data.model.User? = null,
    /** True bila kegagalan disebabkan backend tidak dapat dihubungi, bukan token ditolak. */
    val offline: Boolean = false
)

class AuthRepository(
    private val tokenManager: TokenManager,
    private val api: BackendApi = RetrofitClient.backend
) {
    init {
        // Aktifkan pembaruan token otomatis untuk seluruh permintaan berikutnya.
        com.example.jelajahku.data.remote.SessionRefresher.attach(tokenManager)
    }

    suspend fun login(email: String, password: String): AuthResult = try {
        val response = api.login(AuthRequest(email, password))
        if (response.success && response.accessToken != null) {
            tokenManager.saveSession(response.accessToken, response.refreshToken.orEmpty(), response.user)
            com.example.jelajahku.data.remote.SessionTokenStore.accessToken = response.accessToken
            AuthResult(true, "Login berhasil", response.accessToken, response.user?.role, response.user)
        } else AuthResult(false, response.message ?: "Login gagal")
    } catch (error: Exception) {
        AuthResult(false, error.message ?: "Backend tidak dapat dihubungi")
    }

    /** Mengambil profil terbaru dari backend lalu menyimpannya sebagai sesi. */
    suspend fun me(): AuthResult = try {
        val response = api.me()
        val user = response.data
        if (response.success && user != null) {
            tokenManager.saveUser(user)
            AuthResult(true, "Profil dimuat", user = user)
        } else AuthResult(false, response.message ?: "Gagal memuat profil")
    } catch (error: Exception) {
            AuthResult(false, error.message ?: "Gagal memuat profil", offline = isOffline(error))
        }

        fun logout() {
            tokenManager.clear()
            com.example.jelajahku.data.remote.SessionTokenStore.accessToken = null
        }

        fun isLoggedIn() = tokenManager.isLoggedIn

        fun currentUser() = tokenManager.user

        /** Kegagalan koneksi tidak boleh menghapus sesi; hanya token ditolak yang membuat pengguna keluar. */
        private fun isOffline(error: Exception) =
            error is com.example.jelajahku.data.remote.ApiException &&
                error.message?.startsWith("Tidak dapat terhubung") == true
    }

/**
 * Mendaftarkan akun baru. Bila berhasil, sesi langsung disimpan sehingga
 * pengguna tidak perlu mengetik ulang email dan password untuk masuk.
 */
class RegisterRepository(
    private val tokenManager: TokenManager,
    private val api: BackendApi = RetrofitClient.backend
) {
    suspend fun register(name: String, email: String, password: String): AuthResult = try {
        val response = api.register(RegisterRequest(name, email, password))
        if (response.success && response.accessToken != null) {
            tokenManager.saveSession(response.accessToken, response.refreshToken.orEmpty(), response.user)
            com.example.jelajahku.data.remote.SessionTokenStore.accessToken = response.accessToken
            AuthResult(true, "Registrasi berhasil", response.accessToken, response.user?.role, response.user)
        } else AuthResult(false, response.message ?: "Registrasi gagal")
    } catch (error: Exception) {
        AuthResult(false, error.message ?: "Backend tidak dapat dihubungi")
    }
}
