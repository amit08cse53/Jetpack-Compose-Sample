package com.example.myapplication.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.myapplication.features.dashboard.ui.DashboardScreen
import com.example.myapplication.features.galary.ui.MainBoardScreen
import com.example.myapplication.features.movie_details.ui.MovieDetailScreen
import com.example.myapplication.features.splash.ui.SplashScreen

@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = "splash") {
        composable("splash") {
            SplashScreen(navController = navController)
        }
        composable("mainboard") {
            MainBoardScreen(navController = navController,
                onMovieClick = { movieId ->
                    navController.navigate("detail/$movieId")
                }
            )
        }
        composable("dashboard") {
            DashboardScreen(navController = navController
//                onMovieClick = { movieId ->
//                    navController.navigate("detail/$movieId")
//                }
            )
        }
        composable("detail/{movieId}") { backStackEntry ->
            val movieId = backStackEntry.arguments?.getString("movieId")
            if (movieId != null) {
                MovieDetailScreen(
                    movieId = movieId,
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}
