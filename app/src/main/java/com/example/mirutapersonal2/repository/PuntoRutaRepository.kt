package com.example.mirutapersonal2.repository

import com.example.mirutapersonal2.dao.PuntoRutaDao
import com.example.mirutapersonal2.model.PuntoRuta
import kotlinx.coroutines.flow.Flow

class PuntoRutaRepository(private val puntoRutaDao: PuntoRutaDao) {
    suspend fun insertar(punto: PuntoRuta) = puntoRutaDao.insertar(punto)
    suspend fun eliminarPorRuta(rutaId: Long) = puntoRutaDao.eliminarPorRuta(rutaId)
    fun obtenerPorRuta(rutaId: Long): Flow<List<PuntoRuta>> = puntoRutaDao.obtenerPorRuta(rutaId)
    suspend fun eliminarTodos() = puntoRutaDao.eliminarTodos()
}
