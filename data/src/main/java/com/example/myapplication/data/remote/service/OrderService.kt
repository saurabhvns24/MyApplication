package com.example.myapplication.data.remote.service

import com.example.myapplication.data.remote.dto.*
import retrofit2.http.*

interface OrderService {
    
    @GET("orders")
    suspend fun getUserOrders(): List<OrderDto>
    
    @GET("orders/{orderId}")
    suspend fun getOrderById(@Path("orderId") orderId: String): OrderDto
    
    @POST("orders")
    suspend fun createOrder(@Body request: CreateOrderRequestDto): OrderDto
    
    @PUT("orders/{orderId}")
    suspend fun updateOrder(
        @Path("orderId") orderId: String,
        @Body request: CreateOrderRequestDto
    ): OrderDto
    
    @DELETE("orders/{orderId}")
    suspend fun cancelOrder(@Path("orderId") orderId: String): OrderDto
    
    @GET("orders")
    suspend fun getOrdersByStatus(@Query("status") status: String): List<OrderDto>
    
    @GET("orders/history")
    suspend fun getOrderHistory(@Query("limit") limit: Int = 50): List<OrderDto>
}
