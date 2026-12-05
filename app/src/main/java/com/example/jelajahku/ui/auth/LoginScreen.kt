package com.example.jelajahku.ui.auth

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.input.PasswordVisualTransformation

private const val DEMO_ADMIN_EMAIL = "admin@jelajahku.com"
private const val DEMO_ADMIN_PASSWORD = "admin123"

fun isDemoAdmin(email: String, password: String): Boolean =
    email.trim().equals(DEMO_ADMIN_EMAIL, ignoreCase = true) && password == DEMO_ADMIN_PASSWORD

@Composable
fun AdminLoginScreen(onLoginSuccess: () -> Unit, onBack: () -> Unit) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Login Admin", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Text("Masuk untuk mengelola data JelajahKu")
        Spacer(Modifier.height(24.dp))
        OutlinedTextField(email, { email = it; error = "" }, Modifier.fillMaxWidth(), label = { Text("Email admin") }, singleLine = true)
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(password, { password = it; error = "" }, Modifier.fillMaxWidth(), label = { Text("Password") }, visualTransformation = PasswordVisualTransformation(), singleLine = true)
        if (error.isNotBlank()) {
            Spacer(Modifier.height(8.dp))
            Text(error, color = MaterialTheme.colorScheme.error)
        }
        Spacer(Modifier.height(20.dp))
        Button(
            onClick = { if (isDemoAdmin(email, password)) onLoginSuccess() else error = "Email atau password admin salah" },
            modifier = Modifier.fillMaxWidth(),
            enabled = email.isNotBlank() && password.isNotBlank()
        ) { Text("Masuk sebagai Admin") }
        TextButton(onClick = onBack, modifier = Modifier.fillMaxWidth()) { Text("Kembali") }
        Spacer(Modifier.height(12.dp))
        Text("Demo: admin@jelajahku.com / admin123", style = MaterialTheme.typography.labelSmall)
    }
}

const val DEMO_ADMIN_EMAIL_HINT = DEMO_ADMIN_EMAIL

@Composable
fun LoginScreen(onLogin: (String, String) -> Unit, onRegister: () -> Unit, message: String = "") {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.Center) {
        Text("Masuk ke JelajahKu", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(24.dp))
        OutlinedTextField(email, { email = it }, Modifier.fillMaxWidth(), label = { Text("Email") }, singleLine = true)
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(password, { password = it }, Modifier.fillMaxWidth(), label = { Text("Password") }, singleLine = true)
        if (message.isNotBlank()) {
            Spacer(Modifier.height(8.dp))
            Text(message, color = MaterialTheme.colorScheme.error)
        }
        Spacer(Modifier.height(20.dp))
        Button(onClick = { onLogin(email.trim(), password) }, Modifier.fillMaxWidth(), enabled = email.isNotBlank() && password.isNotBlank()) { Text("Masuk") }
        TextButton(onClick = onRegister, Modifier.fillMaxWidth()) { Text("Belum punya akun? Daftar") }
    }
}

