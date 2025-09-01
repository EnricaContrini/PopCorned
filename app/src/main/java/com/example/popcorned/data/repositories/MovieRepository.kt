package com.example.popcorned.data.repositories

import android.content.ContentResolver
import android.net.Uri
import com.example.camera.utils.saveImageToStorage
import com.example.popcorned.data.database.Place
import com.example.popcorned.data.database.PlacesDAO
import kotlinx.coroutines.flow.Flow

class MovieRepository(
    private val placesDAO: PlacesDAO,
    private val contentResolver: ContentResolver
) {
    val places: Flow<List<Place>> = placesDAO.getAll()

    suspend fun upsert(place: Place) {
        if (place.imageUri?.isNotEmpty() == true) {
            val imageUri = saveImageToStorage(
                Uri.parse(place.imageUri),
                contentResolver,
                "PopCorned_Place${place.name}"
            )
            placesDAO.upsert(place.copy(imageUri = imageUri.toString()))
        } else {
            placesDAO.upsert(place)
        }
    }

    suspend fun delete(place: Place) = placesDAO.delete(place)

    suspend fun  update(place: Place) {
        placesDAO.update(place)
    }

    suspend fun getPlaceById(id: Long): Place? {
        return placesDAO.getPlaceById(id)
    }

    fun getAllPlaces(): Flow<List<Place>> = placesDAO.getAll()
}
