package com.example.mirutapersonal2.dao

import androidx.room.*
import com.example.mirutapersonal2.model.PuntoInteres
import kotlinx.coroutines.flow.Flow

@Dao
interface PuntoInteresDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(punto: PuntoInteres)
    @Query("SELECT * FROM punto_interes ORDER BY nombre ASC")
    fun obtenerTodos(): Flow<List<PuntoInteres>>
    @Delete
    suspend fun eliminar(punto: PuntoInteres)
}