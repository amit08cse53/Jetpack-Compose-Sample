package com.example.myapplication.dashboard.model

import com.google.gson.annotations.SerializedName

data class LoginValidationResponse(
    @SerializedName("success")
    val success: Boolean,
    
    @SerializedName("expires_at")
    val expiresAt: String,
    
    @SerializedName("request_token")
    val requestToken: String
)
