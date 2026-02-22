package com.example.mirutapersonal2.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.mirutapersonal2.model.Ruta
import kotlinx.coroutines.flow.Flow

@Dao
interface RutaDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(ruta: Ruta)

    @Update
    suspend fun actualizar(ruta: Ruta)

    @Query("DELETE FROM ruta WHERE id = :rutaId")
    suspend fun eliminarPorId(rutaId: Long)

    @Query("DELETE FROM ruta")
    suspend fun eliminarTodas()

    @Query("SELECT * FROM ruta ORDER BY id DESC")
    fun obtenerTodas(): Flow<List<Ruta>>
}
