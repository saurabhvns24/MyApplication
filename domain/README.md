# Domain Module

This module contains the core business logic and domain entities following Clean Architecture principles.

## Architecture

The domain module is the innermost layer of the Clean Architecture and contains:

- **Entities**: Core business objects
- **Repository Interfaces**: Contracts for data access
- **Use Cases**: Business logic implementation
- **Error Types**: Domain-specific error handling

## Entities

### User
Represents a user in the system with authentication and profile information.

```kotlin
data class User(
    val id: String,
    val email: String,
    val name: String,
    val phoneNumber: String? = null,
    val profileImageUrl: String? = null,
    val isEmailVerified: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)
```

### Address
Represents shipping and billing addresses.

```kotlin
data class Address(
    val id: String,
    val userId: String,
    val type: AddressType,
    val streetAddress: String,
    val city: String,
    val state: String,
    val postalCode: String,
    val country: String,
    val isDefault: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)
```

### MetalPrice
Represents current and historical metal prices.

```kotlin
data class MetalPrice(
    val id: String,
    val metalType: MetalType,
    val price: Double,
    val currency: String = "USD",
    val unit: String = "per_gram",
    val lastUpdated: Long = System.currentTimeMillis(),
    val source: String = "API"
)
```

### QueryTicket
Represents customer support tickets and inquiries.

```kotlin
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
```

### Order
Represents customer orders with items and payment information.

```kotlin
data class Order(
    val id: String,
    val userId: String,
    val items: List<OrderItem>,
    val totalAmount: Double,
    val currency: String = "USD",
    val status: OrderStatus,
    val shippingAddress: Address,
    val billingAddress: Address,
    val paymentMethod: PaymentMethod,
    val trackingNumber: String? = null,
    val estimatedDelivery: Long? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)
```

### PaymentResult
Represents payment processing results.

```kotlin
data class PaymentResult(
    val id: String,
    val orderId: String,
    val userId: String,
    val amount: Double,
    val currency: String,
    val status: PaymentStatus,
    val paymentMethod: PaymentMethod,
    val transactionId: String? = null,
    val gatewayResponse: String? = null,
    val errorMessage: String? = null,
    val processedAt: Long = System.currentTimeMillis()
)
```

## Repository Interfaces

### AuthRepository
Handles user authentication and authorization.

```kotlin
interface AuthRepository {
    fun getCurrentUser(): Flow<User?>
    suspend fun login(email: String, password: String): Result<User, AuthError>
    suspend fun register(email: String, password: String, name: String): Result<User, AuthError>
    suspend fun logout(): Result<Unit, AuthError>
    suspend fun isLoggedIn(): Boolean
    suspend fun refreshToken(): Result<Unit, AuthError>
    suspend fun forgotPassword(email: String): Result<Unit, AuthError>
    suspend fun resetPassword(token: String, newPassword: String): Result<Unit, AuthError>
}
```

### QueryRepository
Manages customer support queries and photo uploads.

```kotlin
interface QueryRepository {
    fun getUserQueries(userId: String): Flow<List<QueryTicket>>
    suspend fun getQueryById(queryId: String): Result<QueryTicket, QueryError>
    suspend fun createQuery(query: QueryTicket): Result<QueryTicket, QueryError>
    suspend fun updateQuery(query: QueryTicket): Result<QueryTicket, QueryError>
    suspend fun deleteQuery(queryId: String): Result<Unit, QueryError>
    suspend fun uploadPhoto(imageBytes: ByteArray, fileName: String): Result<String, PhotoUploadError>
    suspend fun getQueriesByStatus(status: String): Flow<List<QueryTicket>>
}
```

### OrderRepository
Manages order operations.

```kotlin
interface OrderRepository {
    fun getUserOrders(userId: String): Flow<List<Order>>
    suspend fun getOrderById(orderId: String): Result<Order, OrderError>
    suspend fun createOrder(order: Order): Result<Order, OrderError>
    suspend fun updateOrder(order: Order): Result<Order, OrderError>
    suspend fun cancelOrder(orderId: String): Result<Order, OrderError>
    suspend fun getOrdersByStatus(status: String): Flow<List<Order>>
    suspend fun getOrderHistory(userId: String, limit: Int = 50): Flow<List<Order>>
}
```

### PaymentRepository
Handles payment processing.

```kotlin
interface PaymentRepository {
    suspend fun startPayment(
        orderId: String,
        amount: Double,
        currency: String,
        paymentMethod: PaymentMethod,
        paymentDetails: Map<String, String>
    ): Result<PaymentResult, PaymentError>
    
    suspend fun verifyPayment(
        paymentId: String,
        verificationToken: String
    ): Result<PaymentResult, PaymentError>
    
    suspend fun getPaymentStatus(paymentId: String): Result<PaymentResult, PaymentError>
    suspend fun refundPayment(paymentId: String, amount: Double): Result<PaymentResult, PaymentError>
    suspend fun getPaymentHistory(userId: String): Result<List<PaymentResult>, PaymentError>
}
```

### MetalPriceRepository
Manages metal price data.

