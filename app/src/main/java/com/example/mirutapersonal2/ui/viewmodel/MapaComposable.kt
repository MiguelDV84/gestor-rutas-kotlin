package com.example.mirutapersonal2.ui.viewmodel

import android.content.Context
import android.graphics.Color
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import com.example.mirutapersonal2.model.PuntoRuta
import com.example.mirutapersonal2.model.Ubicacion
import com.example.mirutapersonal2.model.Waypoint
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.CustomZoomButtonsController
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker
import org.osmdroid.views.overlay.Polyline
import androidx.core.content.ContextCompat

@Composable
fun MapaUbicacion(
    ubicacionActual: Ubicacion?,
    puntosGuardados: List<Ubicacion>,
    waypoints: List<Waypoint>,
    rutaPuntos: List<PuntoRuta>,
    rutaWaypoints: List<Waypoint>,
    context: Context,
    recenterRequest: Int = 0,
    modifier: Modifier = Modifier
) {
    val mapView = remember {
        MapView(context).apply {
            Configuration.getInstance().load(
                context,
                context.getSharedPreferences("osmdroid", Context.MODE_PRIVATE)
            )
            setTileSource(TileSourceFactory.MAPNIK)
            zoomController.setVisibility(CustomZoomButtonsController.Visibility.NEVER)
            setMultiTouchControls(true)
            isClickable = true
            controller.setZoom(15.0)
        }
    }

    LaunchedEffect(ubicacionActual, puntosGuardados, waypoints, rutaPuntos, rutaWaypoints) {
        mapView.overlays.clear()

        if (rutaPuntos.isNotEmpty()) {
            val polyline = Polyline(mapView)
            polyline.setPoints(rutaPuntos.map { GeoPoint(it.lat, it.lng) })
            polyline.outlinePaint.color = Color.BLUE
            polyline.outlinePaint.strokeWidth = 6f
            mapView.overlays.add(polyline)
            mapView.controller.setCenter(GeoPoint(rutaPuntos.first().lat, rutaPuntos.first().lng))
        }

        val centro = ubicacionActual?.let { GeoPoint(it.lat, it.lng) }
        if (centro != null) {
            mapView.controller.setCenter(centro)
            val marker = Marker(mapView)
            marker.position = centro
            marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_CENTER)
            marker.title = "Ubicacion actual"
            // Usar icono personalizado estilo Google Maps
            val locationIcon = ContextCompat.getDrawable(context, com.example.mirutapersonal2.R.drawable.ic_my_location)
            if (locationIcon != null) {
                marker.icon = locationIcon
            }
            mapView.overlays.add(marker)
        }

        puntosGuardados.forEach { punto ->
            val marker = Marker(mapView)
            marker.position = GeoPoint(punto.lat, punto.lng)
            marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
            marker.title = "Punto guardado"
            mapView.overlays.add(marker)
        }

        val waypointIcon = ContextCompat.getDrawable(context, android.R.drawable.ic_menu_mylocation)
        waypoints.forEach { waypoint ->
            val marker = Marker(mapView)
            marker.position = GeoPoint(waypoint.lat, waypoint.lng)
            marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
            marker.title = waypoint.descripcion
            if (waypointIcon != null) {
                marker.icon = waypointIcon
            }
            mapView.overlays.add(marker)
        }

        val redIcon = ContextCompat.getDrawable(context, android.R.drawable.presence_busy)
        rutaWaypoints.forEach { waypoint ->
            val marker = Marker(mapView)
            marker.position = GeoPoint(waypoint.lat, waypoint.lng)
            marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
            marker.title = waypoint.descripcion
            if (redIcon != null) {
                marker.icon = redIcon
            }
            mapView.overlays.add(marker)
        }

        mapView.invalidate()
    }

    LaunchedEffect(recenterRequest) {
        val centro = ubicacionActual?.let { GeoPoint(it.lat, it.lng) }
        if (centro != null) {
            mapView.controller.setCenter(centro)
            mapView.invalidate()
        }
    }

    AndroidView(
        modifier = modifier,
        factory = { mapView }
    )
}