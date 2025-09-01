package com.example.popcorned.ui.screens.editMovie

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.NavHostController
import com.example.popcorned.data.database.Place
import com.example.popcorned.ui.screens.addmovie.AddMovieActions
import com.example.popcorned.ui.screens.addmovie.AddMovieScreen
import com.example.popcorned.ui.screens.addmovie.AddMovieState

@Composable
fun EditMovieScreen(
    place: Place,
    state: AddMovieState,
    actions: AddMovieActions,
    onSubmit: () -> Unit,
    navController: NavHostController
) {
    // Qui setti i valori iniziali
    LaunchedEffect(Unit) {
        actions.setTitle(place.title)
        actions.setDate(place.date)
        actions.setDestination(place.name)
        actions.setCategory(place.category)
        actions.setDescription(place.description)
        actions.setWatch(place.watch)
        actions.setRating(place.rating)
        actions.setImageUri(Uri.parse(place.imageUri))
    }

    // Riusi tutto il layout di AddMovieScreen
    AddMovieScreen(state, actions, onSubmit, navController)

}