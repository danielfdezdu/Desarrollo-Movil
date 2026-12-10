package com.example.navegacion.bbdd

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Pelicula::class], version = 1, exportSchema =
    false)
abstract class peliculasBBDD : RoomDatabase() {
    abstract fun peliculaDao(): PeliculaDao
    companion object {
        @Volatile
        private var INSTANCE: peliculasBBDD? = null
        fun getDatabase(context: Context): peliculasBBDD {
            return INSTANCE ?: synchronized(this) {

                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    peliculasBBDD::class.java,
                    "BaseDatos_Tarefas"
                ).build().also {
                    INSTANCE = it
                }
                instance
            }
        }
    }
}