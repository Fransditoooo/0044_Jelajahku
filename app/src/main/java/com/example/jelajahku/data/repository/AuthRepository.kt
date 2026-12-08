package com.example.jelajahku.data.repository

import com.example.jelajahku.data.local.TokenManager
import com.example.jelajahku.data.remote.AuthRequest
import com.example.jelajahku.data.remote.BackendApi
import com.example.jelajahku.data.remote.RegisterRequest
import com.example.jelajahku.data.remote.RetrofitClient

data class AuthResult(val success: Boolean, val message: String, val accessToken: String? = null, val role: String? = null)

class AuthRepository(
    private val tokenManager: TokenManager,
    private val api: BackendApi = RetrofitClient.backend
) {
    suspend fun login(email: String, password: String): AuthResult = try {
        val response = api.login(AuthRequest(email, password))
        if (response.success && response.accessToken != null) {
            tokenManager.saveTokens(response.accessToken, response.refreshToken.orEmpty())
            com.example.jelajahku.data.remote.SessionTokenStore.accessToken = response.accessToken
            AuthResult(true, "Login berhasil", response.accessToken, response.user?.role)
        } else AuthResult(false, response.message ?: "Login gagal")
    } catch (error: Exception) {
        AuthResult(false, error.message ?: "Backend tidak dapat dihubungi")
    }

    fun logout() {
        tokenManager.clear()
        com.example.jelajahku.data.remote.SessionTokenStore.accessToken = null
    }
    fun isLoggedIn() = tokenManager.isLoggedIn
}

class RegisterRepository(private val api: BackendApi = RetrofitClient.backend) {
    suspend fun register(name: String, email: String, password: String): AuthResult = try {
        val response = api.register(RegisterRequest(name, email, password))
        if (response.success) AuthResult(true, "Registrasi berhasil", response.accessToken)
        else AuthResult(false, response.message ?: "Registrasi gagal")
    } catch (error: Exception) {
        AuthResult(false, error.message ?: "Backend tidak dapat dihubungi")
    }
}
