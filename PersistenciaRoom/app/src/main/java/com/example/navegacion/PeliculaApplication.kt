package com.example.navegacion

import android.app.Application
import com.example.navegacion.bbdd.PeliculaContainer

class PeliculaApplication : Application() {
    lateinit var peliculaContainer: PeliculaContainer
    override fun onCreate() {
        super.onCreate()
        peliculaContainer = PeliculaContainer(this)
    }
}