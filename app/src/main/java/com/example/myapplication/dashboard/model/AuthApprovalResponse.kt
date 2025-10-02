package com.example.myapplication.dashboard.model

import com.google.gson.annotations.SerializedName

data class AuthApprovalResponse(
    @SerializedName("success")
    val success: Boolean,
    
    @SerializedName("redirect_to")
    val redirectTo: String? = null
)
