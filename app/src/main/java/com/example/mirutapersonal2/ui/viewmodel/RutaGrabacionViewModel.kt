package com.example.mirutapersonal2.ui.viewmodel

import android.app.Application
import android.os.SystemClock
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.mirutapersonal2.data.AppDatabase
import com.example.mirutapersonal2.model.PuntoRuta
import com.example.mirutapersonal2.model.Ruta
import com.example.mirutapersonal2.model.Ubicacion
import com.example.mirutapersonal2.model.Waypoint
import com.example.mirutapersonal2.repository.PuntoRutaRepository
import com.example.mirutapersonal2.repository.RutaRepository
import com.example.mirutapersonal2.repository.WaypointRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.coroutines.Dispatchers
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.math.roundToInt

enum class EstadoGrabacion {
    DETENIDA,
    GRABANDO,
    PAUSADA
}

data class MetricsUiState(
    val distanciaM: Double = 0.0,
    val duracionMs: Long = 0L,
    val velocidadMediaKmh: Double = 0.0
)

class RutaGrabacionViewModel(application: Application) : AndroidViewModel(application) {
    private val db by lazy { AppDatabase.getDatabase(getApplication()) }
    private val rutaRepo by lazy { RutaRepository(db.rutaDao()) }
    private val puntoRepo by lazy { PuntoRutaRepository(db.puntoRutaDao()) }
    private val waypointRepo by lazy { WaypointRepository(db.waypointDao()) }

    private val _estado = MutableStateFlow(EstadoGrabacion.DETENIDA)
    val estado: StateFlow<EstadoGrabacion> = _estado

    private val _metrics = MutableStateFlow(MetricsUiState())
    val metrics: StateFlow<MetricsUiState> = _metrics

    private val _rutasGuardadas = MutableStateFlow<List<Ruta>>(emptyList())
    val rutasGuardadas: StateFlow<List<Ruta>> = _rutasGuardadas.asStateFlow()

    private val _waypoints = MutableStateFlow<List<Waypoint>>(emptyList())
    val waypoints: StateFlow<List<Waypoint>> = _waypoints.asStateFlow()

    private val _rutaSeleccionada = MutableStateFlow<Ruta?>(null)
    val rutaSeleccionada: StateFlow<Ruta?> = _rutaSeleccionada.asStateFlow()

    private val _rutaPuntos = MutableStateFlow<List<PuntoRuta>>(emptyList())
    val rutaPuntos: StateFlow<List<PuntoRuta>> = _rutaPuntos.asStateFlow()

    private val _rutaWaypoints = MutableStateFlow<List<Waypoint>>(emptyList())
    val rutaWaypoints: StateFlow<List<Waypoint>> = _rutaWaypoints.asStateFlow()

    private var rutaIdActual: Long? = null
    private var startElapsedMs: Long = 0L
    private var elapsedWhenPausedMs: Long = 0L
    private var timerJob: Job? = null
    private var tickerJob: Job? = null
    private var waypointJob: Job? = null
    private var rutaPuntosJob: Job? = null
    private var rutaWaypointsJob: Job? = null

    private var lastFix: Ubicacion? = null

    init {
        viewModelScope.launch {
            rutaRepo.obtenerTodas().collect { rutas ->
                _rutasGuardadas.value = rutas
            }
        }
    }

    fun iniciarRuta(ubicacion: Ubicacion?) {
        if (_estado.value == EstadoGrabacion.GRABANDO) return
        limpiarRutaSeleccionada()
        val rutaId = System.currentTimeMillis()
        rutaIdActual = rutaId
        _metrics.value = MetricsUiState()
        lastFix = null

        viewModelScope.launch {
            rutaRepo.insertar(
                Ruta(
                    id = rutaId,
                    nombre = "",
                    distancia = 0.0,
                    duracion = 0L,
                    velocidadMedia = 0.0
                )
            )
        }

        startElapsedMs = SystemClock.elapsedRealtime()
        elapsedWhenPausedMs = 0L
        _estado.value = EstadoGrabacion.GRABANDO
        iniciarTimer()
        if (ubicacion != null) {
            guardarPunto(ubicacion)
        }
        observarWaypoints(rutaId)
    }

    fun pausarRuta() {
        if (_estado.value != EstadoGrabacion.GRABANDO) return
        elapsedWhenPausedMs = calcularDuracionMs()
        _estado.value = EstadoGrabacion.PAUSADA
        timerJob?.cancel()
        tickerJob?.cancel()
    }

    fun reanudarRuta() {
        if (_estado.value != EstadoGrabacion.PAUSADA) return
        startElapsedMs = SystemClock.elapsedRealtime()
        _estado.value = EstadoGrabacion.GRABANDO
        iniciarTimer()
    }

