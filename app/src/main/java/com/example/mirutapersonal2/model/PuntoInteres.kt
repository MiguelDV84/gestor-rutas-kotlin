package com.example.mirutapersonal2.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Embedded

@Entity(tableName = "punto_interes")
data class PuntoInteres(
    @PrimaryKey val id: Long = System.currentTimeMillis(),
    val nombre: String,
    @Embedded val ubicacion: Ubicacion,
    val direccion: String
)