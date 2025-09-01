package com.example.myapplication.data.mapper

import com.example.myapplication.data.local.entity.UserEntity
import com.example.myapplication.data.remote.dto.UserDto
import com.example.myapplication.domain.model.User

object UserMapper {
    
    fun mapToDomain(entity: UserEntity): User {
        return User(
            id = entity.id,
            email = entity.email,
            name = entity.name,
            phoneNumber = entity.phoneNumber,
            profileImageUrl = entity.profileImageUrl,
            isEmailVerified = entity.isEmailVerified,
            createdAt = entity.createdAt,
            updatedAt = entity.updatedAt
        )
    }
    
    fun mapToEntity(domain: User): UserEntity {
        return UserEntity(
            id = domain.id,
            email = domain.email,
            name = domain.name,
            phoneNumber = domain.phoneNumber,
            profileImageUrl = domain.profileImageUrl,
            isEmailVerified = domain.isEmailVerified,
            createdAt = domain.createdAt,
            updatedAt = domain.updatedAt
        )
    }
    
    fun mapToDomain(dto: UserDto): User {
        return User(
            id = dto.id,
            email = dto.email,
            name = dto.name,
            phoneNumber = dto.phoneNumber,
            profileImageUrl = dto.profileImageUrl,
            isEmailVerified = dto.isEmailVerified,
            createdAt = dto.createdAt,
            updatedAt = dto.updatedAt
        )
    }
    
    fun mapToDto(domain: User): UserDto {
        return UserDto(
            id = domain.id,
            email = domain.email,
            name = domain.name,
            phoneNumber = domain.phoneNumber,
            profileImageUrl = domain.profileImageUrl,
            isEmailVerified = domain.isEmailVerified,
            createdAt = domain.createdAt,
            updatedAt = domain.updatedAt
        )
    }
}
