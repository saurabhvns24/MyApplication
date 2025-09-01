# Data Module

This module contains the data layer implementation following Clean Architecture principles, including local storage, remote API integration, and repository implementations.

## Architecture

The data module implements the repository interfaces defined in the domain module and provides:

- **Room Database**: Local data storage with entities and DAOs
- **Retrofit Services**: Remote API integration
- **DTOs & Mappers**: Data transfer objects and mapping logic
- **Repository Implementations**: Concrete implementations of domain repositories
- **Interceptors**: HTTP request/response handling
- **Mock Services**: Testing and development utilities

## Room Database

### Entities

#### UserEntity
```kotlin
@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val id: String,
    val email: String,
    val name: String,
    val phoneNumber: String?,
    val profileImageUrl: String?,
    val isEmailVerified: Boolean,
    val createdAt: Long,
    val updatedAt: Long
)
```

#### AddressEntity
```kotlin
@Entity(tableName = "addresses")
data class AddressEntity(
    @PrimaryKey val id: String,
    val userId: String,
    val type: String, // AddressType enum as string
    val streetAddress: String,
    val city: String,
    val state: String,
    val postalCode: String,
    val country: String,
    val isDefault: Boolean,
    val createdAt: Long
)
```

#### MetalPriceEntity
```kotlin
@Entity(tableName = "metal_prices")
data class MetalPriceEntity(
    @PrimaryKey val id: String,
    val metalType: String, // MetalType enum as string
    val price: Double,
    val currency: String,
    val unit: String,
    val lastUpdated: Long,
    val source: String
)
```

#### QueryTicketEntity
```kotlin
@Entity(tableName = "query_tickets")
data class QueryTicketEntity(
    @PrimaryKey val id: String,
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
```

#### OrderEntity
```kotlin
@Entity(tableName = "orders")
data class OrderEntity(
    @PrimaryKey val id: String,
    val userId: String,
    val items: String, // JSON array as string
    val totalAmount: Double,
    val currency: String,
    val status: String, // OrderStatus enum as string
    val shippingAddressId: String,
    val billingAddressId: String,
    val paymentMethod: String, // PaymentMethod enum as string
    val trackingNumber: String?,
    val estimatedDelivery: Long?,
    val createdAt: Long,
    val updatedAt: Long
)
```

### DAOs (Data Access Objects)

Each entity has a corresponding DAO with CRUD operations:

- **UserDao**: User data operations
- **AddressDao**: Address data operations
- **MetalPriceDao**: Metal price data operations
- **QueryTicketDao**: Query ticket data operations
- **OrderDao**: Order data operations

Example DAO:
```kotlin
@Dao
interface UserDao {
    @Query("SELECT * FROM users WHERE id = :userId")
    fun getUserById(userId: String): Flow<UserEntity?>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: UserEntity)
    
    @Update
    suspend fun updateUser(user: UserEntity)
    
    @Delete
    suspend fun deleteUser(user: UserEntity)
}
```

## Retrofit Services

### AuthService
Handles authentication API calls:
```kotlin
interface AuthService {
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequestDto): AuthResponseDto
    
    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequestDto): AuthResponseDto
    
    @POST("auth/logout")
    suspend fun logout(): Unit
    
    @GET("auth/me")
    suspend fun getCurrentUser(): UserDto
}
```

### MetalPriceService
Handles metal price API calls:
```kotlin
interface MetalPriceService {
    @GET("metal-prices")
    suspend fun getMetalPrices(): MetalPriceResponseDto
    
    @GET("metal-prices/{metalType}")
    suspend fun getMetalPriceByType(@Path("metalType") metalType: String): MetalPriceResponseDto
    
    @POST("metal-prices/refresh")
    suspend fun refreshMetalPrices(): MetalPriceResponseDto
}
```

### QueryService
Handles query ticket API calls:
```kotlin
interface QueryService {
    @GET("queries")
    suspend fun getUserQueries(): List<QueryTicketDto>
    
    @POST("queries")
    suspend fun createQuery(@Body request: CreateQueryRequestDto): QueryTicketDto
    
    @Multipart
    @POST("queries/upload-photo")
    suspend fun uploadPhoto(@Part photo: MultipartBody.Part): PhotoUploadResponseDto
}
```

### OrderService
Handles order API calls:
```kotlin
interface OrderService {
    @GET("orders")
    suspend fun getUserOrders(): List<OrderDto>
    
    @POST("orders")
    suspend fun createOrder(@Body request: CreateOrderRequestDto): OrderDto
    
    @DELETE("orders/{orderId}")
    suspend fun cancelOrder(@Path("orderId") orderId: String): OrderDto
}
```

