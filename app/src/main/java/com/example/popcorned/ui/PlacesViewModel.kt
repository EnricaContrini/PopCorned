package com.example.popcorned.ui

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.popcorned.data.database.Place
import com.example.popcorned.data.repositories.MovieRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class PlaceState(val places: List<Place>)

class PlacesViewModel(
    private val repository: MovieRepository

) : ViewModel() {
    val state = repository.places.map { PlaceState(places = it) }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(),
        initialValue = PlaceState(emptyList())
    )

    fun addPlace(place: Place) = viewModelScope.launch {
        repository.upsert(place)
    }

    fun deletePlace(place: Place) = viewModelScope.launch {
        repository.delete(place)
    }

    fun updatePlace(place: Place) =
        viewModelScope.launch {
        repository.update(place)
    }

    suspend fun getPlaceById(id: Long): Place? {
        return repository.getPlaceById(id)
    }

    val allPlaces = repository.getAllPlaces().asLiveData()

}
