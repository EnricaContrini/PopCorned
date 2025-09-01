package com.example.popcorned.ui.screens.moviedetails

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CarCrash
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.EmojiEmotions
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.Help
import androidx.compose.material.icons.outlined.MusicNote
import androidx.compose.material.icons.outlined.Psychology
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.popcorned.data.database.Place
import com.example.popcorned.ui.PopCornedRoute
import com.example.popcorned.ui.PlacesViewModel
import com.example.popcorned.ui.composables.ImageWithPlaceholder
import com.example.popcorned.ui.composables.Size
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Composable
fun MovieDetailsScreen(place: Place, navController: NavController, viewModel: PlacesViewModel) {
    val ctx = LocalContext.current

    // Funzione per condividere i dettagli
    fun shareDetails() {
        val sendIntent = Intent().apply {
            action = Intent.ACTION_SEND
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, place.name)
        }
        val shareIntent = Intent.createChooser(sendIntent, "Share movie")
        if (shareIntent.resolveActivity(ctx.packageManager) != null) {
            ctx.startActivity(shareIntent)
        }
    }

    // Funzione per eliminare un film
    fun deleteDetails(place: Place, navController: NavController, viewModel: PlacesViewModel) {
        CoroutineScope(Dispatchers.Main).launch {
            try {
                viewModel.deletePlace(place)
                Toast.makeText(ctx, "Movie deleted", Toast.LENGTH_SHORT).show()
                navController.navigate(PopCornedRoute.Home.route)
            } catch (e: Exception) {
                Toast.makeText(ctx, "Error", Toast.LENGTH_SHORT).show()
            }
        }
    }

    //funzione per modificare un film
    fun updatePlace(place: Place, navController: NavController, viewModel: PlacesViewModel){

    }

    Scaffold(
        floatingActionButton = {
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Pulsante per condividere
                FloatingActionButton(
                    containerColor = if (isSystemInDarkTheme()) Color(0xFF5c1502) else Color(0xFFa82805),
                    contentColor = Color.Black,
                    onClick = ::shareDetails
                ) {
                    Icon(Icons.Outlined.Share, "Share Movie")
                }
                //pulsante per modificare
                FloatingActionButton(
                    containerColor = if (isSystemInDarkTheme()) Color(0xFF5c1502) else Color(0xFFa82805),
                    contentColor = Color.Black,
                    onClick = {
                        navController.navigate(PopCornedRoute.Edit.buildRoute(place.id.toLong()))
                    }
                ) {
                    Icon(Icons.Outlined.Edit, "Edit Movie")
                }


                // Pulsante per eliminare
                FloatingActionButton(
                    containerColor = if (isSystemInDarkTheme()) Color(0xFF5c1502) else Color(0xFFa82805),
                    contentColor = Color.Black,
                    onClick = { deleteDetails(place, navController, viewModel) }
                ) {
                    Icon(Icons.Outlined.Delete, "Delete Movie")
                }
            }
        },
    ) { contentPadding ->
        // Layout dei dettagli del film
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .padding(contentPadding)
                .padding(12.dp)
                .fillMaxSize()
        ) {
            Spacer(Modifier.size(16.dp))
            Text(
                text = "Title: ${place.title}",
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                style = MaterialTheme.typography.headlineLarge
            )
            Text(
                text = "Date: ${place.date}",
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                text = "Location: ${place.name}",
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                style = MaterialTheme.typography.bodyLarge
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Category: ${place.category}",
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    style = MaterialTheme.typography.bodyLarge
                )
                Icon(
                    imageVector = getCategoryIcon(place.category),
                    contentDescription = "Category Icon",
                    tint = MaterialTheme.colorScheme.onSecondaryContainer,
                    modifier = Modifier.size(24.dp)
                )
            }

            Text(
                text = "Description: ${place.description}",
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                style = MaterialTheme.typography.bodyLarge
            )

            Text(
                text = "Watched: ${place.watch}",
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                style = MaterialTheme.typography.bodyLarge
            )


            Spacer(Modifier.size(20.dp))
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                val imageUri = Uri.parse(place.imageUri)
                ImageWithPlaceholder(imageUri, Size.Lg)
            }
        }
    }
}

@Composable
fun getCategoryIcon(category: String): ImageVector {
    return when (category) {
        "Horror" -> Icons.Outlined.VisibilityOff
        "Comedy" -> Icons.Outlined.EmojiEmotions
        "Action" -> Icons.Outlined.CarCrash
        "Romance" -> Icons.Outlined.Favorite
        "Fantasy" -> Icons.Outlined.Star
        "Musical" -> Icons.Outlined.MusicNote
        "Thriller" -> Icons.Outlined.Psychology
        else -> Icons.Outlined.Help
    }
}
