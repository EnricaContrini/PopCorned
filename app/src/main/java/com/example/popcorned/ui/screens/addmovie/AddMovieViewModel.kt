package com.example.popcorned.ui.screens.addmovie

import android.net.Uri
import androidx.lifecycle.ViewModel
import com.example.popcorned.data.database.Place
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class AddMovieState(
    val title : String = "",
    val destination: String = "",
    val date: String = "",
    val description: String = "",
    val imageUri: Uri = Uri.EMPTY,
    val rating: Double = 0.0,
    val category: String = "",
    val watch: String = "",

val showLocationDisabledAlert: Boolean = false,
    val showLocationPermissionDeniedAlert: Boolean = false,
    val showLocationPermissionPermanentlyDeniedSnackbar: Boolean = false,
    val showNoInternetConnectivitySnackbar: Boolean = false
) {
    val canSubmit get() = title.isNotBlank() && category.isNotBlank()  && watch.isNotBlank()

    fun toPlace() = Place(
        name = destination,
        description =  description,
        date = date,
        imageUri = imageUri.toString(),
        category = category,
        rating = rating,
        watch = watch,
        title = title,
        position = description
    )
}

interface AddMovieActions {
    fun setDestination(destination: String)
    fun setDate(date: String)
    fun setDescription(description: String)
    fun setImageUri(imageUri: Uri)
    fun setCategory(cat: String)
    fun setTitle(title: String)
    fun setWatch(watch: String)
    fun setRating(rating: Double)

    fun setShowLocationDisabledAlert(show: Boolean)
    fun setShowLocationPermissionDeniedAlert(show: Boolean)
    fun setShowLocationPermissionPermanentlyDeniedSnackbar(show: Boolean)
    fun setShowNoInternetConnectivitySnackbar(show: Boolean)
}

class AddMovieViewModel : ViewModel() {
    private val _state = MutableStateFlow(AddMovieState())
    val state = _state.asStateFlow()

    val actions = object : AddMovieActions {

        override fun setRating(rating: Double) {
            _state.update { it.copy(rating = rating) }
        }
        override fun setWatch(watch: String) {
            _state.update { it.copy(watch= watch) }
        }

        override fun setTitle(title: String) {
            _state.update { it.copy(title = title) }
        }

        override fun setDestination(destination: String) =
            _state.update { it.copy(destination = destination) }

        override fun setCategory(cat: String) =
            _state.update { it.copy(category = cat) }

        override fun setDate(date: String) =
            _state.update { it.copy(date = date) }

        override fun setDescription(description: String) =
            _state.update { it.copy(description = description) }

        override fun setImageUri(imageUri: Uri) =
            _state.update { it.copy(imageUri = imageUri) }

        override fun setShowLocationDisabledAlert(show: Boolean) =
            _state.update { it.copy(showLocationDisabledAlert = show) }

        override fun setShowLocationPermissionDeniedAlert(show: Boolean) =
            _state.update { it.copy(showLocationPermissionDeniedAlert = show) }

        override fun setShowLocationPermissionPermanentlyDeniedSnackbar(show: Boolean) =
            _state.update { it.copy(showLocationPermissionPermanentlyDeniedSnackbar = show) }

        override fun setShowNoInternetConnectivitySnackbar(show: Boolean) =
            _state.update { it.copy(showNoInternetConnectivitySnackbar = show) }

    }
}
