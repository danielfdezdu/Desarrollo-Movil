package com.example.navegacion.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.navegacion.ui.screens.ListasMVVMScreen
import com.example.navegacion.ui.screens.LoginScreen
import com.example.navegacion.ui.screens.PeliculaScreen
import com.example.navegacion.ui.state.PeliculasViewModel

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppPantallas.FirstScreen.route
    ) {
        composable(AppPantallas.FirstScreen.route) {
            LoginScreen(navController = navController)
        }
        composable(AppPantallas.SecondScreen.route) {
            ListasMVVMScreen(navController = navController)
        }
        composable(
            route = AppPantallas.ThirdScreen.route + "/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->
            val entry_pantallaOrixe = remember(backStackEntry) {
                navController.getBackStackEntry(AppPantallas.SecondScreen.route)
            }

            val vm_listaPeliculas: PeliculasViewModel = viewModel(
                viewModelStoreOwner = entry_pantallaOrixe,
                factory = PeliculasViewModel.Factory
            )

            PeliculaScreen(
                name = backStackEntry.arguments?.getInt("id") ?: 0,
                viewModel = vm_listaPeliculas,
                navController = navController
            )
        }
    }
}
