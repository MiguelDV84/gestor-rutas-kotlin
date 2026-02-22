package com.example.mirutapersonal2.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mirutapersonal2.ui.viewmodel.RutaGrabacionViewModel

@Composable
fun SettingsScreen(vm: RutaGrabacionViewModel) {
    var showConfirmDelete by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Text("Ajustes")
        Spacer(modifier = Modifier.height(12.dp))
        Button(
            onClick = { showConfirmDelete = true },
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
        ) {
            Text("Borrar todos los datos")
        }
    }

    if (showConfirmDelete) {
        DeleteConfirmDialog(
            onConfirm = { vm.borrarTodo(); showConfirmDelete = false },
            onDismiss = { showConfirmDelete = false }
        )
    }
}

@Composable
private fun DeleteConfirmDialog(onConfirm: () -> Unit, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Borrar datos") },
        text = { Text("Se eliminaran todas las rutas y waypoints. Esta accion no se puede deshacer.") },
        confirmButton = {
            Button(onClick = onConfirm, colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)) {
                Text("Borrar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancelar") }
        }
    )
}

