package com.example.myapplication.core.repository

import com.example.myapplication.core.api.MovieApiService
import com.example.myapplication.core.repositary.MovieRepository
import com.example.myapplication.features.dashboard.model.TrendingMoviesResponse
import com.example.myapplication.features.movie_details.model.MovieDetail
import javax.inject.Inject

class MovieRepositoryImpl @Inject constructor(
    private val movieApiService: MovieApiService,
    private val authToken: String
) : MovieRepository {

    override suspend fun getTrendingMovies(): TrendingMoviesResponse? {
        return try {
            val response = movieApiService.getTrendingMovies(authorization = authToken)
            if (response.isSuccessful) {
                response.body()
            } else {
                null
            }
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun getMovieDetail(movieId: String): MovieDetail? {
        return try {
            val response = movieApiService.getMovieDetail(movieId, authorization = authToken)
            if (response.isSuccessful) {
                response.body()
            } else {
                null
            }
        } catch (e: Exception) {
            null
        }
    }
}