## DTOs (Data Transfer Objects)

### Authentication DTOs
- `LoginRequestDto`: Login request data
- `RegisterRequestDto`: Registration request data
- `AuthResponseDto`: Authentication response with user and tokens
- `ForgotPasswordRequestDto`: Password reset request
- `ResetPasswordRequestDto`: Password reset confirmation

### Metal Price DTOs
- `MetalPriceDto`: Metal price data
- `MetalPriceResponseDto`: Metal price API response

### Query DTOs
- `QueryTicketDto`: Query ticket data
- `CreateQueryRequestDto`: Query creation request
- `PhotoUploadResponseDto`: Photo upload response

### Order DTOs
- `OrderDto`: Order data
- `OrderItemDto`: Order item data
- `AddressDto`: Address data
- `CreateOrderRequestDto`: Order creation request

### Payment DTOs
- `PaymentResultDto`: Payment result data
- `StartPaymentRequestDto`: Payment initiation request
- `VerifyPaymentRequestDto`: Payment verification request

## Mappers

### UserMapper
Converts between domain, entity, and DTO objects:
```kotlin
object UserMapper {
    fun mapToDomain(entity: UserEntity): User
    fun mapToEntity(domain: User): UserEntity
    fun mapToDomain(dto: UserDto): User
    fun mapToDto(domain: User): UserDto
}
```

### MetalPriceMapper
Converts between domain, entity, and DTO objects:
```kotlin
object MetalPriceMapper {
    fun mapToDomain(entity: MetalPriceEntity): MetalPrice
    fun mapToEntity(domain: MetalPrice): MetalPriceEntity
    fun mapToDomain(dto: MetalPriceDto): MetalPrice
    fun mapToDto(domain: MetalPrice): MetalPriceDto
}
```

## HTTP Interceptors

### AuthInterceptor
Automatically adds authentication headers to requests:
```kotlin
class AuthInterceptor @Inject constructor() : Interceptor {
    private var authToken: String? = null
    
    fun setAuthToken(token: String?) {
        authToken = token
    }
    
    override fun intercept(chain: Interceptor.Chain): Response {
        val newRequest = if (authToken != null) {
            originalRequest.newBuilder()
                .header("Authorization", "Bearer $authToken")
                .build()
        } else {
            originalRequest
        }
        return chain.proceed(newRequest)
    }
}
```

### LoggingInterceptor
Logs HTTP requests and responses for debugging:
```kotlin
class LoggingInterceptor @Inject constructor() : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        // Log request details
        Log.d(TAG, "REQUEST: ${request.method} ${request.url}")
        
        val response = chain.proceed(request)
        
        // Log response details
        Log.d(TAG, "RESPONSE: ${response.code} ${response.message}")
        
        return response
    }
}
```

## Mock Services

### MockPaymentService
Provides mock payment processing for testing and development:
```kotlin
@Singleton
class MockPaymentService @Inject constructor() {
    suspend fun startPayment(
        orderId: String,
        amount: Double,
        currency: String,
        paymentMethod: PaymentMethod,
        paymentDetails: Map<String, String>
    ): PaymentResult
    
    suspend fun verifyPayment(
        paymentId: String,
        verificationToken: String
    ): PaymentResult
    
    suspend fun getPaymentStatus(paymentId: String): PaymentResult
    
    suspend fun refundPayment(paymentId: String, amount: Double): PaymentResult
}
```

### MetalPriceDataSource
Provides mock metal price data with clear seam for IBJA integration:
```kotlin
@Singleton
class MetalPriceDataSource @Inject constructor() {
    suspend fun fetchMetalPrices(): List<MetalPrice>
    suspend fun fetchMetalPriceByType(metalType: MetalType): MetalPrice
    suspend fun fetchMetalPriceHistory(metalType: MetalType, days: Int): List<MetalPrice>
}

// Clear seam for IBJA integration
interface IBJAMetalPriceService {
    suspend fun fetchLivePrices(): List<MetalPrice>
    suspend fun fetchHistoricalPrices(metalType: MetalType, days: Int): List<MetalPrice>
    suspend fun fetchPriceByType(metalType: MetalType): MetalPrice
}
```

## Repository Implementations

### AuthRepositoryImpl
Implements authentication operations with local caching:
```kotlin
@Singleton
class AuthRepositoryImpl @Inject constructor(
    private val authService: AuthService,
    private val userDao: UserDao,
    private val userMapper: UserMapper
) : AuthRepository {
    override suspend fun login(email: String, password: String): Result<User, AuthError>
    override suspend fun register(email: String, password: String, name: String): Result<User, AuthError>
    override suspend fun logout(): Result<Unit, AuthError>
    override fun getCurrentUser(): Flow<User?>
}
```

