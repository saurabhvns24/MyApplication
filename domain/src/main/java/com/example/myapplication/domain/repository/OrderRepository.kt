package com.example.myapplication.domain.repository

import com.example.myapplication.domain.error.OrderError
import com.example.myapplication.domain.model.Order
import com.example.myapplication.domain.model.DomainResult
import kotlinx.coroutines.flow.Flow

interface OrderRepository {
    fun getUserOrders(userId: String): Flow<List<Order>>
    suspend fun getOrderById(orderId: String): DomainResult<Order>
    suspend fun createOrder(order: Order): DomainResult<Order>
    suspend fun updateOrder(order: Order): DomainResult<Order>
    suspend fun cancelOrder(orderId: String): DomainResult<Order>
    fun getOrdersByStatus(status: String): Flow<List<Order>>
    fun getOrderHistory(userId: String, limit: Int = 50): Flow<List<Order>>
}
