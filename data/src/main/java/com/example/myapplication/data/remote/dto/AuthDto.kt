package com.example.myapplication.data.remote.dto

import com.google.gson.annotations.SerializedName

data class LoginRequestDto(
    @SerializedName("email")
    val email: String,
    @SerializedName("password")
    val password: String
)

data class RegisterRequestDto(
    @SerializedName("email")
    val email: String,
    @SerializedName("password")
    val password: String,
    @SerializedName("name")
    val name: String
)

data class AuthResponseDto(
    @SerializedName("user")
    val user: UserDto,
    @SerializedName("token")
    val token: String,
    @SerializedName("refresh_token")
    val refreshToken: String
)

data class ForgotPasswordRequestDto(
    @SerializedName("email")
    val email: String
)

data class ResetPasswordRequestDto(
    @SerializedName("token")
    val token: String,
    @SerializedName("new_password")
    val newPassword: String
)
