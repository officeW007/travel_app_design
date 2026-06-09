package com.example.travelapp.viewmodel

import androidx.lifecycle.ViewModel
import com.example.travelapp.model.Destination
import com.example.travelapp.model.Facility
import com.example.travelapp.model.FacilityIconType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class TravelViewModel : ViewModel() {
    private val _destinations = MutableStateFlow<List<Destination>>(emptyList())
    val destinations: StateFlow<List<Destination>> = _destinations.asStateFlow()

    private val _selectedDestination = MutableStateFlow<Destination?>(null)
    val selectedDestination: StateFlow<Destination?> = _selectedDestination.asStateFlow()

    init {
        loadDestinations()
    }

    private fun loadDestinations() {
        val sampleFacilities = listOf(
            Facility("1 Heater", FacilityIconType.HEATER),
            Facility("Dinner", FacilityIconType.DINNER),
            Facility("1 Tub", FacilityIconType.TUB),
            Facility("Pool", FacilityIconType.POOL),
            Facility("WiFi", FacilityIconType.WIFI)
        )

        _destinations.value = listOf(
            Destination(
                id = 1,
                name = "Alley Palace",
                rating = 4.1,
                reviewsCount = 120,
                description = "Aspen is as close as one can get to a storybook alpine town in America. The choose-your-own-adventure possibilities—skiing, hiking, dining, shopping and more.",
                price = 199,
                imageRes = 0,
                category = "Location",
                isPopular = true,
                facilities = sampleFacilities
            ),
            Destination(
                id = 2,
                name = "Coeurdes Alpes",
                rating = 4.5,
                reviewsCount = 355,
                description = "Aspen is as close as one can get to a storybook alpine town in America. The choose-your-own-adventure possibilities—skiing, hiking, dining, shopping and more.",
                price = 199,
                imageRes = 0,
                category = "Location",
                isPopular = true,
                isRecommended = true,
                duration = "4N/5D",
                facilities = sampleFacilities
            ),
             Destination(
                id = 3,
                name = "Explore Aspen",
                rating = 4.8,
                reviewsCount = 120,
                description = "Beautiful views of Aspen and luxurious amenities for a perfect vacation.",
                price = 250,
                imageRes = 0,
                category = "Location",
                isRecommended = true,
                duration = "4N/5D",
                facilities = sampleFacilities
            ),
             Destination(
                id = 4,
                name = "Luxurious Aspen",
                rating = 4.9,
                reviewsCount = 80,
                description = "The most luxurious stay in Aspen with exclusive access to premium facilities.",
                price = 350,
                imageRes = 0,
                category = "Location",
                isRecommended = true,
                duration = "2N/3D",
                facilities = sampleFacilities
            )
        )
    }

    fun selectDestination(destination: Destination?) {
        _selectedDestination.value = destination
    }
}