### MetalPriceRepositoryImpl
Implements metal price operations with local caching and mock data source:
```kotlin
@Singleton
class MetalPriceRepositoryImpl @Inject constructor(
    private val metalPriceService: MetalPriceService,
    private val metalPriceDao: MetalPriceDao,
    private val metalPriceMapper: MetalPriceMapper,
    private val metalPriceDataSource: MetalPriceDataSource
) : MetalPriceRepository {
    override fun getMetalPrices(): Flow<List<MetalPrice>>
    override suspend fun getMetalPriceByType(metalType: MetalType): Result<MetalPrice, MetalPriceError>
    override suspend fun refreshMetalPrices(): Result<List<MetalPrice>, MetalPriceError>
}
```

### PaymentRepositoryImpl
Implements payment operations using MockPaymentService:
```kotlin
@Singleton
class PaymentRepositoryImpl @Inject constructor(
    private val mockPaymentService: MockPaymentService
) : PaymentRepository {
    override suspend fun startPayment(
        orderId: String,
        amount: Double,
        currency: String,
        paymentMethod: PaymentMethod,
        paymentDetails: Map<String, String>
    ): Result<PaymentResult, PaymentError>
    
    override suspend fun verifyPayment(
        paymentId: String,
        verificationToken: String
    ): Result<PaymentResult, PaymentError>
}
```

### QueryRepositoryImpl
Implements query operations with photo upload support:
```kotlin
@Singleton
class QueryRepositoryImpl @Inject constructor(
    private val queryService: QueryService,
    private val queryTicketDao: QueryTicketDao
) : QueryRepository {
    override fun getUserQueries(userId: String): Flow<List<QueryTicket>>
    override suspend fun createQuery(query: QueryTicket): Result<QueryTicket, QueryError>
    override suspend fun uploadPhoto(imageBytes: ByteArray, fileName: String): Result<String, PhotoUploadError>
}
```

### OrderRepositoryImpl
Implements order operations with comprehensive mapping:
```kotlin
@Singleton
class OrderRepositoryImpl @Inject constructor(
    private val orderService: OrderService,
    private val orderDao: OrderDao
) : OrderRepository {
    override fun getUserOrders(userId: String): Flow<List<Order>>
    override suspend fun createOrder(order: Order): Result<Order, OrderError>
    override suspend fun cancelOrder(orderId: String): Result<Order, OrderError>
}
```

## Dependency Injection

### DataModule
Provides repository implementations to the domain layer:
```kotlin
@Module
@InstallIn(SingletonComponent::class)
abstract class DataModule {
    @Binds
    @Singleton
    abstract fun bindAuthRepository(
        authRepositoryImpl: AuthRepositoryImpl
    ): AuthRepository
    
    @Binds
    @Singleton
    abstract fun bindMetalPriceRepository(
        metalPriceRepositoryImpl: MetalPriceRepositoryImpl
    ): MetalPriceRepository
    
    @Binds
    @Singleton
    abstract fun bindPaymentRepository(
        paymentRepositoryImpl: PaymentRepositoryImpl
    ): PaymentRepository
    
    // ... other repository bindings
}
```

## Key Features

- ✅ **Room Database**: Local data persistence with entities and DAOs
- ✅ **Retrofit Integration**: Remote API communication with services
- ✅ **DTOs & Mappers**: Clean data transformation between layers
- ✅ **Repository Pattern**: Concrete implementations of domain interfaces
- ✅ **HTTP Interceptors**: Authentication and logging
- ✅ **Mock Services**: Testing and development utilities
- ✅ **Error Handling**: Comprehensive error mapping
- ✅ **Dependency Injection**: Hilt integration
- ✅ **Coroutines & Flow**: Asynchronous data operations
- ✅ **Type Safety**: Strong typing throughout the data layer

## IBJA Integration

The `MetalPriceDataSource` provides a clear seam for integrating with IBJA (India Bullion & Jewellers Association) API:

1. **Current Implementation**: Uses mock data for development
2. **Future Integration**: Replace mock implementation with real IBJA API calls
3. **Interface Contract**: `IBJAMetalPriceService` defines the integration contract
4. **Seamless Transition**: No changes required in domain or presentation layers

## Testing

The data layer is designed for comprehensive testing:

- **Mock Services**: `MockPaymentService` for payment testing
- **Mock Data Source**: `MetalPriceDataSource` for price testing
- **Repository Testing**: All repositories can be tested with mock dependencies
- **Integration Testing**: Room database and Retrofit services can be tested independently
