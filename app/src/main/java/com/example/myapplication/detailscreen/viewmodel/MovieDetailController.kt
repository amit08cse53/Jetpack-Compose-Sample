package com.example.myapplication.detailscreen.viewmodel

import android.content.Context
import com.example.myapplication.BuildConfig
import com.example.myapplication.detailscreen.model.MovieDetail
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import kotlin.text.get

//class MovieDetailController(private val context: Context) {
//    private val client = OkHttpClient()
//    private val moshi = Moshi.Builder()
//        .add(KotlinJsonAdapterFactory()) // Add this line
//        .build()
//    private val adapter = moshi.adapter(MovieDetail::class.java)
//    private val apiKey = "Bearer eyJhbGciOiJIUzI1NiJ9.eyJhdWQiOiIwNGFmZTY3ZmQ3ZDUwNWZjOGQ1OTI1ZDJhMGFiYmQ1OSIsIm5iZiI6MTQ4MTUzMjk2My4zNDQsInN1YiI6IjU4NGU2NjIxYzNhMzY4MzIxNTAwYWZlZCIsInNjb3BlcyI6WyJhcGlfcmVhZCJdLCJ2ZXJzaW9uIjoxfQ.xoY6rH2IeUYTrf991i75ng5g0lqUBSN532LnBSK4sCQ"
//
////    fun getMovieDetail(movieId: Int): MovieDetail? {
////        val url = "https://api.themoviedb.org/3/movie/$movieId?language=en-US"
////        val request = Request.Builder()
////            .url(url)
////            .get()
////            .addHeader("accept", "application/json")
////            .addHeader("Authorization", apiKey)
////            .build()
////        client.newCall(request).execute().use { response ->
////            if (response.isSuccessful) {
////                response.body?.string()?.let { json ->
////                    return adapter.fromJson(json)
////                }
////            }
////        }
////        return null
////    }
//
//    suspend fun getMovieDetail(movieId: String): MovieDetail? = withContext(Dispatchers.IO) {
//        val url = "https://api.themoviedb.org/3/movie/$movieId?language=en-US"
//        val request = Request.Builder()
//            .url(url)
//            .get()
//            .addHeader("accept", "application/json")
//            .addHeader("Authorization", apiKey)
//            .build()
//        client.newCall(request).execute().use { response ->
//            if (response.isSuccessful) {
//                response.body?.string()?.let { json ->
//                    return@withContext adapter.fromJson(json)
//                }
//            }
//        }
//        return@withContext null
//    }
//
//
//}


import com.example.myapplication.dashboard.api.RetrofitClient
import retrofit2.Response

class MovieDetailController(private val context: Context) {
    val authToken = BuildConfig.TMDB_AUTH_TOKEN
    val apiKey = BuildConfig.TMDB_API_KEY
    private val apiService = RetrofitClient.movieDbApiService
    suspend fun getMovieDetail(movieId: String): MovieDetail? {
        val response: Response<MovieDetail> = apiService.getMovieDetail(
            movieId = movieId,
            authorization = authToken
        )
        return if (response.isSuccessful) response.body() else null
    }
}