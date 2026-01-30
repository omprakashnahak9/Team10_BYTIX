package com.curo.compliance.data.repository

import com.curo.compliance.data.api.RetrofitClient
import com.curo.compliance.data.model.*

class UserRepository {
    
    private val apiService = RetrofitClient.apiService
    
    suspend fun getUserProfile(userId: String): Result<User> {
        return try {
            val response = apiService.getUserProfile(userId)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Failed to get profile: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun updateUserProfile(userId: String, updateRequest: UserUpdateRequest): Result<User> {
        return try {
            val response = apiService.updateUserProfile(userId, updateRequest)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Failed to update profile: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun completeRegistration(userId: String, request: CompleteRegistrationRequest): Result<User> {
        return try {
            val response = apiService.completeRegistration(userId, request)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Failed to complete registration: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
