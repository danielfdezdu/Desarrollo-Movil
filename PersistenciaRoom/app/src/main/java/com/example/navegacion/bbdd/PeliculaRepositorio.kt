package com.example.navegacion.bbdd

import kotlinx.coroutines.flow.Flow

interface peliculaRepositorio {

    fun getAllPeliculas(): Flow<List<Pelicula>>
    fun getPeliculasById(id: Int): Flow<Pelicula>
    suspend fun engadirPelicula(pelicula: Pelicula)
    suspend fun cambiarFavorito(pelicula: Pelicula)
    suspend fun eliminarPelicula(pelicula: Pelicula)

}
