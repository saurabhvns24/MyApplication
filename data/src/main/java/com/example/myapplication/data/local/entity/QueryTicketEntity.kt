package com.example.myapplication.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "query_tickets")
data class QueryTicketEntity(
    @PrimaryKey
    val id: String,
    val userId: String,
    val title: String,
    val description: String,
    val category: String, // QueryCategory enum as string
    val priority: String, // QueryPriority enum as string
    val status: String, // QueryStatus enum as string
    val photoUrls: String, // JSON array as string
    val assignedTo: String?,
    val createdAt: Long,
    val updatedAt: Long,
    val resolvedAt: Long?
)
