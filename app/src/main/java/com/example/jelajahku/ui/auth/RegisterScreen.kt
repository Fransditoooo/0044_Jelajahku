package com.example.jelajahku.ui.auth

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.input.PasswordVisualTransformation

@Composable
fun RegisterScreen(onRegister: (String, String, String) -> Unit, onLogin: () -> Unit, message: String = "") {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.Center) {
        Text("Buat akun JelajahKu", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(24.dp))
        OutlinedTextField(name, { name = it }, Modifier.fillMaxWidth(), label = { Text("Nama lengkap") }, singleLine = true)
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(email, { email = it }, Modifier.fillMaxWidth(), label = { Text("Email") }, singleLine = true)
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(password, { password = it; error = "" }, Modifier.fillMaxWidth(), label = { Text("Password minimal 8 karakter") }, visualTransformation = PasswordVisualTransformation(), singleLine = true)
        if (error.isNotBlank() || message.isNotBlank()) {
            Spacer(Modifier.height(8.dp))
            Text(if (error.isNotBlank()) error else message, color = MaterialTheme.colorScheme.error)
        }
        Spacer(Modifier.height(20.dp))
        Button(
            onClick = {
                if (password.length < 8) error = "Password harus minimal 8 karakter"
                else onRegister(name.trim(), email.trim(), password)
            },
            Modifier.fillMaxWidth(),
            enabled = name.isNotBlank() && email.isNotBlank() && password.isNotBlank()
        ) { Text("Daftar") }
        TextButton(onClick = onLogin, Modifier.fillMaxWidth()) { Text("Sudah punya akun? Masuk") }
    }
}

