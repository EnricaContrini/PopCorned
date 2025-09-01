package com.example.popcorned.ui.screens.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Help
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.popcorned.data.database.Place
import com.example.popcorned.ui.composables.ImageWithPlaceholder
import com.example.popcorned.ui.composables.Size

import java.text.SimpleDateFormat
import java.util.*


import androidx.compose.material.icons.outlined.BarChart // Import for graph icon
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material.icons.outlined.EmojiEmotions
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.Movie
import androidx.compose.material.icons.outlined.MusicNote
import androidx.compose.material.icons.outlined.Psychology
import androidx.compose.material.icons.outlined.TheaterComedy
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.example.popcorned.R
import com.example.popcorned.ui.PlaceState
import com.example.popcorned.ui.PopCornedRoute

@Composable
fun HomeScreen(state: PlaceState, navController: NavHostController) {
    val moviesWatched = state.places.count { it.watch == "Watched" }

    val groupedMovie = state.places
        .sortedByDescending { normalizeDate(it.date) }
        .groupBy { normalizeDate(it.date) }
    Scaffold(
        floatingActionButton = { Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            FloatingActionButton(
                containerColor = if (isSystemInDarkTheme()) Color(0xFF5c1502) else Color(0xFFa82805),
                onClick = { navController.navigate(PopCornedRoute.Statistic.route) }
            ) {
                Icon(Icons.Outlined.BarChart, contentDescription = "Graph View")
            }

            // Add Movie Button
            FloatingActionButton(
                containerColor = if (isSystemInDarkTheme()) Color(0xFF5c1502) else Color(0xFFa82805),
                onClick = { navController.navigate(PopCornedRoute.AddMovie.route) }
            ) {
                Icon(Icons.Outlined.Add, "Add Movie")
            }
        } }
    ) { contentPadding ->
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = R.drawable.popcorn),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.White.copy(alpha = 0.5f))
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(contentPadding),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                    Card(
                        colors = if (isSystemInDarkTheme()) CardDefaults.cardColors(containerColor = Color(0xFF5c1502)) else CardDefaults.cardColors(containerColor = Color(0xFFa82805)),
                        elevation = CardDefaults.elevatedCardElevation(4.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        Text(
                            text = "Watched Movie:  $moviesWatched",
                            style = MaterialTheme.typography.titleLarge,
                            modifier = Modifier
                                .padding(16.dp)
                                .fillMaxWidth(),
                            textAlign = TextAlign.Center,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    if (groupedMovie.isNotEmpty()) {
                        LazyColumn(
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            contentPadding = PaddingValues(8.dp, 8.dp, 8.dp, 80.dp),
                        ) {
                            groupedMovie.forEach { (date, movies) ->

                                val formattedDate = formatDate(date)

                                items(movies) { item ->
                                    MovieItem(
                                        item,
                                        onClick = {
                                            navController.navigate(PopCornedRoute.MovieDetails.buildRoute(item.id.toString()))
                                        }
                                    )
                                }
                            }
                        }
                    } else {
                        NoItemsPlaceholder()
                    }
                }
            }
        }
            }




fun normalizeDate(date: String): String {
    return try {
        val format = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        val parsedDate = format.parse(date)
        SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(parsedDate)
    } catch (e: Exception) {
        date
    }
}

fun formatDate(date: String): String {
    return try {
        val format = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        val parsedDate = format.parse(date)
        SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(parsedDate)
    } catch (e: Exception) {
        date
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MovieItem(item: Place, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(55.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xfffca13f)
        )
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start
            ) {
            Icon(
                imageVector = getCategoryIcon(item.category),
                contentDescription = "Category Icon",
                tint = MaterialTheme.colorScheme.onSecondaryContainer,
                modifier = Modifier.size(24.dp)
            )
            Spacer(Modifier.width(8.dp))
            Text(
                item.title,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSecondaryContainer,
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Start
            )
            Spacer(Modifier.width(8.dp))

            Text(
                text = "${item.rating}/5",
                color = MaterialTheme.colorScheme.onSecondaryContainer,
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.End,
                modifier = Modifier.weight(1f)
            )
            Spacer(Modifier.width(4.dp))
            Icon(
                imageVector = Icons.Filled.Star,
                contentDescription = "Rating Star",
                tint = Color(0xFFFFD700),
                modifier = Modifier.size(18.dp)
            )
        }
    }
}


@Composable
fun getCategoryIcon(category: String): ImageVector {
    return when (category) {
        "Horror" -> Icons.Outlined.VisibilityOff
        "Action" -> Icons.Outlined.Bolt
        "Comedy" -> Icons.Outlined.EmojiEmotions
        "Thriller" -> Icons.Outlined.Psychology
        "Romance" -> Icons.Outlined.Favorite
        "Fantasy" -> Icons.Outlined.AutoAwesome
        "Musical" -> Icons.Outlined.MusicNote
        "Dramatic" -> Icons.Outlined.TheaterComedy
        else -> Icons.Outlined.Help // Icona di default
    }
}

@Composable
fun MovieList(items: List<Place>, onClick: (Place) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        items.forEach { item ->
            MovieItem(item = item, onClick = { onClick(item) })
            Spacer(Modifier.height(8.dp))
        }
    }
}




@Composable
fun NoItemsPlaceholder(modifier: Modifier = Modifier) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxSize()
    ) {
        Icon(
            Icons.Outlined.Movie, "Movie icon",
            modifier = Modifier
                .padding(bottom = 16.dp)
                .size(48.dp),
            tint = Color.Black
        )
        Text(
            "No Movie",
            style = MaterialTheme.typography.titleSmall,
            color = Color(0xFF000000),
            modifier = Modifier.padding(bottom = 8.dp)

        )
        Text(
            "Tap the + button to add a new movie.",
            style = MaterialTheme.typography.bodyLarge,
            color = Color(0xFF000000)
        )
    }
}

