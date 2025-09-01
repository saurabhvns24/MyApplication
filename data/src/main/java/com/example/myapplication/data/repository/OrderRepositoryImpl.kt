package com.example.myapplication.data.repository

import com.example.myapplication.data.local.dao.OrderDao
import com.example.myapplication.data.remote.service.OrderService
import com.example.myapplication.data.remote.dto.*
import com.example.myapplication.domain.error.OrderError
import com.example.myapplication.domain.model.DomainResult
import com.example.myapplication.domain.model.Order
import com.example.myapplication.domain.model.OrderItem
import com.example.myapplication.domain.model.Address
import com.example.myapplication.domain.model.OrderStatus
import com.example.myapplication.domain.model.PaymentMethod
import com.example.myapplication.domain.repository.OrderRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class OrderRepositoryImpl @Inject constructor(
    private val orderService: OrderService,
    private val orderDao: OrderDao
) : OrderRepository {
    
    override fun getUserOrders(userId: String): Flow<List<Order>> {
        return orderDao.getOrdersByUserId(userId).map { entities ->
            entities.map { entity ->
                // TODO: Implement proper mapping from entity to domain
                // For now, return empty order
                Order(
                    id = entity.id,
                    userId = entity.userId,
                    items = emptyList(), // TODO: Parse from JSON
                    totalAmount = entity.totalAmount,
                    currency = entity.currency,
                    status = OrderStatus.valueOf(entity.status),
                    shippingAddress = createEmptyAddress(com.example.myapplication.domain.model.AddressType.SHIPPING),
                    billingAddress = createEmptyAddress(com.example.myapplication.domain.model.AddressType.BILLING),
                    paymentMethod = PaymentMethod.valueOf(entity.paymentMethod),
                    trackingNumber = entity.trackingNumber,
                    estimatedDelivery = entity.estimatedDelivery,
                    createdAt = entity.createdAt,
                    updatedAt = entity.updatedAt
                )
            }
        }
    }
    
    override suspend fun getOrderById(orderId: String): DomainResult<Order> {
        return try {
            val dto = orderService.getOrderById(orderId)
            val order = mapDtoToDomain(dto)
            DomainResult.success(order)
        } catch (e: HttpException) {
            when (e.code()) {
                404 -> DomainResult.failure(OrderError.OrderNotFound)
                else -> DomainResult.failure(OrderError.ServerError)
            }
        } catch (e: IOException) {
            DomainResult.failure(OrderError.NetworkError)
        } catch (e: Exception) {
            DomainResult.failure(OrderError.UnknownError)
        }
    }
    
    override suspend fun createOrder(order: Order): DomainResult<Order> {
        return try {
            val request = CreateOrderRequestDto(
                items = order.items.map { mapOrderItemToDto(it) },
                shippingAddress = mapAddressToDto(order.shippingAddress),
                billingAddress = mapAddressToDto(order.billingAddress),
                paymentMethod = order.paymentMethod.name
            )
            
            val dto = orderService.createOrder(request)
            val createdOrder = mapDtoToDomain(dto)
            
            // Save to local database
            val entity = mapDomainToEntity(createdOrder)
            orderDao.insertOrder(entity)
            
            DomainResult.success(createdOrder)
        } catch (e: HttpException) {
            when (e.code()) {
                400 -> DomainResult.failure(OrderError.InvalidOrderData)
                else -> DomainResult.failure(OrderError.ServerError)
            }
        } catch (e: IOException) {
            DomainResult.failure(OrderError.NetworkError)
        } catch (e: Exception) {
            DomainResult.failure(OrderError.UnknownError)
        }
    }
    
    override suspend fun updateOrder(order: Order): DomainResult<Order> {
        return try {
            val request = CreateOrderRequestDto(
                items = order.items.map { mapOrderItemToDto(it) },
                shippingAddress = mapAddressToDto(order.shippingAddress),
                billingAddress = mapAddressToDto(order.billingAddress),
                paymentMethod = order.paymentMethod.name
            )
            
            val dto = orderService.updateOrder(order.id, request)
            val updatedOrder = mapDtoToDomain(dto)
            
            // Update local database
            val entity = mapDomainToEntity(updatedOrder)
            orderDao.updateOrder(entity)
            
            DomainResult.success(updatedOrder)
        } catch (e: HttpException) {
            when (e.code()) {
                404 -> DomainResult.failure(OrderError.OrderNotFound)
                400 -> DomainResult.failure(OrderError.InvalidOrderData)
                else -> DomainResult.failure(OrderError.ServerError)
            }
        } catch (e: IOException) {
            DomainResult.failure(OrderError.NetworkError)
        } catch (e: Exception) {
            DomainResult.failure(OrderError.UnknownError)
        }
    }
    
    override suspend fun cancelOrder(orderId: String): DomainResult<Order> {
        return try {
            val dto = orderService.cancelOrder(orderId)
            val cancelledOrder = mapDtoToDomain(dto)
            
            // Update local database
            val entity = mapDomainToEntity(cancelledOrder)
            orderDao.updateOrder(entity)
            
            DomainResult.success(cancelledOrder)
        } catch (e: HttpException) {
            when (e.code()) {
                404 -> DomainResult.failure(OrderError.OrderNotFound)
                else -> DomainResult.failure(OrderError.ServerError)
            }
        } catch (e: IOException) {
            DomainResult.failure(OrderError.NetworkError)
        } catch (e: Exception) {
            DomainResult.failure(OrderError.UnknownError)
        }
    }
    
    override fun getOrdersByStatus(status: String): Flow<List<Order>> {
        return orderDao.getOrdersByStatus(status).map { entities ->
            entities.map { entity ->
                // TODO: Implement proper mapping
                Order(
                    id = entity.id,
                    userId = entity.userId,
                    items = emptyList(),
                    totalAmount = entity.totalAmount,
                    currency = entity.currency,
                    status = OrderStatus.valueOf(entity.status),
                    shippingAddress = createEmptyAddress(com.example.myapplication.domain.model.AddressType.SHIPPING),
                    billingAddress = createEmptyAddress(com.example.myapplication.domain.model.AddressType.BILLING),
                    paymentMethod = PaymentMethod.valueOf(entity.paymentMethod),
                    trackingNumber = entity.trackingNumber,
                    estimatedDelivery = entity.estimatedDelivery,
                    createdAt = entity.createdAt,
                    updatedAt = entity.updatedAt
                )
            }
        }
    }
    
    override fun getOrderHistory(userId: String, limit: Int): Flow<List<Order>> {
        return orderDao.getOrderHistory(userId, limit).map { entities ->
            entities.map { entity ->
                // TODO: Implement proper mapping
                Order(
                    id = entity.id,
                    userId = entity.userId,
                    items = emptyList(),
                    totalAmount = entity.totalAmount,
                    currency = entity.currency,
                    status = OrderStatus.valueOf(entity.status),
                    shippingAddress = createEmptyAddress(com.example.myapplication.domain.model.AddressType.SHIPPING),
                    billingAddress = createEmptyAddress(com.example.myapplication.domain.model.AddressType.BILLING),
                    paymentMethod = PaymentMethod.valueOf(entity.paymentMethod),
                    trackingNumber = entity.trackingNumber,
                    estimatedDelivery = entity.estimatedDelivery,
                    createdAt = entity.createdAt,
                    updatedAt = entity.updatedAt
                )
            }
        }
    }
    
    private fun mapDtoToDomain(dto: OrderDto): Order {
        return Order(
            id = dto.id,
            userId = dto.userId,
            items = dto.items.map { mapOrderItemDtoToDomain(it) },
            totalAmount = dto.totalAmount,
            currency = dto.currency,
            status = OrderStatus.valueOf(dto.status),
            shippingAddress = mapAddressDtoToDomain(dto.shippingAddress),
            billingAddress = mapAddressDtoToDomain(dto.billingAddress),
            paymentMethod = PaymentMethod.valueOf(dto.paymentMethod),
            trackingNumber = dto.trackingNumber,
            estimatedDelivery = dto.estimatedDelivery,
            createdAt = dto.createdAt,
            updatedAt = dto.updatedAt
        )
    }
    
    private fun mapOrderItemDtoToDomain(dto: OrderItemDto): OrderItem {
        return OrderItem(
            id = dto.id,
            productId = dto.productId,
            productName = dto.productName,
            quantity = dto.quantity,
            unitPrice = dto.unitPrice,
            totalPrice = dto.totalPrice,
            metalType = dto.metalType?.let { com.example.myapplication.domain.model.MetalType.valueOf(it) },
            weight = dto.weight
        )
    }
    
    private fun mapAddressDtoToDomain(dto: AddressDto): Address {
        return Address(
            id = dto.id,
            userId = dto.userId,
            type = com.example.myapplication.domain.model.AddressType.valueOf(dto.type),
            streetAddress = dto.streetAddress,
            city = dto.city,
            state = dto.state,
            postalCode = dto.postalCode,
            country = dto.country,
            isDefault = dto.isDefault,
            createdAt = dto.createdAt
        )
    }
    
    private fun mapOrderItemToDto(domain: OrderItem): OrderItemDto {
        return OrderItemDto(
            id = domain.id,
            productId = domain.productId,
            productName = domain.productName,
            quantity = domain.quantity,
            unitPrice = domain.unitPrice,
            totalPrice = domain.totalPrice,
            metalType = domain.metalType?.name,
            weight = domain.weight
        )
    }
    
    private fun mapAddressToDto(domain: Address): AddressDto {
        return AddressDto(
            id = domain.id,
            userId = domain.userId,
            type = domain.type.name,
            streetAddress = domain.streetAddress,
            city = domain.city,
            state = domain.state,
            postalCode = domain.postalCode,
            country = domain.country,
            isDefault = domain.isDefault,
            createdAt = domain.createdAt
        )
    }
    
    private fun mapDomainToEntity(domain: Order): com.example.myapplication.data.local.entity.OrderEntity {
        return com.example.myapplication.data.local.entity.OrderEntity(
            id = domain.id,
            userId = domain.userId,
            items = "", // TODO: Convert to JSON
            totalAmount = domain.totalAmount,
            currency = domain.currency,
            status = domain.status.name,
            shippingAddressId = domain.shippingAddress.id,
            billingAddressId = domain.billingAddress.id,
            paymentMethod = domain.paymentMethod.name,
            trackingNumber = domain.trackingNumber,
            estimatedDelivery = domain.estimatedDelivery,
            createdAt = domain.createdAt,
            updatedAt = domain.updatedAt
        )
    }
    
    private fun createEmptyAddress(type: com.example.myapplication.domain.model.AddressType): Address {
        return Address(
            id = "",
            userId = "",
            type = type,
            streetAddress = "",
            city = "",
            state = "",
            postalCode = "",
            country = "",
            isDefault = false,
            createdAt = System.currentTimeMillis()
        )
    }
}
