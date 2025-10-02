package com.example.myapplication.dashboard.controller

import android.content.Context
import android.util.Log
import com.example.myapplication.dashboard.api.RetrofitClient
import com.example.myapplication.dashboard.api.SessionRequest
import com.example.myapplication.dashboard.model.ListItem
import com.example.myapplication.dashboard.model.LoginValidationRequest
import com.example.myapplication.dashboard.model.TrendingMovie
import com.example.myapplication.dashboard.storage.TokenStorage
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import com.example.myapplication.BuildConfig

class DashboardController(private val context: Context) {
    
    private val tag = "DashboardController"
    private val apiService = RetrofitClient.movieDbApiService
    private val tokenStorage = TokenStorage(context)
    val authToken = BuildConfig.TMDB_AUTH_TOKEN
    val apiKey = BuildConfig.TMDB_API_KEY
//    private val authToken = "Bearer eyJhbGciOiJIUzI1NiJ9.eyJhdWQiOiIwNGFmZTY3ZmQ3ZDUwNWZjOGQ1OTI1ZDJhMGFiYmQ1OSIsIm5iZiI6MTQ4MTUzMjk2My4zNDQsInN1YiI6IjU4NGU2NjIxYzNhMzY4MzIxNTAwYWZlZCIsInNjb3BlcyI6WyJhcGlfcmVhZCJdLCJ2ZXJzaW9uIjoxfQ.xoY6rH2IeUYTrf991i75ng5g0lqUBSN532LnBSK4sCQ"
    
//    suspend fun requestAuthToken(): String? {
//        return withContext(Dispatchers.IO) {
//            try {
//                Log.d(tag, "🚀 Starting auth token request...")
//
//                val response = apiService.requestAuthToken(
//                    authorization = authToken
//                )
//
//                if (response.isSuccessful) {
//                    val authTokenResponse = response.body()
//                    if (authTokenResponse != null) {
//                        Log.i(tag, "✅ Auth token request successful!")
//                        Log.i(tag, "🔑 Success: ${authTokenResponse.success}")
//                        Log.i(tag, "⏰ Expires at: ${authTokenResponse.expiresAt}")
//                        Log.i(tag, "🎫 Request token: ${authTokenResponse.requestToken}")
//
//                        // Save token to SharedPreferences
//                        tokenStorage.saveAuthToken(
//                            token = authTokenResponse.requestToken,
//                            expiresAt = authTokenResponse.expiresAt,
//                            success = authTokenResponse.success
//                        )
//
//                        logAuthToken(authTokenResponse.requestToken)
//                        authTokenResponse.requestToken
//                    } else {
//                        Log.e(tag, "❌ Response body is null")
//                        null
//                    }
//                } else {
//                    Log.e(tag, "❌ Auth token request failed with code: ${response.code()}")
//                    Log.e(tag, "Error response: ${response.errorBody()?.string()}")
//                    null
//                }
//
//            } catch (e: Exception) {
//                Log.e(tag, "❌ Error during auth token request", e)
//                null
//            }
//        }
//    }
    
