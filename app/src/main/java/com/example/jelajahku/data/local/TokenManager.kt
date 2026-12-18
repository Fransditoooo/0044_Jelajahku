package com.example.jelajahku.data.local

import android.content.Context
import com.example.jelajahku.data.model.User

/**
 * Menyimpan token dan identitas pengguna pada SharedPreferences sehingga
 * sesi tetap aktif setelah aplikasi ditutup.
 */
class TokenManager(context: Context) {
    private val preferences = context.getSharedPreferences("jelajahku_session", Context.MODE_PRIVATE)

    val accessToken: String? get() = preferences.getString(KEY_ACCESS, null)
    val refreshToken: String? get() = preferences.getString(KEY_REFRESH, null)
    val isLoggedIn: Boolean get() = !accessToken.isNullOrBlank()

    val userId: Int get() = preferences.getInt(KEY_USER_ID, 0)
    val userName: String? get() = preferences.getString(KEY_USER_NAME, null)
    val userEmail: String? get() = preferences.getString(KEY_USER_EMAIL, null)
    val userRole: String? get() = preferences.getString(KEY_USER_ROLE, null)
    val isAdmin: Boolean get() = userRole.equals("admin", ignoreCase = true)

    /** Profil tersimpan; null bila belum pernah login. */
    val user: User?
        get() {
            val name = userName ?: return null
            return User(
                id = userId,
                name = name,
                email = userEmail.orEmpty(),
                role = userRole ?: "user"
            )
        }

    fun saveSession(accessToken: String, refreshToken: String, user: User? = null) {
        val editor = preferences.edit()
            .putString(KEY_ACCESS, accessToken)
            .putString(KEY_REFRESH, refreshToken)
        if (user != null) {
            editor.putInt(KEY_USER_ID, user.id)
                .putString(KEY_USER_NAME, user.name)
                .putString(KEY_USER_EMAIL, user.email)
                .putString(KEY_USER_ROLE, user.role)
        }
        editor.apply()
    }

    fun saveAccessToken(accessToken: String) {
        preferences.edit().putString(KEY_ACCESS, accessToken).apply()
    }

    fun saveUser(user: User) {
        preferences.edit()
            .putInt(KEY_USER_ID, user.id)
            .putString(KEY_USER_NAME, user.name)
            .putString(KEY_USER_EMAIL, user.email)
            .putString(KEY_USER_ROLE, user.role)
            .apply()
    }

    fun clear() { preferences.edit().clear().apply() }

    private companion object {
        const val KEY_ACCESS = "access_token"
        const val KEY_REFRESH = "refresh_token"
        const val KEY_USER_ID = "user_id"
        const val KEY_USER_NAME = "user_name"
        const val KEY_USER_EMAIL = "user_email"
        const val KEY_USER_ROLE = "user_role"
    }
}
