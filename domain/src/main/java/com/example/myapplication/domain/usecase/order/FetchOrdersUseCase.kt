package com.example.myapplication.domain.usecase.order

import com.example.myapplication.domain.model.Order
import com.example.myapplication.domain.repository.OrderRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class FetchOrdersUseCase @Inject constructor(
    private val orderRepository: OrderRepository
) {
    operator fun invoke(userId: String): Flow<List<Order>> {
        return orderRepository.getUserOrders(userId)
    }
    
    fun invokeByStatus(status: String): Flow<List<Order>> {
        return orderRepository.getOrdersByStatus(status)
    }
    
    fun invokeHistory(userId: String, limit: Int = 50): Flow<List<Order>> {
        return orderRepository.getOrderHistory(userId, limit)
    }
}
