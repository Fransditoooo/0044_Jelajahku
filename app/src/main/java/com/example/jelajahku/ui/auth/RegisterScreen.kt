package com.example.jelajahku.ui.auth

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Person
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

/** Layar pendaftaran akun baru; setelah berhasil pengguna langsung masuk. */
@Composable
fun RegisterScreen(onRegister: (String, String, String) -> Unit, onLogin: () -> Unit, message: String = "") {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }
    val pesan = if (error.isNotBlank()) error else message

    AuthBackdrop(
        title = "Buat akun baru",
        subtitle = "Lengkapi data berikut dan mulai jelajahi destinasi Nusantara."
    ) {
        AuthTextField(
            value = name,
            onValueChange = { name = it; error = "" },
            label = "Nama lengkap",
            icon = Icons.Outlined.Person,
            imeAction = ImeAction.Next,
            isError = pesan.isNotBlank()
        )
        Spacer(Modifier.height(14.dp))
        AuthTextField(
            value = email,
            onValueChange = { email = it; error = "" },
            label = "Email",
            icon = Icons.Outlined.Email,
            keyboardType = KeyboardType.Email,
            imeAction = ImeAction.Next,
            isError = pesan.isNotBlank()
        )
        Spacer(Modifier.height(14.dp))
        AuthPasswordField(
            value = password,
            onValueChange = { password = it; error = "" },
            label = "Password",
            isError = pesan.isNotBlank(),
            imeAction = ImeAction.Done,
            supportingText = "Minimal 8 karakter"
        )
        if (pesan.isNotBlank()) {
            Spacer(Modifier.height(14.dp))
            AuthErrorBanner(pesan)
        }
        Spacer(Modifier.height(24.dp))
        AuthPrimaryButton(
            text = "Daftar",
            enabled = name.isNotBlank() && email.isNotBlank() && password.isNotBlank()
        ) {
            if (password.length < 8) error = "Password harus minimal 8 karakter"
            else onRegister(name.trim(), email.trim(), password)
        }
        Spacer(Modifier.height(10.dp))
        AuthSwitchLink("Sudah punya akun?", "Masuk di sini", onLogin)
        Spacer(Modifier.height(8.dp))
    }
}
