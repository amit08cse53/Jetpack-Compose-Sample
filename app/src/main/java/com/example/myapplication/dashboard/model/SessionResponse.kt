package com.example.myapplication.dashboard.model

import com.google.gson.annotations.SerializedName

data class SessionResponse(
    @SerializedName("success")
    val success: Boolean,
    
    @SerializedName("session_id")
    val sessionId: String
)
