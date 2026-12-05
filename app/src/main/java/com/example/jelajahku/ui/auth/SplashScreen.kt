package com.example.jelajahku.ui.auth

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SplashScreen(onFinished: () -> Unit) {
    Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Text("JelajahKu", style = MaterialTheme.typography.headlineLarge)
        Text("Rencanakan perjalananmu dengan mudah")
        Spacer(Modifier.height(24.dp))
        Button(onClick = onFinished) { Text("Mulai") }
    }
}

@Composable
fun LoadingScreen() { Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator() } }

