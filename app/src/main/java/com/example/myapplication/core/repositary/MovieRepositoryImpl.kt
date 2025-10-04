package com.example.myapplication.core.repositary

import com.example.myapplication.features.movie_details.model.MovieDetail
import com.example.myapplication.core.api.MovieApiService
import com.example.myapplication.features.dashboard.model.TrendingMoviesResponse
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

