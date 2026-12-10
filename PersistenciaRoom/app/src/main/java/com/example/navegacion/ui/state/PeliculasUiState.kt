package com.example.navegacion.ui.state

import com.example.navegacion.bbdd.Pelicula

data class PeliculasUiState(
    val peliculas: List<Pelicula> = emptyList()
)
