package com.example.jelajahku.ui.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jelajahku.R
import com.example.jelajahku.ui.theme.JelajahBlue
import com.example.jelajahku.ui.theme.JelajahTeal

/**
 * Layar pembuka: menampilkan identitas aplikasi sambil menunggu sesi dan
 * data destinasi dimuat, lalu otomatis berpindah ke beranda.
 */
@Composable
fun SplashScreen(onFinished: () -> Unit) {
    LaunchedEffect(Unit) { onFinished() }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.linearGradient(listOf(JelajahBlue, JelajahTeal))),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Surface(
                shape = RoundedCornerShape(26.dp),
                color = Color.White,
                shadowElevation = 10.dp,
                modifier = Modifier.size(96.dp)
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_logo_jelajahku),
                    contentDescription = "Logo JelajahKu",
                    tint = Color.Unspecified,
                    modifier = Modifier.padding(12.dp)
                )
            }
            Spacer(Modifier.height(20.dp))
            Text("JelajahKu", color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(6.dp))
            Text("Jelajah Nusantara, satu tap saja", color = Color.White.copy(alpha = 0.85f))
            Spacer(Modifier.height(28.dp))
            CircularProgressIndicator(color = Color.White, modifier = Modifier.size(28.dp), strokeWidth = 3.dp)
        }
    }
}

@Composable
fun LoadingScreen() { Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator() } }
