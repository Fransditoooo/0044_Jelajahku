package com.example.jelajahku.ui.components

import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

private const val LOCAL_NETWORK_PERMISSION = "android.permission.ACCESS_LOCAL_NETWORK"

private fun hasLocalNetworkPermission(context: Context): Boolean =
    context.checkSelfPermission(LOCAL_NETWORK_PERMISSION) == PackageManager.PERMISSION_GRANTED

/**
 * Android 16 (API 36) ke atas memblokir koneksi ke alamat jaringan lokal
 * (mis. 10.0.2.2 milik emulator) sampai izin ACCESS_LOCAL_NETWORK diberikan.
 * Gate ini meminta izin tersebut sebelum layar utama ditampilkan.
 */
@Composable
fun LocalNetworkPermissionGate(content: @Composable () -> Unit) {
    if (Build.VERSION.SDK_INT < 36) {
        content()
        return
    }

    val context = LocalContext.current
    var granted by remember { mutableStateOf(hasLocalNetworkPermission(context)) }
    var asked by remember { mutableStateOf(false) }
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { result ->
        granted = result
        asked = true
    }

    LaunchedEffect(Unit) {
        if (!granted && !asked) launcher.launch(LOCAL_NETWORK_PERMISSION)
    }

    if (granted) {
        content()
    } else {
        Column(
            modifier = Modifier.fillMaxSize().padding(28.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Izin jaringan lokal diperlukan", style = MaterialTheme.typography.titleLarge, textAlign = TextAlign.Center)
            Spacer(Modifier.height(10.dp))
            Text(
                "JelajahKu menghubungi server backend di jaringan lokal (10.0.2.2:3000). Izinkan akses jaringan lokal agar data destinasi dapat dimuat.",
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(20.dp))
            Button(onClick = { launcher.launch(LOCAL_NETWORK_PERMISSION) }) { Text("Izinkan akses") }
        }
    }
}