    fun seleccionarRuta(ruta: Ruta) {
        _rutaSeleccionada.value = ruta
        rutaPuntosJob?.cancel()
        rutaWaypointsJob?.cancel()
        rutaPuntosJob = viewModelScope.launch {
            puntoRepo.obtenerPorRuta(ruta.id).collect { items ->
                _rutaPuntos.value = items
            }
        }
        rutaWaypointsJob = viewModelScope.launch {
            waypointRepo.obtenerPorRuta(ruta.id).collect { items ->
                _rutaWaypoints.value = items
            }
        }
    }

    fun limpiarRutaSeleccionada() {
        _rutaSeleccionada.value = null
        _rutaPuntos.value = emptyList()
        _rutaWaypoints.value = emptyList()
        rutaPuntosJob?.cancel()
        rutaWaypointsJob?.cancel()
    }

    fun detenerRuta(guardar: Boolean, nombre: String? = null) {
        if (_estado.value == EstadoGrabacion.DETENIDA) return
        timerJob?.cancel()
        tickerJob?.cancel()
        waypointJob?.cancel()

        val rutaId = rutaIdActual
        if (rutaId != null) {
            val finalMetrics = _metrics.value
            viewModelScope.launch {
                if (guardar) {
                    rutaRepo.actualizar(
                        Ruta(
                            id = rutaId,
                            nombre = nombre ?: nombrePorDefecto(rutaId),
                            distancia = finalMetrics.distanciaM,
                            duracion = finalMetrics.duracionMs,
                            velocidadMedia = finalMetrics.velocidadMediaKmh
                        )
                    )
                } else {
                    waypointRepo.eliminarPorRuta(rutaId)
                    puntoRepo.eliminarPorRuta(rutaId)
                    rutaRepo.eliminarPorId(rutaId)
                }
            }
        }

        rutaIdActual = null
        _metrics.value = MetricsUiState()
        _waypoints.value = emptyList()
        lastFix = null
        _estado.value = EstadoGrabacion.DETENIDA
        _rutaSeleccionada.value = null
        _rutaPuntos.value = emptyList()
        _rutaWaypoints.value = emptyList()
    }

    fun onNuevaUbicacion(ubicacion: Ubicacion?) {
        if (_estado.value != EstadoGrabacion.GRABANDO || ubicacion == null) return
        guardarPunto(ubicacion)
    }

    fun agregarWaypoint(ubicacion: Ubicacion, descripcion: String, fotoPath: String?) {
        val rutaId = rutaIdActual ?: return
        viewModelScope.launch {
            waypointRepo.insertar(
                Waypoint(
                    rutaId = rutaId,
                    lat = ubicacion.lat,
                    lng = ubicacion.lng,
                    descripcion = descripcion,
                    fotoPath = fotoPath
                )
            )
        }
    }

