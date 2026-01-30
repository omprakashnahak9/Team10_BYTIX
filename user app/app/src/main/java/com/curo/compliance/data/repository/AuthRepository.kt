package com.curo.compliance.data.repository

import com.curo.compliance.data.api.RetrofitClient
import com.curo.compliance.data.model.*
import kotlinx.coroutines.delay

class AuthRepository {
    
    private val apiService = RetrofitClient.apiService
    
    // Set to true for fake/mock OTP (dev mode)
    private val USE_FAKE_OTP = true
    private val FAKE_OTP = "123456"
    
    suspend fun sendOTP(phone: String): Result<SendOTPResponse> {
        return if (USE_FAKE_OTP) {
            // Fake OTP - simulate network delay
            delay(500)
            Result.success(SendOTPResponse(
                message = "OTP sent successfully (FAKE MODE - Use: $FAKE_OTP)",
                phone = phone,
                otp = FAKE_OTP
            ))
        } else {
            try {
                val response = apiService.sendOTP(SendOTPRequest(phone))
                if (response.isSuccessful && response.body() != null) {
                    Result.success(response.body()!!)
                } else {
                    Result.failure(Exception("Failed to send OTP: ${response.message()}"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
    
    suspend fun verifyOTP(phone: String, otp: String): Result<AuthResponse> {
        return if (USE_FAKE_OTP) {
            // Fake OTP verification
            delay(500)
            if (otp == FAKE_OTP) {
                // Generate fake user ID based on phone number
                val userId = "user_${phone.takeLast(4)}"
                Result.success(AuthResponse(
                    accessToken = "fake_token_${System.currentTimeMillis()}",
                    tokenType = "Bearer",
                    userId = userId,
                    isNewUser = true
                ))
            } else {
                Result.failure(Exception("Invalid OTP. Use: $FAKE_OTP"))
            }
        } else {
            try {
                val response = apiService.verifyOTP(VerifyOTPRequest(phone, otp))
                if (response.isSuccessful && response.body() != null) {
                    Result.success(response.body()!!)
                } else {
                    Result.failure(Exception("Invalid OTP: ${response.message()}"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
    
    suspend fun logout(): Result<Boolean> {
        return if (USE_FAKE_OTP) {
            delay(300)
            Result.success(true)
        } else {
            try {
                val response = apiService.logout()
                if (response.isSuccessful) {
                    Result.success(true)
                } else {
                    Result.failure(Exception("Logout failed: ${response.message()}"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
}
