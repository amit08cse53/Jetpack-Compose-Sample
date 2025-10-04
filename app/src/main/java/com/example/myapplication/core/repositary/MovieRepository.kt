package com.example.myapplication.core.repositary

import com.example.myapplication.features.movie_details.model.MovieDetail
import com.example.myapplication.features.dashboard.model.TrendingMoviesResponse

interface MovieRepository {
    suspend fun getTrendingMovies(): TrendingMoviesResponse?
    suspend fun getMovieDetail(movieId: String): MovieDetail?
}