    private fun iniciarTimer() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (true) {
                delay(10_000L)
                val duracion = calcularDuracionMs()
                val distancia = _metrics.value.distanciaM
                val velocidad = calcularVelocidadMediaKmh(distancia, duracion)
                _metrics.value = MetricsUiState(distancia, duracion, velocidad)
            }
        }
        iniciarTickerTiempoReal()
    }

    private fun iniciarTickerTiempoReal() {
        tickerJob?.cancel()
        tickerJob = viewModelScope.launch {
            while (true) {
                delay(1_000L)
                val duracion = calcularDuracionMs()
                val distancia = _metrics.value.distanciaM
                val velocidad = calcularVelocidadMediaKmh(distancia, duracion)
                _metrics.value = MetricsUiState(distancia, duracion, velocidad)
            }
        }
    }

    private fun calcularDuracionMs(): Long {
        return if (_estado.value == EstadoGrabacion.PAUSADA) {
            elapsedWhenPausedMs
        } else {
            elapsedWhenPausedMs + (SystemClock.elapsedRealtime() - startElapsedMs)
        }
    }

    private fun guardarPunto(ubicacion: Ubicacion) {
        val rutaId = rutaIdActual ?: return
        val distanciaIncremento = lastFix?.let { distanciaEntre(it, ubicacion) } ?: 0.0
        val nuevaDistancia = _metrics.value.distanciaM + distanciaIncremento
        val duracion = calcularDuracionMs()
        val velocidad = calcularVelocidadMediaKmh(nuevaDistancia, duracion)
        _metrics.value = MetricsUiState(nuevaDistancia, duracion, velocidad)
        lastFix = ubicacion

        viewModelScope.launch {
            puntoRepo.insertar(
                PuntoRuta(
                    rutaId = rutaId,
                    lat = ubicacion.lat,
                    lng = ubicacion.lng
                )
            )
        }
    }

    private fun observarWaypoints(rutaId: Long) {
        waypointJob?.cancel()
        waypointJob = viewModelScope.launch {
            waypointRepo.obtenerPorRuta(rutaId).collect { items ->
                _waypoints.value = items
            }
        }
    }

    private fun calcularVelocidadMediaKmh(distanciaM: Double, duracionMs: Long): Double {
        if (duracionMs <= 0) return 0.0
        val horas = duracionMs / 3_600_000.0
        return (distanciaM / 1000.0) / horas
    }

    private fun distanciaEntre(a: Ubicacion, b: Ubicacion): Double {
        val resultados = FloatArray(1)
        android.location.Location.distanceBetween(
            a.lat, a.lng, b.lat, b.lng, resultados
        )
        return resultados[0].toDouble()
    }

    private fun nombrePorDefecto(rutaId: Long): String {
        val formato = SimpleDateFormat("dd/MM/yy_HH:mm:ss", Locale.getDefault())
        return "RUTA_${formato.format(Date(rutaId))}"
    }

    fun nombreSugerido(): String {
        val id = rutaIdActual ?: System.currentTimeMillis()
        return nombrePorDefecto(id)
    }

    fun borrarTodo() {
        viewModelScope.launch {
            waypointRepo.eliminarTodos()
            puntoRepo.eliminarTodos()
            rutaRepo.eliminarTodas()
        }
        _rutasGuardadas.value = emptyList()
        _rutaSeleccionada.value = null
        _rutaPuntos.value = emptyList()
        _rutaWaypoints.value = emptyList()
        _waypoints.value = emptyList()
    }

    // Funciones síncronas para compartir
    suspend fun cargarPuntosRutaSincrono(rutaId: Long): List<PuntoRuta> {
        return withContext(Dispatchers.IO) {
            try {
                puntoRepo.obtenerPorRuta(rutaId).first()
            } catch (e: Exception) {
                e.printStackTrace()
                android.util.Log.e("RutaGrabacionVM", "Error cargando puntos: ${e.message}", e)
                emptyList()
            }
        }
    }

    suspend fun cargarWaypointsSincrono(rutaId: Long): List<Waypoint> {
        return withContext(Dispatchers.IO) {
            try {
                waypointRepo.obtenerPorRuta(rutaId).first()
            } catch (e: Exception) {
                e.printStackTrace()
                android.util.Log.e("RutaGrabacionVM", "Error cargando waypoints: ${e.message}", e)
                emptyList()
            }
        }
    }

    fun exportarRutaAGpx(ruta: Ruta, puntos: List<PuntoRuta>, waypoints: List<Waypoint>): File? {
        return try {
            val formatoFecha = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US)
            val nombreArchivo = "ruta_${ruta.id}.gpx"
            val archivo = File(
                getApplication<Application>().getExternalFilesDir(null),
                nombreArchivo
            )

            val gpxContent = buildString {
                appendLine("<?xml version=\"1.0\" encoding=\"UTF-8\"?>")
                appendLine("<gpx version=\"1.1\" creator=\"Mi Ruta Personal 2\"")
                appendLine("  xmlns=\"http://www.topografix.com/GPX/1/1\"")
                appendLine("  xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\"")
                appendLine("  xsi:schemaLocation=\"http://www.topografix.com/GPX/1/1 http://www.topografix.com/GPX/1/1/gpx.xsd\">")
                appendLine("  <metadata>")
                appendLine("    <name>${ruta.nombre.ifBlank { "Ruta sin nombre" }}</name>")
                appendLine("    <time>${formatoFecha.format(Date(ruta.id))}</time>")
                appendLine("  </metadata>")

                // Waypoints
                waypoints.forEach { waypoint ->
                    appendLine("  <wpt lat=\"${waypoint.lat}\" lon=\"${waypoint.lng}\">")
                    appendLine("    <name>${waypoint.descripcion}</name>")
                    if (waypoint.fotoPath != null) {
                        appendLine("    <desc>Foto: ${waypoint.fotoPath}</desc>")
                    }
                    appendLine("  </wpt>")
                }

                // Track
                appendLine("  <trk>")
                appendLine("    <name>${ruta.nombre.ifBlank { "Ruta sin nombre" }}</name>")
                appendLine("    <trkseg>")
                puntos.forEach { punto ->
                    appendLine("      <trkpt lat=\"${punto.lat}\" lon=\"${punto.lng}\">")
                    appendLine("        <time>${formatoFecha.format(Date(punto.timestamp))}</time>")
                    appendLine("      </trkpt>")
                }
                appendLine("    </trkseg>")
                appendLine("  </trk>")
                appendLine("</gpx>")
            }

            archivo.writeText(gpxContent)
            archivo
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
}
