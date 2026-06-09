package com.example.travelapp.model

data class Destination(
    val id: Int,
    val name: String,
    val rating: Double,
    val reviewsCount: Int,
    val description: String,
    val price: Int,
    val imageRes: Int,
    val category: String,
    val isPopular: Boolean = false,
    val isRecommended: Boolean = false,
    val duration: String? = null,
    val facilities: List<Facility> = emptyList()
)

data class Facility(
    val name: String,
    val iconType: FacilityIconType
)

enum class FacilityIconType {
    HEATER, DINNER, TUB, POOL, WIFI
}
