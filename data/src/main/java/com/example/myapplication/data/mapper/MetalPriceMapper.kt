package com.example.myapplication.data.mapper

import com.example.myapplication.data.local.entity.MetalPriceEntity
import com.example.myapplication.data.remote.dto.MetalPriceDto
import com.example.myapplication.domain.model.MetalPrice
import com.example.myapplication.domain.model.MetalType

object MetalPriceMapper {
    
    fun mapToDomain(entity: MetalPriceEntity): MetalPrice {
        return MetalPrice(
            id = entity.id,
            metalType = MetalType.valueOf(entity.metalType),
            price = entity.price,
            currency = entity.currency,
            unit = entity.unit,
            lastUpdated = entity.lastUpdated,
            source = entity.source
        )
    }
    
    fun mapToEntity(domain: MetalPrice): MetalPriceEntity {
        return MetalPriceEntity(
            id = domain.id,
            metalType = domain.metalType.name,
            price = domain.price,
            currency = domain.currency,
            unit = domain.unit,
            lastUpdated = domain.lastUpdated,
            source = domain.source
        )
    }
    
    fun mapToDomain(dto: MetalPriceDto): MetalPrice {
        return MetalPrice(
            id = dto.id,
            metalType = MetalType.valueOf(dto.metalType),
            price = dto.price,
            currency = dto.currency,
            unit = dto.unit,
            lastUpdated = dto.lastUpdated,
            source = dto.source
        )
    }
    
    fun mapToDto(domain: MetalPrice): MetalPriceDto {
        return MetalPriceDto(
            id = domain.id,
            metalType = domain.metalType.name,
            price = domain.price,
            currency = domain.currency,
            unit = domain.unit,
            lastUpdated = domain.lastUpdated,
            source = domain.source
        )
    }
}
