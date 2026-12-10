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

class PeliculaRepositorioImpl(private val peliculaDao: PeliculaDao) : peliculaRepositorio {

    override fun getAllPeliculas(): Flow<List<Pelicula>> {
        return peliculaDao.getAllPeliculas()
    }

    override fun getPeliculasById(id: Int): Flow<Pelicula> {
        return peliculaDao.getPeliculasById(id)
    }

    override suspend fun engadirPelicula(pelicula: Pelicula) {
        peliculaDao.engadirPelicula(pelicula)
    }

    override suspend fun cambiarFavorito(pelicula: Pelicula) {
        peliculaDao.cambiarFavorito(pelicula)
    }

    override suspend fun eliminarPelicula(pelicula: Pelicula) {
        peliculaDao.eliminarPelicula(pelicula)
    }
}
