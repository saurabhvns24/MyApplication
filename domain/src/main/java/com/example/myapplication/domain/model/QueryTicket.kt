package com.example.myapplication.domain.model

data class QueryTicket(
    val id: String,
    val userId: String,
    val title: String,
    val description: String,
    val category: QueryCategory,
    val priority: QueryPriority,
    val status: QueryStatus,
    val photoUrls: List<String> = emptyList(),
    val assignedTo: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    val resolvedAt: Long? = null
)

enum class QueryCategory {
    GENERAL_INQUIRY,
    TECHNICAL_SUPPORT,
    BILLING_ISSUE,
    ORDER_STATUS,
    PRODUCT_QUESTION,
    COMPLAINT,
    FEEDBACK
}

enum class QueryPriority {
    LOW,
    MEDIUM,
    HIGH,
    URGENT
}

enum class QueryStatus {
    OPEN,
    IN_PROGRESS,
    PENDING_CUSTOMER_RESPONSE,
    RESOLVED,
    CLOSED
}
