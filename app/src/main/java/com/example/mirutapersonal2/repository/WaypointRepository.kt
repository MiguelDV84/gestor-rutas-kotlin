package com.example.mirutapersonal2.repository

import com.example.mirutapersonal2.dao.WaypointDao
import com.example.mirutapersonal2.model.Waypoint
import kotlinx.coroutines.flow.Flow

class WaypointRepository(private val waypointDao: WaypointDao) {
    suspend fun insertar(waypoint: Waypoint) = waypointDao.insertar(waypoint)
    fun obtenerPorRuta(rutaId: Long): Flow<List<Waypoint>> = waypointDao.obtenerPorRuta(rutaId)
    suspend fun eliminarPorRuta(rutaId: Long) = waypointDao.eliminarPorRuta(rutaId)
    suspend fun eliminarTodos() = waypointDao.eliminarTodos()
}
