package com.example.myapplication.data.remote.dto

import com.google.gson.annotations.SerializedName

data class QueryTicketDto(
    @SerializedName("id")
    val id: String,
    @SerializedName("user_id")
    val userId: String,
    @SerializedName("title")
    val title: String,
    @SerializedName("description")
    val description: String,
    @SerializedName("category")
    val category: String,
    @SerializedName("priority")
    val priority: String,
    @SerializedName("status")
    val status: String,
    @SerializedName("photo_urls")
    val photoUrls: List<String>,
    @SerializedName("assigned_to")
    val assignedTo: String?,
    @SerializedName("created_at")
    val createdAt: Long,
    @SerializedName("updated_at")
    val updatedAt: Long,
    @SerializedName("resolved_at")
    val resolvedAt: Long?
)

data class CreateQueryRequestDto(
    @SerializedName("title")
    val title: String,
    @SerializedName("description")
    val description: String,
    @SerializedName("category")
    val category: String,
    @SerializedName("priority")
    val priority: String,
    @SerializedName("photo_urls")
    val photoUrls: List<String> = emptyList()
)

data class PhotoUploadResponseDto(
    @SerializedName("url")
    val url: String,
    @SerializedName("filename")
    val filename: String
)
