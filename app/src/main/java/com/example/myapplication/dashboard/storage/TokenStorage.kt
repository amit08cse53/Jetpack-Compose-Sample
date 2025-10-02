package com.example.myapplication.dashboard.storage

import android.content.Context
import android.content.SharedPreferences
import android.util.Log

class TokenStorage(private val context: Context) {
    
    private val tag = "TokenStorage"
    private val prefs: SharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    
    companion object {
        private const val PREFS_NAME = "auth_token_prefs"
        private const val KEY_AUTH_TOKEN = "auth_token"
        private const val KEY_TOKEN_EXPIRES_AT = "token_expires_at"
        private const val KEY_TOKEN_SUCCESS = "token_success"
        private const val KEY_SESSION_ID = "session_id"
        private const val KEY_SESSION_SUCCESS = "session_success"
    }
    
    fun saveAuthToken(token: String, expiresAt: String, success: Boolean) {
        try {
            prefs.edit().apply {
                putString(KEY_AUTH_TOKEN, token)
                putString(KEY_TOKEN_EXPIRES_AT, expiresAt)
                putBoolean(KEY_TOKEN_SUCCESS, success)
                apply()
            }
            Log.i(tag, "💾 Auth token saved to SharedPreferences")
            Log.i(tag, "🔑 Token: $token")
            Log.i(tag, "⏰ Expires at: $expiresAt")
            Log.i(tag, "✅ Success: $success")
        } catch (e: Exception) {
            Log.e(tag, "❌ Error saving auth token to SharedPreferences", e)
        }
    }
    
    fun getAuthToken(): String? {
        return try {
            val token = prefs.getString(KEY_AUTH_TOKEN, null)
            if (token != null) {
                Log.d(tag, "🔍 Retrieved auth token from SharedPreferences: $token")
            } else {
                Log.d(tag, "⚠️ No auth token found in SharedPreferences")
            }
            token
        } catch (e: Exception) {
            Log.e(tag, "❌ Error retrieving auth token from SharedPreferences", e)
            null
        }
    }
    
    fun getTokenExpiresAt(): String? {
        return try {
            val expiresAt = prefs.getString(KEY_TOKEN_EXPIRES_AT, null)
            if (expiresAt != null) {
                Log.d(tag, "🔍 Retrieved token expiry from SharedPreferences: $expiresAt")
            } else {
                Log.d(tag, "⚠️ No token expiry found in SharedPreferences")
            }
            expiresAt
        } catch (e: Exception) {
            Log.e(tag, "❌ Error retrieving token expiry from SharedPreferences", e)
            null
        }
    }
    
    fun isTokenSuccess(): Boolean {
        return try {
            val success = prefs.getBoolean(KEY_TOKEN_SUCCESS, false)
            Log.d(tag, "🔍 Token success status: $success")
            success
        } catch (e: Exception) {
            Log.e(tag, "❌ Error retrieving token success status from SharedPreferences", e)
            false
        }
    }
    
    fun saveSession(sessionId: String, success: Boolean) {
        try {
            prefs.edit().apply {
                putString(KEY_SESSION_ID, sessionId)
                putBoolean(KEY_SESSION_SUCCESS, success)
                apply()
            }
            Log.i(tag, "💾 Session saved to SharedPreferences")
            Log.i(tag, "🔑 Session ID: $sessionId")
            Log.i(tag, "✅ Success: $success")
        } catch (e: Exception) {
            Log.e(tag, "❌ Error saving session to SharedPreferences", e)
        }
    }
    
    fun getSessionId(): String? {
        return try {
            val sessionId = prefs.getString(KEY_SESSION_ID, null)
            if (sessionId != null) {
                Log.d(tag, "🔍 Retrieved session ID from SharedPreferences: $sessionId")
            } else {
                Log.d(tag, "⚠️ No session ID found in SharedPreferences")
            }
            sessionId
        } catch (e: Exception) {
            Log.e(tag, "❌ Error retrieving session ID from SharedPreferences", e)
            null
        }
    }
    
    fun isSessionSuccess(): Boolean {
        return try {
            val success = prefs.getBoolean(KEY_SESSION_SUCCESS, false)
            Log.d(tag, "🔍 Session success status: $success")
            success
        } catch (e: Exception) {
            Log.e(tag, "❌ Error retrieving session success status from SharedPreferences", e)
            false
        }
    }
    
    fun hasValidSession(): Boolean {
        val sessionId = getSessionId()
        val success = isSessionSuccess()
        val hasSession = !sessionId.isNullOrEmpty()
        
        Log.d(tag, "🔍 Session validation:")
        Log.d(tag, "   - Has session: $hasSession")
        Log.d(tag, "   - Session success: $success")
        Log.d(tag, "   - Valid: ${hasSession && success}")
        
        return hasSession && success
    }
    
    fun clearAuthToken() {
        try {
            prefs.edit().apply {
                remove(KEY_AUTH_TOKEN)
                remove(KEY_TOKEN_EXPIRES_AT)
                remove(KEY_TOKEN_SUCCESS)
                remove(KEY_SESSION_ID)
                remove(KEY_SESSION_SUCCESS)
                apply()
            }
            Log.i(tag, "🗑️ Auth token and session cleared from SharedPreferences")
        } catch (e: Exception) {
            Log.e(tag, "❌ Error clearing auth token from SharedPreferences", e)
        }
    }
    
    fun hasValidToken(): Boolean {
        val token = getAuthToken()
        val success = isTokenSuccess()
        val hasToken = !token.isNullOrEmpty()
        
        Log.d(tag, "🔍 Token validation:")
        Log.d(tag, "   - Has token: $hasToken")
        Log.d(tag, "   - Token success: $success")
        Log.d(tag, "   - Valid: ${hasToken && success}")
        
        return hasToken && success
    }
    
    fun getTokenInfo(): TokenInfo {
        return TokenInfo(
            token = getAuthToken(),
            expiresAt = getTokenExpiresAt(),
            success = isTokenSuccess()
        )
    }
    
    data class TokenInfo(
        val token: String?,
        val expiresAt: String?,
        val success: Boolean
    )
}
