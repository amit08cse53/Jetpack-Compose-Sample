package com.example.myapplication.core.api

import com.example.myapplication.features.movie_details.model.MovieDetail
import com.example.myapplication.features.dashboard.model.TrendingMoviesResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Path
import retrofit2.http.Query

interface MovieApiService {
    @GET("trending/all/day")
    suspend fun getTrendingMovies(
        @Header("accept") accept: String = "application/json",
        @Header("Authorization") authorization: String,
        @Query("language") language: String = "en-US"
    ): Response<TrendingMoviesResponse>

    @GET("movie/{movieId}")
    suspend fun getMovieDetail(
        @Path("movieId") movieId: String,
        @Header("accept") accept: String = "application/json",
        @Header("Authorization") authorization: String,
        @Query("language") language: String = "en-US"
    ): Response<MovieDetail>

    @GET("tv/changes")
    suspend fun getTrendingTv(
        @Header("accept") accept: String = "application/json",
        @Header("Authorization") authorization: String,
        @Query("language") language: String = "en-US"
    ): Response<MovieDetail>
}

