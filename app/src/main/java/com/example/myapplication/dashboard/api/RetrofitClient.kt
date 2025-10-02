package com.example.myapplication.dashboard.api

import android.util.Log
import okhttp3.Interceptor
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.Response
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.io.IOException
import java.util.concurrent.TimeUnit

object RetrofitClient {
    
    private const val BASE_URL = "https://api.themoviedb.org/3/"
    private const val TAG = "RetrofitClient"
    private const val API_KEY = "04afe67fd7d505fc8d5925d2a0abbd59"
    private const val API_READ_ACCESS_TOKEN = "eyJhbGciOiJIUzI1NiJ9.eyJhdWQiOiIwNGFmZTY3ZmQ3ZDUwNWZjOGQ1OTI1ZDJhMGFiYmQ1OSIsIm5iZiI6MTQ4MTUzMjk2My4zNDQsInN1YiI6IjU4NGU2NjIxYzNhMzY4MzIxNTAwYWZlZCIsInNjb3BlcyI6WyJhcGlfcmVhZCJdLCJ2ZXJzaW9uIjoxfQ.xoY6rH2IeUYTrf991i75ng5g0lqUBSN532LnBSK4sCQ"

    // Interceptor to add empty JSON body for POST requests without body
    private val emptyBodyInterceptor = Interceptor { chain ->
        val request = chain.request()
        
        if (request.method == "POST" && request.body == null) {
            val emptyJsonBody = "{}".toRequestBody("application/json".toMediaType())
            val newRequest = request.newBuilder()
                .post(emptyJsonBody)
                .build()
            chain.proceed(newRequest)
        } else {
            chain.proceed(request)
        }
    }
    
    // Custom interceptor for detailed logging
    private val customLoggingInterceptor = Interceptor { chain ->
        val request = chain.request()
        
        // Log request
        Log.d(TAG, "🚀 ========== REQUEST ==========")
        Log.d(TAG, "🌐 URL: ${request.url}")
        Log.d(TAG, "📝 Method: ${request.method}")
        Log.d(TAG, "📋 Headers:")
        request.headers.forEach { (name, value) ->
            Log.d(TAG, "   - $name: $value")
        }
        
        // Log request body if present
        val requestBody = request.body
        if (requestBody != null) {
            Log.d(TAG, "📦 Request Body: [Body present - ${requestBody.contentType()}]")
        } else {
            Log.d(TAG, "📦 Request Body: null (POST with no body)")
        }
        Log.d(TAG, "🚀 =============================")
        
        val response: Response
        try {
            response = chain.proceed(request)
        } catch (e: IOException) {
            Log.e(TAG, "❌ ========== REQUEST ERROR ==========")
            Log.e(TAG, "💥 Network Error: ${e.message}")
            Log.e(TAG, "❌ =================================")
            throw e
        }
        
        // Log response
        Log.d(TAG, "📡 ========== RESPONSE ==========")
        Log.d(TAG, "📊 Code: ${response.code}")
        Log.d(TAG, "📊 Message: ${response.message}")
        Log.d(TAG, "📋 Headers:")
        response.headers.forEach { (name, value) ->
            Log.d(TAG, "   - $name: $value")
        }
        
        // Log response body
        val responseBody = response.body
        if (responseBody != null) {
            val responseBodyString = responseBody.string()
            Log.d(TAG, "📦 Response Body:")
            Log.d(TAG, responseBodyString)
            
            // Create new response with the same body for further processing
            val newResponse = response.newBuilder()
                .body(okhttp3.ResponseBody.create(responseBody.contentType(), responseBodyString))
                .build()
            
            Log.d(TAG, "📡 =============================")
            newResponse
        } else {
            Log.d(TAG, "📦 Response Body: null")
            Log.d(TAG, "📡 =============================")
            response
        }
    }
    
    // Standard logging interceptor for additional details
    private val httpLoggingInterceptor = HttpLoggingInterceptor { message ->
        Log.d(TAG, "🔍 HTTP: $message")
    }.apply {
        level = HttpLoggingInterceptor.Level.BODY
    }
    
    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(emptyBodyInterceptor)
        .addInterceptor(customLoggingInterceptor)
        .addInterceptor(httpLoggingInterceptor)
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .build()
    
    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
    
    val movieDbApiService: MovieDbApiService = retrofit.create(MovieDbApiService::class.java)
}
