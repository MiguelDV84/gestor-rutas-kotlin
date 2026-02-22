package com.example.mirutapersonal2.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.mirutapersonal2.model.PuntoRuta
import kotlinx.coroutines.flow.Flow

@Dao
interface PuntoRutaDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(punto: PuntoRuta)

    @Query("DELETE FROM punto_ruta WHERE rutaId = :rutaId")
    suspend fun eliminarPorRuta(rutaId: Long)

    @Query("SELECT * FROM punto_ruta WHERE rutaId = :rutaId ORDER BY id ASC")
    fun obtenerPorRuta(rutaId: Long): Flow<List<PuntoRuta>>

    @Query("DELETE FROM punto_ruta")
    suspend fun eliminarTodos()
}
