package com.example.jelajahku.data.local

import android.content.Context

class TokenManager(context: Context) {
    private val preferences = context.getSharedPreferences("jelajahku_session", Context.MODE_PRIVATE)

    val accessToken: String? get() = preferences.getString(KEY_ACCESS, null)
    val refreshToken: String? get() = preferences.getString(KEY_REFRESH, null)
    val isLoggedIn: Boolean get() = !accessToken.isNullOrBlank()

    fun saveTokens(accessToken: String, refreshToken: String) {
        preferences.edit().putString(KEY_ACCESS, accessToken).putString(KEY_REFRESH, refreshToken).apply()
    }

    fun clear() { preferences.edit().clear().apply() }

    private companion object { const val KEY_ACCESS = "access_token"; const val KEY_REFRESH = "refresh_token" }
}

