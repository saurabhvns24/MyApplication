package com.example.myapplication.domain.error

sealed class AuthError : Exception() {
    object InvalidCredentials : AuthError()
    object UserNotFound : AuthError()
    object EmailAlreadyExists : AuthError()
    object WeakPassword : AuthError()
    object InvalidEmail : AuthError()
    object NetworkError : AuthError()
    object ServerError : AuthError()
    object UnknownError : AuthError()
}

sealed class QueryError : Exception() {
    object InvalidQueryData : QueryError()
    object QueryNotFound : QueryError()
    object UnauthorizedAccess : QueryError()
    object NetworkError : QueryError()
    object ServerError : QueryError()
    object UnknownError : QueryError()
}

sealed class OrderError : Exception() {
    object InvalidOrderData : OrderError()
    object OrderNotFound : OrderError()
    object InsufficientStock : OrderError()
    object InvalidAddress : OrderError()
    object NetworkError : OrderError()
    object ServerError : OrderError()
    object UnknownError : OrderError()
}

sealed class PaymentError : Exception() {
    object InvalidPaymentData : PaymentError()
    object PaymentFailed : PaymentError()
    object InsufficientFunds : PaymentError()
    object InvalidCard : PaymentError()
    object NetworkError : PaymentError()
    object ServerError : PaymentError()
    object UnknownError : PaymentError()
}

sealed class MetalPriceError : Exception() {
    object PriceNotFound : MetalPriceError()
    object InvalidMetalType : MetalPriceError()
    object NetworkError : MetalPriceError()
    object ServerError : MetalPriceError()
    object UnknownError : MetalPriceError()
}

sealed class PhotoUploadError : Exception() {
    object InvalidImage : PhotoUploadError()
    object FileTooLarge : PhotoUploadError()
    object UploadFailed : PhotoUploadError()
    object NetworkError : PhotoUploadError()
    object ServerError : PhotoUploadError()
    object UnknownError : PhotoUploadError()
}
