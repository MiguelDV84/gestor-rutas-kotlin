package com.example.mirutapersonal2

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Adjust
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mirutapersonal2.ui.components.BottomNavigationBar
import com.example.mirutapersonal2.ui.screens.*
import com.example.mirutapersonal2.ui.theme.MiRutaPersonal2Theme
import com.example.mirutapersonal2.ui.viewmodel.EstadoGrabacion
import com.example.mirutapersonal2.ui.viewmodel.RutaGrabacionViewModel
import com.example.mirutapersonal2.ui.viewmodel.SensorViewModel
import com.example.mirutapersonal2.ui.viewmodel.UbicacionViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MiRutaPersonal2Theme {
                RutaPersonalApp()
            }
        }
    }
}

@Composable
fun RutaPersonalApp() {
    val sensorVm: SensorViewModel = viewModel()
    val ubicacionVm: UbicacionViewModel = viewModel()
    val rutaVm: RutaGrabacionViewModel = viewModel()
    val context = LocalContext.current

    // Estados UI
    var selectedTab by remember { mutableStateOf(0) }
    var recenterRequest by remember { mutableStateOf(0) }
    var showWaypointDialog by remember { mutableStateOf(false) }
    var showWaypointsDialog by remember { mutableStateOf(false) }

    // Launcher para permisos de ubicación
    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) ubicacionVm.obtenerUbicacionActual()
    }

    // Inicializar permisos y sensores
    LaunchedEffect(Unit) {
        sensorVm.iniciarSensor(context)
        if (ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            ubicacionVm.obtenerUbicacionActual()
        } else {
            permissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
        }
    }

    // Estados reactivos
    val ubicacionActual = ubicacionVm.ubicacion.collectAsState().value
    val estadoGrabacion = rutaVm.estado.collectAsState().value
    val metrics = rutaVm.metrics.collectAsState().value
    val rutasGuardadas = rutaVm.rutasGuardadas.collectAsState().value
    val waypoints = rutaVm.waypoints.collectAsState().value
    val rutaSeleccionada = rutaVm.rutaSeleccionada.collectAsState().value
    val rutaPuntos = rutaVm.rutaPuntos.collectAsState().value
    val rutaWaypoints = rutaVm.rutaWaypoints.collectAsState().value

    // Actualizar ubicación cuando hay cambios
    LaunchedEffect(ubicacionActual) {
        rutaVm.onNuevaUbicacion(ubicacionActual)
    }

    // Actualizar ubicación en tiempo real durante grabación
    LaunchedEffect(estadoGrabacion) {
        if (estadoGrabacion == EstadoGrabacion.GRABANDO) {
            while (isActive) {
                ubicacionVm.obtenerUbicacionActual()
                delay(2000L)
            }
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            BottomNavigationBar(selectedTab) { selectedTab = it }
        },
        floatingActionButton = {
            if (selectedTab == 0) {
                FloatingActionButtonsStack(
                    estado = estadoGrabacion,
                    ubicacion = ubicacionActual,
                    onRecenter = { recenterRequest++ },
                    onInitiate = { rutaVm.iniciarRuta(ubicacionActual) },
                    onPause = { rutaVm.pausarRuta() },
                    onResume = { rutaVm.reanudarRuta() }
                )
            }
        }
    ) { paddingValues ->
        Box(modifier = Modifier.fillMaxSize().padding(paddingValues)) {
            when (selectedTab) {
                0 -> MapScreenContent(
                    vm = rutaVm,
                    ubicacion = ubicacionActual,
                    estado = estadoGrabacion,
                    metrics = metrics,
                    waypoints = waypoints,
                    rutaSeleccionada = rutaSeleccionada,
                    rutaPuntos = rutaPuntos,
                    rutaWaypoints = rutaWaypoints,
                    recenterRequest = recenterRequest,
                    onAddWaypoint = { showWaypointDialog = true },
                    onViewWaypoints = { showWaypointsDialog = true },
                    onShowSavedRoutes = { selectedTab = 1 }
                )

                1 -> RoutesScreen(
                    routes = rutasGuardadas,
                    vm = rutaVm,
                    onSelectRoute = { ruta ->
                        rutaVm.seleccionarRuta(ruta)
                        selectedTab = 0
                    }
                )

                2 -> SettingsScreen(vm = rutaVm)
            }
        }
    }

    // Diálogos
    if (showWaypointDialog && estadoGrabacion != EstadoGrabacion.DETENIDA) {
        WaypointDialog(
            ubicacion = ubicacionActual,
            vm = rutaVm,
            onDismiss = { showWaypointDialog = false }
        )
    }

    if (showWaypointsDialog && rutaSeleccionada != null) {
        android.util.Log.d("MainActivity", "Mostrando diálogo de waypoints. Ruta: ${rutaSeleccionada.nombre}, Waypoints: ${rutaWaypoints.size}")
        rutaWaypoints.forEach { wp ->
            android.util.Log.d("MainActivity", "Waypoint: ${wp.descripcion}, fotoPath: ${wp.fotoPath}")
        }
        WaypointsViewDialog(
            waypoints = rutaWaypoints,
            onDismiss = { showWaypointsDialog = false }
        )
    }
}

