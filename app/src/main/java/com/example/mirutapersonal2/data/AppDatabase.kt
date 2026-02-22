package com.example.mirutapersonal2.data

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import android.content.Context
import com.example.mirutapersonal2.dao.PuntoInteresDao
import com.example.mirutapersonal2.dao.PuntoRutaDao
import com.example.mirutapersonal2.dao.RutaDao
import com.example.mirutapersonal2.dao.WaypointDao
import com.example.mirutapersonal2.model.PuntoInteres
import com.example.mirutapersonal2.model.Ruta
import com.example.mirutapersonal2.model.PuntoRuta
import com.example.mirutapersonal2.model.Waypoint

@Database(
    entities = [PuntoInteres::class, Ruta::class, PuntoRuta::class, Waypoint::class],
    version = 3,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun puntoInteresDao(): PuntoInteresDao
    abstract fun rutaDao(): RutaDao
    abstract fun puntoRutaDao(): PuntoRutaDao
    abstract fun waypointDao(): WaypointDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null
        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "ruta_personal_db"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}