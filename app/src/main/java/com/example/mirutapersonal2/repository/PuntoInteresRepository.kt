package com.example.mirutapersonal2.repository

import com.example.mirutapersonal2.dao.PuntoInteresDao
import com.example.mirutapersonal2.model.PuntoInteres

class PuntoInteresRepository(private val dao: PuntoInteresDao) {
    fun obtenerTodos() = dao.obtenerTodos()
    suspend fun guardar(punto: PuntoInteres) = dao.insertar(punto)
}