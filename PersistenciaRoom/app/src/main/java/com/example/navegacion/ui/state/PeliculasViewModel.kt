package com.example.navegacion.ui.state

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.navegacion.PeliculaApplication
import com.example.navegacion.bbdd.Pelicula
import com.example.navegacion.bbdd.peliculaRepositorio
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PeliculasViewModel(
    private val peliculaRepo: peliculaRepositorio
) : ViewModel() {

    val uiState: StateFlow<PeliculasUiState> = peliculaRepo.getAllPeliculas()
        .map { PeliculasUiState(peliculas = it) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = PeliculasUiState()
        )

    fun cambiarFavorito(pelicula: Pelicula) {
        viewModelScope.launch {
            peliculaRepo.cambiarFavorito(pelicula.copy(esFavorito = !pelicula.esFavorito))
        }
    }

    fun eliminarPelicula(pelicula: Pelicula) {
        viewModelScope.launch {
            peliculaRepo.eliminarPelicula(pelicula)
        }
    }

    fun engadirPelicula(pelicula: Pelicula) {
        viewModelScope.launch {
            peliculaRepo.engadirPelicula(pelicula)
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as PeliculaApplication)
                val repository = application.peliculaContainer.providePeliculasRepository()
                PeliculasViewModel(peliculaRepo = repository)
            }
        }
    }
}
