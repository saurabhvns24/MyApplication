package com.example.myapplication.data.remote.service

import com.example.myapplication.data.remote.dto.*
import retrofit2.http.*

interface AuthService {
    
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequestDto): AuthResponseDto
    
    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequestDto): AuthResponseDto
    
    @POST("auth/logout")
    suspend fun logout(): Unit
    
    @POST("auth/refresh")
    suspend fun refreshToken(@Header("Authorization") refreshToken: String): AuthResponseDto
    
    @POST("auth/forgot-password")
    suspend fun forgotPassword(@Body request: ForgotPasswordRequestDto): Unit
    
    @POST("auth/reset-password")
    suspend fun resetPassword(@Body request: ResetPasswordRequestDto): Unit
    
    @GET("auth/me")
    suspend fun getCurrentUser(): UserDto
}
