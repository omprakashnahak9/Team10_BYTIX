package com.curo.compliance.data.model

import com.google.gson.annotations.SerializedName

data class User(
    @SerializedName("id")
    val id: String,
    @SerializedName("phone")
    val phone: String,
    @SerializedName("email")
    val email: String? = null,
    @SerializedName("full_name")
    val fullName: String? = null,
    @SerializedName("age")
    val age: Int? = null,
    @SerializedName("gender")
    val gender: String? = null,
    @SerializedName("address")
    val address: String? = null,
    @SerializedName("created_at")
    val createdAt: String? = null
)

data class UserUpdateRequest(
    @SerializedName("full_name")
    val fullName: String? = null,
    @SerializedName("email")
    val email: String? = null,
    @SerializedName("age")
    val age: Int? = null,
    @SerializedName("gender")
    val gender: String? = null,
    @SerializedName("address")
    val address: String? = null
)

data class CompleteRegistrationRequest(
    @SerializedName("phone")
    val phone: String,
    @SerializedName("full_name")
    val fullName: String,
    @SerializedName("age")
    val age: Int,
    @SerializedName("gender")
    val gender: String,
    @SerializedName("address")
    val address: String? = null
)
