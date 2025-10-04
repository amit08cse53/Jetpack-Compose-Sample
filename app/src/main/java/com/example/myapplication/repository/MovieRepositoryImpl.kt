package com.example.myapplication.repository

import com.example.myapplication.detailscreen.model.MovieDetail
import com.example.myapplication.network.MovieApiService
import com.example.myapplication.network.TrendingMoviesResponse
import javax.inject.Inject

class MovieRepositoryImpl @Inject constructor(
    private val api: MovieApiService,
    private val authToken: String
) : MovieRepository {
    override suspend fun getTrendingMovies(): TrendingMoviesResponse? {
        val response = api.getTrendingMovies(authorization = authToken)
        return if (response.isSuccessful) response.body() else null
    }

    override suspend fun getMovieDetail(movieId: String): MovieDetail? {
        val response = api.getMovieDetail(movieId = movieId, authorization = authToken)
        return if (response.isSuccessful) response.body() else null
    }
}

