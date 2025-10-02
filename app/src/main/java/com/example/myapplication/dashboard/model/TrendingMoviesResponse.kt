package com.example.myapplication.dashboard.model

data class TrendingMoviesResponse(
    val results: List<TrendingMovie>
)

data class TrendingMovie(
    val id: Int,
    val title: String?,
    val name: String?,
    val overview: String,
    val poster_path: String?,
    val backdrop_path: String?
)
