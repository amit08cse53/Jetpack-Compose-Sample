package com.example.myapplication.features.galary.ui

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.features.dashboard.ui.DashboardItem
import com.example.myapplication.features.dashboard.ui.DashboardListItem
import com.example.myapplication.features.dashboard.viewmodel.DashboardViewModel
import com.example.myapplication.navigation.AppNavGraph
import com.example.myapplication.ui.theme.MyApplicationTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainBoardActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                val navController = rememberNavController()
                AppNavGraph(navController = navController)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun MainBoardScreen(navController: NavHostController, onMovieClick: (String) -> Unit = {}) {
    val tabs = listOf("Movies", "Profile", "Settings")
    val pagerState = rememberPagerState(pageCount = { tabs.size })
    val coroutineScope = rememberCoroutineScope()

    val context = LocalContext.current // Get context for showing Toast

    // This function will be called when a movie is clicked
    val onMovieClick: (String) -> Unit = { movieId ->
        Toast.makeText(context, "Clicked on $movieId", Toast.LENGTH_SHORT).show()
        // Here you would navigate to a movie detail screen, e.g.:
        // navController.navigate("movie_details/$movieId")
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Dashboard") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            TabRow(selectedTabIndex = pagerState.currentPage) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = pagerState.currentPage == index,
                        onClick = {
                            coroutineScope.launch {
                                pagerState.animateScrollToPage(index)
                            }
                        },
                        text = { Text(text = title) }
                    )
                }
            }
            HorizontalPager(
                state = pagerState,
                modifier = Modifier.fillMaxSize()
            ) {
                when (it) {
//                    0 -> MoviesTabContent(onMovieClick = onMovieClick)
                    // Use your new DashboardScreen for the first tab
                    0 -> DashboardScreen(navController = navController,onMovieClick = onMovieClick)
                    1 -> ProfileTabContent()
                    2 -> SettingsTabContent()
                }
            }
        }
    }
}

//@Composable
//fun DashboardScreen(onMovieClick: (String) -> Unit) {
//    // This is the UI content, for example, a list of movies.
//    LazyColumn(
//        modifier = Modifier.fillMaxSize(),
//        contentPadding = PaddingValues(16.dp),
//        verticalArrangement = Arrangement.spacedBy(8.dp)
//    ) {
//        items(15) { index ->
//            val movieId = "movie_$index"
//            Card(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .clickable { onMovieClick(movieId) },
//                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
//            ) {
//                Text(
//                    text = "Movie Title ${index + 1}",
//                    modifier = Modifier.padding(16.dp),
//                    style = MaterialTheme.typography.bodyLarge
//                )
//            }
//        }
//    }
//}



@Composable
fun DashboardScreen(navController: NavHostController, onMovieClick: (String) -> Unit = {}) {
    val viewModel: DashboardViewModel = hiltViewModel()
    val trendingMovies by viewModel.trendingMovies.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.fetchTrendingMovies()
    }

    // Once loading is complete, map the data to DashboardItems
    val dashboardItems = trendingMovies?.results?.map {
        DashboardItem(
            title = it.title ?: it.name ?: "Unknown Title",
            subtitle = it.overview,
            id = it.id.toString(),
            imageUrl = "https://image.tmdb.org/t/p/w500/${it.backdrop_path}"
        )
    } ?: emptyList() // Use emptyList() if trendingMovies is null

    // Use a Box to conditionally display either the loader or the content.
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center // Center the content of the Box (the loader)
    ) {
        if (isLoading) {
            // Show a loading indicator while data is being fetched
            CircularProgressIndicator()
        } else {

            // Show the list of movies
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                // Add some padding at the top and bottom of the list
                contentPadding = PaddingValues(vertical = 16.dp)
            ) {
                items(dashboardItems) { item ->
                    DashboardListItem(item = item, onClick = {
                        // The onMovieClick lambda from the parent is not used here,
                        // navigation happens directly.
                        navController.navigate("detail/${item.id}")
                    })
                }
            }
        }
    }
}



@Composable
fun MoviesTabContent(onMovieClick: (String) -> Unit) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("Movie Screen", style = MaterialTheme.typography.headlineMedium)
    }
}

@Composable
fun ProfileTabContent() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("Profile Screen", style = MaterialTheme.typography.headlineMedium)
    }
}

@Composable
fun SettingsTabContent() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("Settings Screen", style = MaterialTheme.typography.headlineMedium)
    }
}

//@Preview(showBackground = true)
//@Composable
//fun MainBoardScreenPreview() {
//    MyApplicationTheme {
//        MainBoardScreen()
//    }
//}
