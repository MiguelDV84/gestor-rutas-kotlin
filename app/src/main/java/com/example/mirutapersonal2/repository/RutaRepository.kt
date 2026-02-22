package com.example.mirutapersonal2.repository

import com.example.mirutapersonal2.dao.RutaDao
import com.example.mirutapersonal2.model.Ruta
import kotlinx.coroutines.flow.Flow

class RutaRepository(private val rutaDao: RutaDao) {
    suspend fun insertar(ruta: Ruta) = rutaDao.insertar(ruta)
    suspend fun actualizar(ruta: Ruta) = rutaDao.actualizar(ruta)
    suspend fun eliminarPorId(rutaId: Long) = rutaDao.eliminarPorId(rutaId)
    fun obtenerTodas(): Flow<List<Ruta>> = rutaDao.obtenerTodas()
    suspend fun eliminarTodas() = rutaDao.eliminarTodas()
}
