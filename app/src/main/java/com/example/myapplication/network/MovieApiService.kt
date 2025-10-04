package com.example.myapplication.network

import com.example.myapplication.detailscreen.model.MovieDetail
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
}