    fun logAuthToken(token: String?) {
        if (token != null) {
            Log.i(tag, "🎯 AUTH TOKEN RECEIVED:")
            Log.i(tag, "═══════════════════════════════════════")
            Log.i(tag, "Token: $token")
            Log.i(tag, "═══════════════════════════════════════")
        } else {
            Log.w(tag, "⚠️ No auth token received")
        }
    }
    
//    fun getStoredToken(): String? {
//        val token = tokenStorage.getAuthToken()
//        if (token != null) {
//            Log.i(tag, "🔍 Retrieved stored token: $token")
//        } else {
//            Log.w(tag, "⚠️ No stored token found")
//        }
//        return token
//    }
//
//    fun getStoredTokenInfo(): TokenStorage.TokenInfo {
//        val tokenInfo = tokenStorage.getTokenInfo()
//        Log.i(tag, "🔍 Stored token info:")
//        Log.i(tag, "   - Token: ${tokenInfo.token}")
//        Log.i(tag, "   - Expires at: ${tokenInfo.expiresAt}")
//        Log.i(tag, "   - Success: ${tokenInfo.success}")
//        return tokenInfo
//    }
//
//    fun hasValidStoredToken(): Boolean {
//        val hasValid = tokenStorage.hasValidToken()
//        Log.i(tag, "🔍 Has valid stored token: $hasValid")
//        return hasValid
//    }
//
//    fun clearStoredToken() {
//        tokenStorage.clearAuthToken()
//        Log.i(tag, "🗑️ Stored token cleared")
//    }
//
//    fun getTokenExpiry(): String? {
//        val expiry = tokenStorage.getTokenExpiresAt()
//        if (expiry != null) {
//            Log.i(tag, "⏰ Token expires at: $expiry")
//        } else {
//            Log.w(tag, "⚠️ No token expiry found")
//        }
//        return expiry
//    }
//
//    suspend fun getNewAuthToken(): String? {
//        return withContext(Dispatchers.IO) {
//            try {
//                Log.d(tag, "🚀 Starting new auth token request...")
//
//                val response = apiService.getNewAuthToken(
//                    authorization = authToken
//                )
//
//                if (response.isSuccessful) {
//                    val newAuthTokenResponse = response.body()
//                    if (newAuthTokenResponse != null) {
//                        Log.i(tag, "✅ New auth token request successful!")
//                        Log.i(tag, "🔑 Success: ${newAuthTokenResponse.success}")
//                        Log.i(tag, "⏰ Expires at: ${newAuthTokenResponse.expiresAt}")
//                        Log.i(tag, "🎫 Request token: ${newAuthTokenResponse.requestToken}")
//
//                        // Save new token to SharedPreferences
//                        tokenStorage.saveAuthToken(
//                            token = newAuthTokenResponse.requestToken,
//                            expiresAt = newAuthTokenResponse.expiresAt,
//                            success = newAuthTokenResponse.success
//                        )
//
//                        logAuthToken(newAuthTokenResponse.requestToken)
//                        newAuthTokenResponse.requestToken
//                    } else {
//                        Log.e(tag, "❌ Response body is null")
//                        null
//                    }
//                } else {
//                    Log.e(tag, "❌ New auth token request failed with code: ${response.code()}")
//                    Log.e(tag, "Error response: ${response.errorBody()?.string()}")
//                    null
//                }
//
//            } catch (e: Exception) {
//                Log.e(tag, "❌ Error during new auth token request", e)
//                null
//            }
//        }
//    }
//
//    suspend fun approveAuthentication(): Boolean {
//        return withContext(Dispatchers.IO) {
//            try {
//                Log.d(tag, "🚀 Starting authentication approval request (no auth header)...")
//
//                // Get the stored auth token
//                val authToken = tokenStorage.getAuthToken()
//                if (authToken == null) {
//                    Log.e(tag, "❌ No auth token found, cannot approve authentication")
//                    return@withContext false
//                }
//
//                Log.d(tag, "🔑 Using request token: $authToken")
//
//                val response = apiService.approveAuthentication(
//                    requestToken = authToken
//                )
//
//                if (response.isSuccessful) {
//                    val approvalResponse = response.body()
//                    if (approvalResponse != null) {
//                        Log.i(tag, "✅ Authentication approval request successful!")
//                        Log.i(tag, "🔑 Success: ${approvalResponse.success}")
//                        if (approvalResponse.redirectTo != null) {
//                            Log.i(tag, "🔗 Redirect to: ${approvalResponse.redirectTo}")
//                        }
//
//                        Log.i(tag, "🎯 AUTHENTICATION APPROVED:")
//                        Log.i(tag, "═══════════════════════════════════════")
//                        Log.i(tag, "Success: ${approvalResponse.success}")
//                        Log.i(tag, "═══════════════════════════════════════")
//
//                        approvalResponse.success
//                    } else {
//                        Log.e(tag, "❌ Response body is null")
//                        false
//                    }
//                } else {
//                    Log.e(tag, "❌ Authentication approval request failed with code: ${response.code()}")
//                    Log.e(tag, "Error response: ${response.errorBody()?.string()}")
//                    false
//                }
//
//            } catch (e: Exception) {
//                Log.e(tag, "❌ Error during authentication approval request", e)
//                false
//            }
//        }
//    }
//
//    suspend fun validateLoginWithCredentials(): String? {
//        return withContext(Dispatchers.IO) {
//            try {
//                Log.d(tag, "🚀 Starting login validation with credentials...")
//
//                // Get the stored auth token
//                val authToken = tokenStorage.getAuthToken()
//                if (authToken == null) {
//                    Log.e(tag, "❌ No auth token found, cannot validate login")
//                    return@withContext null
//                }
//
//                // Create login validation request
//                val loginRequest = LoginValidationRequest(
//                    username = "amit08cse53",
//                    password = "@1102832",
//                    requestToken = authToken
//                )
//
//                Log.d(tag, "🔑 Username: ${loginRequest.username}")
//                Log.d(tag, "🔑 Request Token: ${loginRequest.requestToken}")
//
//                val response = apiService.validateLogin(
//                    authorization = this@DashboardController.authToken,
//                    body = loginRequest
//                )
//
//                if (response.isSuccessful) {
//                    val loginResponse = response.body()
//                    if (loginResponse != null) {
//                        Log.i(tag, "✅ Login validation request successful!")
//                        Log.i(tag, "🔑 Success: ${loginResponse.success}")
//                        Log.i(tag, "⏰ Expires at: ${loginResponse.expiresAt}")
//                        Log.i(tag, "🎫 Request token: ${loginResponse.requestToken}")
//
//                        // Update the stored token with the validated token
//                        tokenStorage.saveAuthToken(
//                            token = loginResponse.requestToken,
//                            expiresAt = loginResponse.expiresAt,
//                            success = loginResponse.success
//                        )
//
//                        Log.i(tag, "🎯 LOGIN VALIDATED:")
//                        Log.i(tag, "═══════════════════════════════════════")
//                        Log.i(tag, "Success: ${loginResponse.success}")
//                        Log.i(tag, "Token: ${loginResponse.requestToken}")
//                        Log.i(tag, "═══════════════════════════════════════")
//
//                        loginResponse.requestToken
//                    } else {
//                        Log.e(tag, "❌ Response body is null")
//                        null
//                    }
//                } else {
//                    Log.e(tag, "❌ Login validation request failed with code: ${response.code()}")
//                    Log.e(tag, "Error response: ${response.errorBody()?.string()}")
//                    null
//                }
//
//            } catch (e: Exception) {
//                Log.e(tag, "❌ Error during login validation request", e)
//                null
//            }
//        }
//    }
//
//    suspend fun createSession(): String? {
//        return withContext(Dispatchers.IO) {
//            try {
//                Log.d(tag, "🚀 Starting session creation request...")
//
//                // Get the stored auth token
//                val authToken = tokenStorage.getAuthToken()
//                if (authToken == null) {
//                    Log.e(tag, "❌ No auth token found, cannot create session")
//                    return@withContext null
//                }
//
//                val sessionRequest = SessionRequest(request_token = authToken)
//
//                val response = apiService.createSession(
//                    authorization = this@DashboardController.authToken,
//                    body = sessionRequest
//                )
//
//                if (response.isSuccessful) {
//                    val sessionResponse = response.body()
//                    if (sessionResponse != null) {
//                        Log.i(tag, "✅ Session creation request successful!")
//                        Log.i(tag, "🔑 Success: ${sessionResponse.success}")
//                        Log.i(tag, "🎫 Session ID: ${sessionResponse.sessionId}")
//
//                        // Save session to SharedPreferences
//                        tokenStorage.saveSession(
//                            sessionId = sessionResponse.sessionId,
//                            success = sessionResponse.success
//                        )
//
//                        Log.i(tag, "🎯 SESSION CREATED:")
//                        Log.i(tag, "═══════════════════════════════════════")
//                        Log.i(tag, "Session ID: ${sessionResponse.sessionId}")
//                        Log.i(tag, "═══════════════════════════════════════")
//
//                        sessionResponse.sessionId
//                    } else {
//                        Log.e(tag, "❌ Response body is null")
//                        null
//                    }
//                } else {
//                    Log.e(tag, "❌ Session creation request failed with code: ${response.code()}")
//                    Log.e(tag, "Error response: ${response.errorBody()?.string()}")
//                    null
//                }
//
//            } catch (e: Exception) {
//                Log.e(tag, "❌ Error during session creation request", e)
//                null
//            }
//        }
//    }
//
//    suspend fun getAccountLists(): List<ListItem>? {
//        return withContext(Dispatchers.IO) {
//            try {
//                Log.d(tag, "🚀 Starting account lists request...")
//
//                var token = "Bearer ${tokenStorage.getAuthToken()}";
//
//                val response = apiService.getAccountLists(
//                    authorization = token,
//                    page = 1
//                )
//
//                if (response.isSuccessful) {
//                    val listsResponse = response.body()
//                    if (listsResponse != null) {
//                        Log.i(tag, "✅ Account lists request successful!")
//                        Log.i(tag, "📊 Page: ${listsResponse.page}")
//                        Log.i(tag, "📊 Total pages: ${listsResponse.totalPages}")
//                        Log.i(tag, "📊 Total results: ${listsResponse.totalResults}")
//                        Log.i(tag, "📋 Lists count: ${listsResponse.results.size}")
//
//                        // Log each list item
//                        listsResponse.results.forEachIndexed { index, listItem ->
//                            Log.i(tag, "📝 List ${index + 1}:")
//                            Log.i(tag, "   - ID: ${listItem.id}")
//                            Log.i(tag, "   - Name: ${listItem.name}")
//                            Log.i(tag, "   - Description: ${listItem.description}")
//                            Log.i(tag, "   - Item count: ${listItem.itemCount}")
//                            Log.i(tag, "   - Created by: ${listItem.createdBy}")
//                            Log.i(tag, "   - Public: ${listItem.isPublic}")
//                        }
//
//                        listsResponse.results
//                    } else {
//                        Log.e(tag, "❌ Response body is null")
//                        null
//                    }
//                } else {
//                    Log.e(tag, "❌ Account lists request failed with code: ${response.code()}")
//                    Log.e(tag, "Error response: ${response.errorBody()?.string()}")
//                    null
//                }
//
//            } catch (e: Exception) {
//                Log.e(tag, "❌ Error during account lists request", e)
//                null
//            }
//        }
//    }

    suspend fun getTrendingMovies(): List<TrendingMovie>? {
        return withContext(Dispatchers.IO) {
            try {
                Log.d(tag, "🚀 Starting trending movies request...")

                val response = apiService.getTrendingMovies(
                    authorization = authToken
                )

                if (response.isSuccessful) {
                    val moviesResponse = response.body()
                    if (moviesResponse != null) {
                        Log.i(tag, "✅ Trending movies request successful!")
                        Log.i(tag, "🎬 Movies count: ${moviesResponse.results.size}")
                        moviesResponse.results
                    } else {
                        Log.e(tag, "❌ Response body is null")
                        null
                    }
                } else {
                    Log.e(tag, "❌ Trending movies request failed with code: ${response.code()}")
                    Log.e(tag, "Error response: ${response.errorBody()?.string()}")
                    null
                }

            } catch (e: Exception) {
                Log.e(tag, "❌ Error during trending movies request", e)
                null
            }
        }
    }
}