```kotlin
interface MetalPriceRepository {
    fun getMetalPrices(): Flow<List<MetalPrice>>
    suspend fun getMetalPriceByType(metalType: MetalType): Result<MetalPrice, MetalPriceError>
    suspend fun refreshMetalPrices(): Result<List<MetalPrice>, MetalPriceError>
    suspend fun getMetalPriceHistory(metalType: MetalType, days: Int): Result<List<MetalPrice>, MetalPriceError>
    suspend fun getLatestPrices(): Result<List<MetalPrice>, MetalPriceError>
}
```

## Use Cases

### Authentication Use Cases

#### LoginUseCase
Handles user login with validation.

```kotlin
class LoginUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(email: String, password: String): Result<User, AuthError>
}
```

#### RegisterUseCase
Handles user registration with validation.

```kotlin
class RegisterUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(email: String, password: String, name: String): Result<User, AuthError>
}
```

#### LogoutUseCase
Handles user logout.

```kotlin
class LogoutUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(): Result<Unit, AuthError>
}
```

### Photo Upload Use Cases

#### CaptureAndUploadPhotoUseCase
Handles photo capture and upload with validation.

```kotlin
class CaptureAndUploadPhotoUseCase @Inject constructor(
    private val queryRepository: QueryRepository
) {
    suspend operator fun invoke(imageBytes: ByteArray, fileName: String): Result<String, PhotoUploadError>
}
```

### Query Use Cases

#### CreateQueryUseCase
Creates customer support queries with validation.

```kotlin
class CreateQueryUseCase @Inject constructor(
    private val queryRepository: QueryRepository
) {
    suspend operator fun invoke(
        userId: String,
        title: String,
        description: String,
        category: QueryCategory,
        priority: QueryPriority = QueryPriority.MEDIUM,
        photoUrls: List<String> = emptyList()
    ): Result<QueryTicket, QueryError>
}
```

### Order Use Cases

#### FetchOrdersUseCase
Retrieves user orders with various filters.

```kotlin
class FetchOrdersUseCase @Inject constructor(
    private val orderRepository: OrderRepository
) {
    operator fun invoke(userId: String): Flow<List<Order>>
    fun invokeByStatus(userId: String, status: String): Flow<List<Order>>
    fun invokeHistory(userId: String, limit: Int = 50): Flow<List<Order>>
}
```

#### PlaceOrderUseCase
Creates new orders with validation.

```kotlin
class PlaceOrderUseCase @Inject constructor(
    private val orderRepository: OrderRepository
) {
    suspend operator fun invoke(
        userId: String,
        items: List<OrderItem>,
        shippingAddress: Address,
        billingAddress: Address,
        paymentMethod: PaymentMethod
    ): Result<Order, OrderError>
}
```

### Metal Price Use Cases

#### FetchMetalPricesUseCase
Retrieves metal prices with various options.

```kotlin
class FetchMetalPricesUseCase @Inject constructor(
    private val metalPriceRepository: MetalPriceRepository
) {
    operator fun invoke(): Flow<List<MetalPrice>>
    suspend fun invokeByType(metalType: MetalType): Result<MetalPrice, MetalPriceError>
    suspend fun invokeRefresh(): Result<List<MetalPrice>, MetalPriceError>
    suspend fun invokeLatest(): Result<List<MetalPrice>, MetalPriceError>
    suspend fun invokeHistory(metalType: MetalType, days: Int): Result<List<MetalPrice>, MetalPriceError>
}
```

### Payment Use Cases

#### StartPaymentUseCase
Initiates payment processes with validation.

```kotlin
class StartPaymentUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    suspend operator fun invoke(
        orderId: String,
        amount: Double,
        currency: String,
        paymentMethod: PaymentMethod,
        paymentDetails: Map<String, String>
    ): Result<PaymentResult, PaymentError>
}
```

#### VerifyPaymentUseCase
Verifies payment transactions.

```kotlin
class VerifyPaymentUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    suspend operator fun invoke(
        paymentId: String,
        verificationToken: String
    ): Result<PaymentResult, PaymentError>
    
    suspend fun invokeStatus(paymentId: String): Result<PaymentResult, PaymentError>
}
```

## Error Handling

The domain module uses sealed error classes for type-safe error handling:

- `AuthError`: Authentication-related errors
- `QueryError`: Query-related errors
- `OrderError`: Order-related errors
- `PaymentError`: Payment-related errors
- `MetalPriceError`: Metal price-related errors
- `PhotoUploadError`: Photo upload-related errors

All use cases return `Result<T, E>` types for explicit error handling.

## Testing

The domain module includes comprehensive unit tests for all use cases, demonstrating:

- Input validation
- Business logic verification
- Error handling
- Repository interaction testing

Example test structure:

```kotlin
class LoginUseCaseTest {
    @Test
    fun `login with valid credentials returns success`() = runTest {
        // Given
        val email = "test@example.com"
        val password = "password123"
        val user = User(id = "1", email = email, name = "Test User")
        coEvery { authRepository.login(email, password) } returns Result.success(user)
        
        // When
        val result = loginUseCase(email, password)
        
        // Then
        assertTrue(result.isSuccess)
        assertEquals(user, result.getOrNull())
    }
}
```

## Dependencies

This module has minimal dependencies:
- Kotlin Coroutines for asynchronous operations
- Hilt for dependency injection
- JUnit and MockK for testing

No Android framework dependencies are included, making it pure Kotlin and easily testable.
