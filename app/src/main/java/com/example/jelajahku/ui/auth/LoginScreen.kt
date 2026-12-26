package com.example.jelajahku.ui.auth

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

private const val ADMIN_EMAIL_HINT = "admin@jelajahku.com"

/** Layar masuk untuk pengguna umum. */
@Composable
fun LoginScreen(onLogin: (String, String) -> Unit, onRegister: () -> Unit, message: String = "") {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    AuthBackdrop(
        title = "Masuk ke akun Anda",
        subtitle = "Silakan masuk untuk menyimpan favorit, booking, dan rencana perjalananmu."
    ) {
        AuthTextField(
            value = email,
            onValueChange = { email = it },
            label = "Email",
            icon = Icons.Outlined.Email,
            keyboardType = KeyboardType.Email,
            imeAction = ImeAction.Next,
            isError = message.isNotBlank()
        )
        Spacer(Modifier.height(14.dp))
        AuthPasswordField(
            value = password,
            onValueChange = { password = it },
            label = "Password",
            isError = message.isNotBlank(),
            imeAction = ImeAction.Done
        )
        if (message.isNotBlank()) {
            Spacer(Modifier.height(14.dp))
            AuthErrorBanner(message)
        }
        Spacer(Modifier.height(24.dp))
        AuthPrimaryButton(
            text = "Masuk",
            enabled = email.isNotBlank() && password.isNotBlank()
        ) { onLogin(email.trim(), password) }
        Spacer(Modifier.height(10.dp))
        AuthSwitchLink("Belum punya akun?", "Daftar sekarang", onRegister)
        Spacer(Modifier.height(8.dp))
    }
}

/** Layar masuk khusus admin untuk mengelola data aplikasi. */
@Composable
fun AdminLoginScreen(onLogin: (String, String) -> Unit, onBack: () -> Unit, message: String = "") {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }
    val pesan = if (error.isNotBlank()) error else message

    AuthBackdrop(
        title = "Login Admin",
        subtitle = "Masuk untuk mengelola destinasi, booking, dan pengguna JelajahKu."
    ) {
        AuthTextField(
            value = email,
            onValueChange = { email = it; error = "" },
            label = "Email admin",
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
            imeAction = ImeAction.Done
        )
        if (pesan.isNotBlank()) {
            Spacer(Modifier.height(14.dp))
            AuthErrorBanner(pesan)
        }
        Spacer(Modifier.height(24.dp))
        AuthPrimaryButton(
            text = "Masuk sebagai Admin",
            enabled = email.isNotBlank() && password.isNotBlank()
        ) { onLogin(email.trim(), password) }
        Spacer(Modifier.height(12.dp))
        Text(
            "Akun admin terdaftar: $ADMIN_EMAIL_HINT",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(4.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
            TextButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text("Kembali", fontWeight = FontWeight.SemiBold)
            }
        }
        Spacer(Modifier.height(8.dp))
    }
}

const val DEMO_ADMIN_EMAIL_HINT = ADMIN_EMAIL_HINT

