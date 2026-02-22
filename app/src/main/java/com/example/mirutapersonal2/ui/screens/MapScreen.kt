package com.example.mirutapersonal2.ui.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mirutapersonal2.model.Ruta
import com.example.mirutapersonal2.model.Ubicacion
import com.example.mirutapersonal2.model.Waypoint
import com.example.mirutapersonal2.ui.viewmodel.EstadoGrabacion
import com.example.mirutapersonal2.ui.viewmodel.MapaUbicacion
import com.example.mirutapersonal2.ui.viewmodel.MetricsUiState
import com.example.mirutapersonal2.ui.viewmodel.RutaGrabacionViewModel
import java.util.Locale

@SuppressLint("DefaultLocale")
@Composable
fun MapScreen(
    vm: RutaGrabacionViewModel,
    ubicacion: Ubicacion?,
    estado: EstadoGrabacion,
    metrics: MetricsUiState,
    waypoints: List<Waypoint>,
    rutaSeleccionada: Ruta?,
    rutaPuntos: List<com.example.mirutapersonal2.model.PuntoRuta>,
    rutaWaypoints: List<Waypoint>,
    recenterRequest: Int,
    onRecenter: () -> Unit,
    onAddWaypoint: () -> Unit,
    onViewWaypoints: () -> Unit,
    onShowSavedRoutes: () -> Unit,
) {
    val context = LocalContext.current

    Box(modifier = Modifier.fillMaxSize()) {
        // Mapa
        MapaUbicacion(
            ubicacionActual = ubicacion,
            puntosGuardados = emptyList(),
            waypoints = waypoints,
            rutaPuntos = rutaPuntos,
            rutaWaypoints = rutaWaypoints,
            context = context,
            recenterRequest = recenterRequest,
            modifier = Modifier.fillMaxSize()
        )
        // Botón añadir waypoint
        if (estado != EstadoGrabacion.DETENIDA) {
            FloatingActionButton(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(12.dp),
                onClick = onAddWaypoint,
                containerColor = MaterialTheme.colorScheme.secondary
            ) {
                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(8.dp)
                ) {
                    Icon(Icons.Filled.Add, contentDescription = "Añadir waypoint", modifier = Modifier.size(24.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Waypoint", fontSize = 12.sp)
                }
            }
        }
        // Panel métricas grabación
        if (estado != EstadoGrabacion.DETENIDA) {
            MetricsPanel(metrics, vm, ubicacion)
        }

        // Panel ruta seleccionada
        if (rutaSeleccionada != null) {
            SelectedRoutePanel(rutaSeleccionada, onViewWaypoints)
        }

    }
}

@Composable
private fun MetricsPanel(
    metrics: MetricsUiState,
    vm: RutaGrabacionViewModel,
    ubicacion: Ubicacion?
) {
    var showGuardar by remember { mutableStateOf(false) }
    var nombreRuta by remember { mutableStateOf("") }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(12.dp)
                .background(Color.Black.copy(alpha = 0.6f), RoundedCornerShape(12.dp))
                .padding(12.dp)
        ) {
            Text("Distancia: ${String.format(Locale.getDefault(), "%.1f", metrics.distanciaM)} m", color = Color.White, fontSize = 14.sp)
            Text("Tiempo: ${formatTiempo(metrics.duracionMs)}", color = Color.White, fontSize = 14.sp)
            Text("Vel. media: ${String.format(Locale.getDefault(), "%.2f", metrics.velocidadMediaKmh)} km/h", color = Color.White, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Row {
                Button(onClick = { nombreRuta = vm.nombreSugerido(); showGuardar = true }) {
                    Icon(Icons.Filled.Stop, contentDescription = "Detener grabación", modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Detener")
                }
                Spacer(modifier = Modifier.width(8.dp))
                OutlinedButton(onClick = { vm.detenerRuta(guardar = false) }) {
                    Text("Descartar")
                }
            }
        }

        if (showGuardar) {
            GuardarRutaDialog(
                nombreDefault = nombreRuta,
                onConfirm = { nombre ->
                    vm.detenerRuta(guardar = true, nombre = nombre)
                    showGuardar = false
                },
                onDismiss = { showGuardar = false }
            )
        }
    }
}

@Composable
private fun SelectedRoutePanel(ruta: Ruta, onShowWaypoints: () -> Unit) {
    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(12.dp)
                .background(Color.Black.copy(alpha = 0.6f), RoundedCornerShape(12.dp))
                .padding(12.dp)
        ) {
            Text("Ruta: ${ruta.nombre.ifBlank { "(Sin nombre)" }}", color = Color.White, fontSize = 14.sp)
            Text("Distancia: ${String.format(Locale.getDefault(), "%.1f", ruta.distancia)} m", color = Color.White, fontSize = 14.sp)
            Text("Tiempo: ${formatTiempo(ruta.duracion)}", color = Color.White, fontSize = 14.sp)
            Text("Vel. media: ${String.format(Locale.getDefault(), "%.2f", ruta.velocidadMedia)} km/h", color = Color.White, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = onShowWaypoints) {
                Text("Waypoints")
            }
        }
    }
}

@Composable
private fun GuardarRutaDialog(
    nombreDefault: String,
    onConfirm: (String) -> Unit,
    onDismiss: () -> Unit
) {
    var nombre by remember { mutableStateOf(nombreDefault) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Guardar ruta") },
        text = {
            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre") }
            )
        },
        confirmButton = {
            Button(onClick = { onConfirm(nombre.trim().ifBlank { nombreDefault }) }) {
                Text("Guardar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancelar") }
        }
    )
}

fun formatTiempo(ms: Long): String {
    val totalSeconds = (ms / 1000).toInt()
    val hours = totalSeconds / 3600
    val minutes = (totalSeconds % 3600) / 60
    val seconds = totalSeconds % 60
    return String.format(Locale.getDefault(), "%02d:%02d:%02d", hours, minutes, seconds)
}

