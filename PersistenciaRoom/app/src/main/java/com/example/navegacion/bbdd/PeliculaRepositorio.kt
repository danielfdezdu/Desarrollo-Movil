package com.example.navegacion.bbdd

import kotlinx.coroutines.flow.Flow

interface peliculaRepositorio {

    fun getAllPeliculas(): Flow<List<Pelicula>>
    fun getPeliculasById(id: Int): Flow<Pelicula>
    suspend fun engadirPelicula(pelicula: Pelicula)
    suspend fun cambiarFavorito(pelicula: Pelicula)
    suspend fun eliminarPelicula(pelicula: Pelicula)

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
