package com.example.navegacion.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.OndemandVideo
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.navegacion.navigation.AppPantallas
import com.example.navegacion.ui.state.PeliculasViewModel

@Composable
fun PeliculaScreen(
    navController: NavController,
    modifier: Modifier = Modifier,
    name: Int = 0,
    viewModel: PeliculasViewModel
) {
    val state by viewModel.uiState.collectAsState()
    val pelicula = state.peliculas.find { it.id == name }

    Scaffold(
        modifier = modifier,
        topBar = { pintaTopBarPelicula(navController = navController) },
        bottomBar = {
            pintaBottomBarPelicula(
                isFavorite = pelicula?.esFavorito == true,
                onFavoriteToggle = {
                    pelicula?.let { viewModel.cambiarFavorito(it) }
                },
                onDelete = {
                    pelicula?.let {
                        viewModel.eliminarPelicula(it)
                        navController.popBackStack()
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(Color(0xFF0D0E12)),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 12.dp, vertical = 8.dp)
                    .clip(RoundedCornerShape(30.dp))
                    .background(Color(0xFF222126))
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(180.dp)
                        .clip(RoundedCornerShape(30.dp))
                        .background(Color(0xFFB9C3EC)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.OndemandVideo,
                        contentDescription = "Pelicula",
                        tint = Color(0xFF333F60),
                        modifier = Modifier.size(70.dp)
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    modifier = Modifier.fillMaxWidth(),
                    text = pelicula?.titulo ?: "Nombre de la Película",
                    color = Color.White,
                    fontSize = 26.sp
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    modifier = Modifier.fillMaxWidth(),
                    text = pelicula?.autor ?: "Autor de la Película",
                    color = Color(0xFF878787),
                    fontSize = 16.sp
                )

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    modifier = Modifier.fillMaxWidth(),
                    text = "Una de las mejores películas de la historia. Disfruta de una experiencia cinematográfica inolvidable con una trama envolvente, excelentes actuaciones y una banda sonora impecable.",
                    color = Color(0xFFCCCCCC),
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Composable
fun pintaTopBarPelicula(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp)
            .padding(vertical = 30.dp)
            .clip(RoundedCornerShape(30.dp))
            .background(Color(0xFF222126))
            .padding(horizontal = 5.dp, vertical = 5.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    color = Color(0xFF878787),
                    text = "Información Película",
                    fontSize = 20.sp,
                )
                Spacer(modifier = Modifier.width(80.dp))
                IconButton(onClick = { navController.navigate(AppPantallas.SecondScreen.route) }) {
                    Icon(
                        imageVector = Icons.Default.ArrowBackIosNew,
                        contentDescription = "Back",
                        tint = Color(0xFF878787)
                    )
                }
            }
        }
    }
}

@Composable
fun pintaBottomBarPelicula(
    isFavorite: Boolean = false,
    onFavoriteToggle: () -> Unit = {},
    onDelete: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp)
            .padding(vertical = 30.dp)
            .clip(RoundedCornerShape(30.dp))
            .background(Color(0xFF222126))
            .padding(horizontal = 20.dp, vertical = 18.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(8.dp)
            ) {
                IconButton(onClick = onDelete) {
                    Icon(
                        tint = Color(0xFF982929),
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Delete"
                    )
                }
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    color = Color(0xFF878787),
                    text = "Eliminar",
                    fontSize = 16.sp,
                )
            }

            Text(
                color = Color(0xFF878787),
                text = "|",
                fontSize = 24.sp,
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(8.dp)
            ) {
                val iconColor = if (isFavorite) Color(0xFFA88C29) else Color(0xFF878787)
                IconButton(onClick = onFavoriteToggle) {
                    Icon(
                        tint = iconColor,
                        imageVector = Icons.Default.Star,
                        contentDescription = "Favorita"
                    )
                }
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    color = Color(0xFF878787),
                    text = "Favorita",
                    fontSize = 16.sp,
                )
            }
        }
    }
}
