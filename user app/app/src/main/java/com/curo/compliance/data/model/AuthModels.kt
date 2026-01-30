package com.curo.compliance.data.model

import com.google.gson.annotations.SerializedName

// Request Models
data class SendOTPRequest(
    @SerializedName("phone")
    val phone: String
)

data class VerifyOTPRequest(
    @SerializedName("phone")
    val phone: String,
    @SerializedName("otp")
    val otp: String
)

// Response Models
data class SendOTPResponse(
    @SerializedName("message")
    val message: String,
    @SerializedName("phone")
    val phone: String,
    @SerializedName("otp")
    val otp: String? = null // Only for development
)

data class AuthResponse(
    @SerializedName("access_token")
    val accessToken: String,
    @SerializedName("token_type")
    val tokenType: String,
    @SerializedName("user_id")
    val userId: String,
    @SerializedName("is_new_user")
    val isNewUser: Boolean
)
