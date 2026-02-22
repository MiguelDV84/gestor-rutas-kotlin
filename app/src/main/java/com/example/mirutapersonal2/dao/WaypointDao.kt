package com.example.mirutapersonal2.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.mirutapersonal2.model.Waypoint
import kotlinx.coroutines.flow.Flow

@Dao
interface WaypointDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(waypoint: Waypoint)

    @Query("SELECT * FROM waypoint WHERE rutaId = :rutaId ORDER BY id ASC")
    fun obtenerPorRuta(rutaId: Long): Flow<List<Waypoint>>

    @Query("DELETE FROM waypoint WHERE rutaId = :rutaId")
    suspend fun eliminarPorRuta(rutaId: Long)

    @Query("DELETE FROM waypoint")
    suspend fun eliminarTodos()
}
