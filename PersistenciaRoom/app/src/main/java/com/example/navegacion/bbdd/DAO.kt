package com.example.navegacion.bbdd

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface PeliculaDao {

    @Insert
    suspend fun engadirPelicula(pelicula: Pelicula)

    @Update
    suspend fun cambiarFavorito(pelicula: Pelicula)

    @Delete
    suspend fun eliminarPelicula(pelicula: Pelicula)

    @Query("SELECT * FROM peliculas")
    fun getAllPeliculas(): Flow<List<Pelicula>>

    @Query("SELECT * FROM peliculas WHERE id = :id")
    fun getPeliculasById(id: Int): Flow<Pelicula>
}