@Composable
private fun MapScreenContent(
    vm: RutaGrabacionViewModel,
    ubicacion: com.example.mirutapersonal2.model.Ubicacion?,
    estado: EstadoGrabacion,
    metrics: com.example.mirutapersonal2.ui.viewmodel.MetricsUiState,
    waypoints: List<com.example.mirutapersonal2.model.Waypoint>,
    rutaSeleccionada: com.example.mirutapersonal2.model.Ruta?,
    rutaPuntos: List<com.example.mirutapersonal2.model.PuntoRuta>,
    rutaWaypoints: List<com.example.mirutapersonal2.model.Waypoint>,
    recenterRequest: Int,
    onAddWaypoint: () -> Unit,
    onViewWaypoints: () -> Unit,
    onShowSavedRoutes: () -> Unit,
) {
    MapScreen(
        vm = vm,
        ubicacion = ubicacion,
        estado = estado,
        metrics = metrics,
        waypoints = waypoints,
        rutaSeleccionada = rutaSeleccionada,
        rutaPuntos = rutaPuntos,
        rutaWaypoints = rutaWaypoints,
        recenterRequest = recenterRequest,
        onRecenter = {},
        onAddWaypoint = onAddWaypoint,
        onViewWaypoints = onViewWaypoints,
        onShowSavedRoutes = onShowSavedRoutes
    )
}

@Composable
private fun FloatingActionButtonsStack(
    estado: EstadoGrabacion,
    ubicacion: com.example.mirutapersonal2.model.Ubicacion?,
    onRecenter: () -> Unit,
    onInitiate: () -> Unit,
    onPause: () -> Unit,
    onResume: () -> Unit,
) {
    Column(horizontalAlignment = Alignment.End) {
        FloatingActionButton(onClick = onRecenter) {
            Icon(Icons.Filled.Adjust, contentDescription = "Mi ubicación")
        }
        Spacer(modifier = Modifier.height(12.dp))
        FloatingActionButton(
            onClick = {
                when (estado) {
                    EstadoGrabacion.DETENIDA -> onInitiate()
                    EstadoGrabacion.GRABANDO -> onPause()
                    EstadoGrabacion.PAUSADA -> onResume()
                }
            },
            containerColor = MaterialTheme.colorScheme.primary
        ) {
            Icon(
                when (estado) {
                    EstadoGrabacion.DETENIDA -> Icons.Filled.PlayArrow
                    EstadoGrabacion.GRABANDO -> Icons.Filled.Pause
                    EstadoGrabacion.PAUSADA -> Icons.Filled.PlayArrow
                },
                contentDescription = when (estado) {
                    EstadoGrabacion.DETENIDA -> "Iniciar grabación"
                    EstadoGrabacion.GRABANDO -> "Pausar grabación"
                    EstadoGrabacion.PAUSADA -> "Reanudar grabación"
                }
            )
        }
    }
}
