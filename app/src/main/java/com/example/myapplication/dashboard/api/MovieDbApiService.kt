package com.example.myapplication.dashboard.api

import com.example.myapplication.dashboard.model.AuthApprovalResponse
import com.example.myapplication.dashboard.model.AuthTokenResponse
import com.example.myapplication.dashboard.model.ListsResponse
import com.example.myapplication.dashboard.model.LoginValidationRequest
import com.example.myapplication.dashboard.model.LoginValidationResponse
import com.example.myapplication.dashboard.model.NewAuthTokenResponse
import com.example.myapplication.dashboard.model.SessionResponse
import com.example.myapplication.dashboard.model.TrendingMoviesResponse
import com.example.myapplication.detailscreen.model.MovieDetail
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface MovieDbApiService {
    
//    @POST("auth/request_token")
//    suspend fun requestAuthToken(
//        @Header("accept") accept: String = "application/json",
//        @Header("content-type") contentType: String = "application/json",
//        @Header("Authorization") authorization: String
//    ): Response<AuthTokenResponse>
//
//    @GET("authentication/token/new")
//    suspend fun getNewAuthToken(
//        @Header("accept") accept: String = "application/json",
//        @Header("Authorization") authorization: String
//    ): Response<NewAuthTokenResponse>
//
//    @GET("authentication/{request_token}/allow")
//    suspend fun approveAuthentication(
//        @Header("accept") accept: String = "application/json",
//        @retrofit2.http.Path("request_token") requestToken: String
//    ): Response<AuthApprovalResponse>
//
//    @POST("authentication/token/validate_with_login")
//    suspend fun validateLogin(
//        @Header("accept") accept: String = "application/json",
//        @Header("content-type") contentType: String = "application/json",
//        @Header("Authorization") authorization: String,
//        @Body body: LoginValidationRequest
//    ): Response<LoginValidationResponse>
//
//    @POST("authentication/session/new")
//    suspend fun createSession(
//        @Header("accept") accept: String = "application/json",
//        @Header("content-type") contentType: String = "application/json",
//        @Header("Authorization") authorization: String,
//        @Body body: SessionRequest
//    ): Response<SessionResponse>
//
//    @GET("account/6458270/lists")
//    suspend fun getAccountLists(
//        @Header("accept") accept: String = "application/json",
//        @Header("Authorization") authorization: String,
//        @Query("page") page: Int = 1
//    ): Response<ListsResponse>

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

data class SessionRequest(
    val request_token: String
)
