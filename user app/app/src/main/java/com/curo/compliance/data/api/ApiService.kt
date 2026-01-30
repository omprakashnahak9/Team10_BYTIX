package com.curo.compliance.data.api

import com.curo.compliance.data.model.*
import retrofit2.Response
import retrofit2.http.*

interface ApiService {
    
    // Authentication Endpoints
    @POST("api/auth/send-otp")
    suspend fun sendOTP(@Body request: SendOTPRequest): Response<SendOTPResponse>
    
    @POST("api/auth/verify-otp")
    suspend fun verifyOTP(@Body request: VerifyOTPRequest): Response<AuthResponse>
    
    @POST("api/auth/logout")
    suspend fun logout(): Response<Map<String, String>>
    
    // User Endpoints
    @GET("api/users/profile")
    suspend fun getUserProfile(@Query("user_id") userId: String): Response<User>
    
    @PUT("api/users/profile")
    suspend fun updateUserProfile(
        @Query("user_id") userId: String,
        @Body request: UserUpdateRequest
    ): Response<User>
    
    @POST("api/users/complete-registration")
    suspend fun completeRegistration(
        @Query("user_id") userId: String,
        @Body request: CompleteRegistrationRequest
    ): Response<User>
}
