package com.example.mirutapersonal2.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Environment
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import com.example.mirutapersonal2.model.Ubicacion
import com.example.mirutapersonal2.model.Waypoint
import com.example.mirutapersonal2.ui.viewmodel.RutaGrabacionViewModel
import java.io.File

@Composable
fun WaypointDialog(
    ubicacion: Ubicacion?,
    vm: RutaGrabacionViewModel,
    onDismiss: () -> Unit,
) {
    val context = LocalContext.current
    var descripcion by remember { mutableStateOf("") }
    var fotoPath by remember { mutableStateOf<String?>(null) }
    var fotoUri by remember { mutableStateOf<Uri?>(null) }

    val takePictureLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicture()
    ) { success ->
        if (!success) {
            fotoPath = null
            fotoUri = null
        }
    }

    val cameraPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            val archivo = crearImagenFile(context)
            val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", archivo)
            fotoPath = archivo.absolutePath
            fotoUri = uri
            takePictureLauncher.launch(uri)
        }
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Añadir waypoint") },
        text = {
            Column {
                OutlinedTextField(
                    value = descripcion,
                    onValueChange = { descripcion = it },
                    label = { Text("Descripción") }
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedButton(
                    onClick = {
                        val hasPermission = ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED
                        if (hasPermission) {
                            val archivo = crearImagenFile(context)
                            val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", archivo)
                            fotoPath = archivo.absolutePath
                            fotoUri = uri
                            takePictureLauncher.launch(uri)
                        } else {
                            cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                        }
                    }
                ) {
                    Icon(Icons.Filled.PhotoCamera, contentDescription = "Cámara")
                }
                if (fotoPath != null) Text("Foto lista")
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (ubicacion != null && descripcion.isNotBlank()) {
                        vm.agregarWaypoint(ubicacion, descripcion.trim(), fotoPath)
                    }
                    onDismiss()
                }
            ) {
                Text("Guardar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancelar") }
        }
    )
}

@Composable
fun WaypointsViewDialog(waypoints: List<Waypoint>, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Waypoints (${waypoints.size})") },
        text = {
            if (waypoints.isEmpty()) {
                Text("No hay waypoints guardados en esta ruta")
            } else {
                LazyColumn(modifier = Modifier.heightIn(max = 360.dp)) {
                    items(waypoints) { waypoint ->
                        WaypointItemView(waypoint)
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text("Cerrar") }
        }
    )
}

@Composable
private fun WaypointItemView(waypoint: Waypoint) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .background(MaterialTheme.colorScheme.surfaceVariant, shape = RoundedCornerShape(8.dp))
            .padding(12.dp)
    ) {
        Text(
            text = waypoint.descripcion,
            style = MaterialTheme.typography.titleMedium
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Lat: ${waypoint.lat}, Lng: ${waypoint.lng}",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(8.dp))

        val bitmap = remember(waypoint.fotoPath) {
            waypoint.fotoPath?.let { path ->
                android.util.Log.d("WaypointView", "Intentando cargar foto: $path")
                val file = java.io.File(path)
                if (!file.exists()) {
                    android.util.Log.e("WaypointView", "La foto no existe: $path")
                    null
                } else {
                    android.util.Log.d("WaypointView", "Foto existe, tamaño: ${file.length()} bytes")
                    runCatching { android.graphics.BitmapFactory.decodeFile(path) }
                        .onFailure { e -> android.util.Log.e("WaypointView", "Error al decodificar: ${e.message}") }
                        .getOrNull()
                }
            }
        }

        if (bitmap != null) {
            Spacer(modifier = Modifier.height(4.dp))
            Image(
                bitmap = bitmap.asImageBitmap(),
                contentDescription = "Foto del waypoint",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
            )
        } else if (waypoint.fotoPath != null) {
            Text(
                "Error al cargar foto",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error
            )
        } else {
            Text(
                "Sin foto",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

private fun crearImagenFile(context: android.content.Context): File {
    val dir = context.getExternalFilesDir(Environment.DIRECTORY_PICTURES) ?: context.cacheDir
    return File.createTempFile("waypoint_", ".jpg", dir)
}

