package com.example.myapplication.domain.model

/**
 * Type alias for Kotlin's Result class to make it clear this is for domain operations.
 * This avoids conflicts with Kotlin's built-in Result class while providing the same functionality.
 */
typealias DomainResult<T> = kotlin.Result<T>
