package com.ash.data.datasource

import com.ash.data.model.TravelListingDto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class DummyDataSource {

    private val _listing = MutableStateFlow(createDummyListings())
    val listings = _listing.asStateFlow()

    private fun createDummyListings(): List<TravelListingDto> {
        return listOf(

            TravelListingDto(
                id = "1",
                title = "Luxury Beachfront Villa",
                description = "Wake up to the sound of waves in this stunning beachfront villa. Features modern amenities, private pool.",
                location = "Maldives",
                imageUrl = "https://images.unsplash.com/photo-1499793983690-e29da59ef1c2",
                pricePerNight = 450.00,
                rating = 4.9,
                amenities = listOf("WiFi", "Pool", "Beach Access", "Kitchen", "AC"),
                hostName = "Sarah Johnson"
            ),

            TravelListingDto(
                id = "2",
                title = "Cozy Mountain Cabin",
                description = "Escape to this charming cabin nestled in the Swiss Alps. Enjoy hiking trails, stunning views, and peace.",
                location = "Swiss Alps, Switzerland",
                imageUrl = "https://images.unsplash.com/photo-1506905925346-21bda4d32df4",
                pricePerNight = 280.00,
                rating = 4.8,
                amenities = listOf("WiFi", "Fireplace", "Heating", "Mountain View", "Parking"),
                hostName = "Hans Mueller"
            ),

            TravelListingDto(
                id = "3",
                title = "Modern City Loft",
                description = "Stylish loft in the heart of the city with skyline views and walking distance to attractions.",
                location = "New York, USA",
                imageUrl = "https://images.unsplash.com/photo-1502672260266-1c1ef2d93688",
                pricePerNight = 320.00,
                rating = 4.7,
                amenities = listOf("WiFi", "Gym", "Elevator", "City View", "Workspace"),
                hostName = "Emily Carter"
            )

        )
    }
}