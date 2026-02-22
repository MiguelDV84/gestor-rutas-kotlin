package com.example.mirutapersonal2.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import com.example.mirutapersonal2.model.Ruta
import com.example.mirutapersonal2.ui.viewmodel.RutaGrabacionViewModel
import android.content.Intent
import kotlinx.coroutines.launch
import java.util.Locale

@Composable
fun RoutesScreen(
    routes: List<Ruta>,
    vm: RutaGrabacionViewModel,
    onSelectRoute: (Ruta) -> Unit,
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    LazyColumn(modifier = Modifier.fillMaxSize().padding(12.dp)) {
        items(routes) { ruta ->
            RouteCard(
                ruta = ruta,
                onSelect = { onSelectRoute(ruta) },
                onShare = {
                    scope.launch {
                        shareRoute(context, vm, ruta)
                    }
                }
            )
        }
    }
}

@Composable
private fun RouteCard(
    ruta: Ruta,
    onSelect: () -> Unit,
    onShare: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .clickable(onClick = onSelect)
            ) {
                Text(ruta.nombre.ifBlank { "(Sin nombre)" }, style = MaterialTheme.typography.titleMedium)
                Text("Tiempo: ${formatTiempo(ruta.duracion)}", style = MaterialTheme.typography.bodyMedium)
                Text("Distancia: ${String.format(Locale.getDefault(), "%.1f", ruta.distancia)} m", style = MaterialTheme.typography.bodyMedium)
            }
            IconButton(onClick = onShare) {
                Icon(Icons.Filled.Share, contentDescription = "Compartir ruta", tint = MaterialTheme.colorScheme.primary)
            }
        }
    }
}

private suspend fun shareRoute(
    context: android.content.Context,
    vm: RutaGrabacionViewModel,
    ruta: Ruta
) {
    try {
        val puntos = vm.cargarPuntosRutaSincrono(ruta.id)
        val waypoints = vm.cargarWaypointsSincrono(ruta.id)
        val archivo = vm.exportarRutaAGpx(ruta, puntos, waypoints)

        if (archivo != null && archivo.exists()) {
            val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", archivo)
            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "application/gpx+xml"
                putExtra(Intent.EXTRA_STREAM, uri)
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            context.startActivity(Intent.createChooser(intent, "Compartir archivo GPX"))
        }
    } catch (e: Exception) {
        e.printStackTrace()
    }
}

