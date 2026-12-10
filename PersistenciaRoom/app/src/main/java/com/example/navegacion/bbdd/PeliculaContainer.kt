package com.example.navegacion.bbdd

import android.content.Context

class PeliculaContainer(context: Context) {

    private val peliculasBD = peliculasBBDD.getDatabase(context)
    private val peliculaDao = peliculasBD.peliculaDao()
    private val peliculaRepositorio = PeliculaRepositorioImpl(peliculaDao)

    fun providePeliculasRepository(): peliculaRepositorio {
        return peliculaRepositorio
    }

}
