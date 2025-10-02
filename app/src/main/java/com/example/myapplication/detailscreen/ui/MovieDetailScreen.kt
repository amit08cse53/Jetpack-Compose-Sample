package com.example.myapplication.detailscreen.ui


import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.example.myapplication.detailscreen.model.MovieDetail
import com.example.myapplication.detailscreen.viewmodel.MovieDetailController
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import com.example.myapplication.dashboard.ui.DashboardScreen
import com.example.myapplication.ui.theme.MyApplicationTheme

//import com.example.myapplication.dashboard.controller.MovieDetailController
//import com.example.myapplication.dashboard.model.MovieDetail


//class MovieDetailScreen : ComponentActivity() {
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
//        setContent {
//            MyApplicationTheme {
//                MovieDetailScreen()
//            }
//        }
//    }
//}


class MovieDetailScreen : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val movieId = intent.getStringExtra("movie_id") ?: ""
        setContent {
            MyApplicationTheme {
                MovieDetailScreen(
                    movieId = movieId,
                    onBack = { finish() }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MovieDetailScreen(movieId: String, onBack: () -> Unit) {
    val context = LocalContext.current
    val controller = remember { MovieDetailController(context) }
    var movieDetail by remember { mutableStateOf<MovieDetail?>(null) }
    var isLoading by remember { mutableStateOf(true) }

    LaunchedEffect(movieId) {
        Log.d("MovieDetailScreen", "Fetching details for $movieId")
        movieDetail = controller.getMovieDetail(movieId)
        isLoading = false
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(movieDetail?.title ?: "Movie Detail") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { innerPadding ->
        if (isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            movieDetail?.let { detail ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .padding(16.dp)
                ) {
                    detail.backdrop_path?.let {
                        Image(
                            painter = rememberAsyncImagePainter("https://image.tmdb.org/t/p/w500/$it"),
                            contentDescription = detail.title,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp),
                            contentScale = ContentScale.Crop
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                    }
                    Text(text = detail.title ?: "No Title", style = MaterialTheme.typography.headlineMedium)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = "Release: ${detail.release_date ?: "N/A"}")
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = "Rating: ${detail.vote_average ?: "N/A"}")
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(text = detail.overview ?: "No overview available.")
                }
            } ?: Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                Text("Failed to load movie details.")
            }
        }
    }
}