package com.example.myapplication.network

import com.example.myapplication.dashboard.model.TrendingMovie

data class TrendingMoviesResponse(
    val results: List<TrendingMovie>
)

