package com.example.myapplication.dashboard.model

import com.google.gson.annotations.SerializedName

data class LoginValidationRequest(
    @SerializedName("username")
    val username: String,
    
    @SerializedName("password")
    val password: String,
    
    @SerializedName("request_token")
    val requestToken: String
)
