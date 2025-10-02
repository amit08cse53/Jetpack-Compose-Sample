package com.example.myapplication.util

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.dashboard.ui.DashboardScreen
import com.example.myapplication.detailscreen.ui.MovieDetailScreen

//@Composable
//fun AppNavGraph() {
//    val navController = rememberNavController()
//    NavHost(navController, startDestination = "dashboard") {
//        composable("dashboard") {
//            DashboardScreen(
//                onMovieClick = { movieId ->
//                    navController.navigate("detail/$movieId")
//                }
//            )
//        }
//        composable("detail/{movieId}") { backStackEntry ->
//            val movieId = backStackEntry.arguments?.getString("movieId")
//            if (movieId != null) {
//                MovieDetailScreen(movieId = movieId, onBack = { navController.popBackStack() })
//            }
//        }
//    }
//}





import com.example.myapplication.splashscreen.ui.SplashScreen

@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = "splash") {
        composable("splash") {
            SplashScreen(navController = navController)
        }
        composable("dashboard") {
            DashboardScreen(
                onMovieClick = { movieId ->
                    navController.navigate("detail/$movieId")
                }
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