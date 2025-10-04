package com.example.myapplication.repository

import com.example.myapplication.detailscreen.model.MovieDetail
import com.example.myapplication.network.TrendingMoviesResponse

interface MovieRepository {
    suspend fun getTrendingMovies(): TrendingMoviesResponse?
    suspend fun getMovieDetail(movieId: String): MovieDetail?
}

