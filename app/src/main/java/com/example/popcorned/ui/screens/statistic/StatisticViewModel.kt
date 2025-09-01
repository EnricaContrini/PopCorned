package com.example.popcorned.ui.screens.statistic

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.popcorned.data.database.Place
import com.example.popcorned.data.repositories.MovieRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class StatisticViewModel(private val repository: MovieRepository) : ViewModel() {
    private val _places = MutableStateFlow<List<Place>>(emptyList())
    val places: StateFlow<List<Place>> get() = _places

    init {
        loadPlaces()
    }

    fun loadPlaces() {
        viewModelScope.launch {
            repository.places.collect { placeList ->
                _places.value = placeList
            }
        }
    }

    fun getMovieByCategory(): Map<String, Double> {
        return _places.value.groupBy { it.category }
            .mapValues { entry -> entry.value.sumOf { it.rating } }
    }
}
