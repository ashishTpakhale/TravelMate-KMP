package com.ash.data.mappers

import com.ash.data.model.TravelListingDto
import com.ash.domain.model.TravelListing


object TravelListingMapper {
    fun toDomain(dto: TravelListingDto): TravelListing {
        return TravelListing(
            id = dto.id,
            title = dto.title,
            description = dto.description,
            location = dto.location,
            imageUrl = dto.imageUrl,
            pricePerNight = dto.pricePerNight,
            rating = dto.rating,
            amenities = dto.amenities,
            hostName = dto.hostName,
            isFavorite = dto.isFavorite
        )
    }
    fun toDomain(dto: List<TravelListingDto>): List<TravelListing> {
        return dto.map {
            toDomain(it)
        }
    }
    fun toDto(domain: TravelListing): TravelListingDto {
        return TravelListingDto(
            id = domain.id,
            title = domain.title,
            description = domain.description,
            location = domain.location,
            imageUrl = domain.imageUrl,
            pricePerNight = domain.pricePerNight,
            rating = domain.rating,
            amenities = domain.amenities,
            hostName = domain.hostName,
            isFavorite = domain.isFavorite
        )
    }
}