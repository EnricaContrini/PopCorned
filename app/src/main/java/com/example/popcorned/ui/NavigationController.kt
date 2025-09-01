package com.example.popcorned.ui

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NamedNavArgument
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.popcorned.data.database.Place
import com.example.popcorned.ui.screens.addmovie.AddMovieViewModel
import com.example.popcorned.ui.screens.home.HomeScreen
import com.example.popcorned.ui.screens.settings.SettingsScreen
import com.example.popcorned.ui.screens.settings.SettingsViewModel
import com.example.popcorned.ui.screens.statistic.StatisticScreen
import com.example.popcorned.ui.screens.statistic.StatisticViewModel
import org.koin.androidx.compose.koinViewModel
import com.example.popcorned.ui.screens.addmovie.AddMovieScreen
import com.example.popcorned.ui.screens.editMovie.EditMovieScreen
import com.example.popcorned.ui.screens.moviedetails.MovieDetailsScreen
import com.example.popcorned.ui.screens.settings.UserDetailsScreen

sealed class PopCornedRoute(
    val route: String,
    val title: String,
    val arguments: List<NamedNavArgument> = emptyList()
) {
    data object Home : PopCornedRoute("home", "PopCorned")
    data object MovieDetails : PopCornedRoute(
        "movie/{movieId}",
        "Details",
        listOf(navArgument("movieId") { type = NavType.StringType })
    ) {
        fun buildRoute(movieId: String) = "movie/$movieId"
    }
    data object AddMovie : PopCornedRoute("movie/add", "Add Movie")
    data object Settings : PopCornedRoute("settings", "Settings")
    data object Statistic : PopCornedRoute("statistic", "Statistic")
    data object Edit : PopCornedRoute(
        "movie/edit/{placeId}",
        "Edit Movie",
        listOf(navArgument("placeId") { type = NavType.LongType })
    ) {
        fun buildRoute(placeId: Long) = "movie/edit/$placeId"
    }
       /* data object UserDetails : PopCornedRoute(

        "userDetails/{username}/{firstName}/{lastName}/{email}/{phone}",
        "User Details",
        listOf(
            navArgument("username") { type = NavType.StringType },
            navArgument("firstName") { type = NavType.StringType },
            navArgument("lastName") { type = NavType.StringType },
            navArgument("email") { type = NavType.StringType },
            navArgument("phone") { type = NavType.StringType }
        )
    ) {
        fun buildRoute(username: String, firstName: String, lastName: String, email: String, phone: String): String {
            return "userDetails/$username/$firstName/$lastName/$email/$phone"
        }
    }*/



    companion object {
        val routes = setOf(Home, MovieDetails, AddMovie, Settings, Statistic/*, UserDetails*/)
    }
}

@Composable
fun PopCornedNavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    val placesVm = koinViewModel<PlacesViewModel>()
    val placesState by placesVm.state.collectAsStateWithLifecycle()

    NavHost(
        navController = navController,
        startDestination = PopCornedRoute.Home.route,
        modifier = modifier
    ) {
        with(PopCornedRoute.Home) {
            composable(route) {
                HomeScreen(placesState, navController)
            }
        }
        with(PopCornedRoute.MovieDetails) {
            composable(route, arguments
            ) { backStackEntry ->
                // Recupera l'ID dalla route dinamica
                val movieIdString = backStackEntry.arguments?.getString("movieId")
                val movieId = movieIdString?.toIntOrNull()
                if (movieId != null) {
                    val place = placesState.places.find { it.id == movieId }
                    if (place != null) {
                        MovieDetailsScreen(place, navController, placesVm)
                    }

                } else {
                    Toast.makeText(LocalContext.current, "ID non valido", Toast.LENGTH_SHORT).show()
                }
            }
        }
        with(PopCornedRoute.Edit) {
            composable(route, arguments) { backStackEntry ->
                val placeId = backStackEntry.arguments!!.getLong("placeId")

                // Recupera il Place dal tuo ViewModel
                val place = placesState.places.find { it.id.toLong() == placeId }

                place?.let { p ->

                    val addMovieVm = koinViewModel<AddMovieViewModel>()
                    val state by addMovieVm.state.collectAsStateWithLifecycle()
                    val actions = addMovieVm.actions


                    LaunchedEffect(p.id) {
                        actions.setTitle(p.title)
                        actions.setDate(p.date)
                        actions.setDestination(p.name)
                        actions.setCategory(p.category)
                        actions.setDescription(p.description)
                        actions.setWatch(p.watch)
                        actions.setRating(p.rating)
                        actions.setImageUri(android.net.Uri.parse(p.imageUri))
                    }


                    AddMovieScreen(
                        state = state,
                        actions = actions,
                        onSubmit = {
                            placesVm.updatePlace(
                                p.copy(
                                    title = state.title,
                                    date = state.date,
                                    name = state.destination,
                                    description = state.description,
                                    category = state.category,
                                    watch = state.watch,
                                    rating = state.rating,
                                    imageUri = state.imageUri.toString()
                                )
                            )
                            navController.navigateUp()
                        },
                        navController = navController
                    )
                }
            }
        }

        with(PopCornedRoute.AddMovie) {
            composable(route) {
                val addMovieVm = koinViewModel<AddMovieViewModel>()
                val state by addMovieVm.state.collectAsStateWithLifecycle()
                AddMovieScreen(
                    state = state,
                    actions = addMovieVm.actions,
                    onSubmit = { placesVm.addPlace(state.toPlace()) },
                    navController = navController
                )
            }
        }

        with(PopCornedRoute.Settings) {
            composable(route) {
                val settingsVm = koinViewModel<SettingsViewModel>()

                SettingsScreen(
                    navController = navController,
                    state = settingsVm.state,
                    setUsername = settingsVm::setUsername,
                    setFirstName = settingsVm::setFirstName,
                    setLastName = settingsVm::setLastName,
                    setEmail = settingsVm::setEmail,
                    setPhone = settingsVm::setPhone
                )
            }
        }


       /* with(PopCornedRoute.UserDetails) {
            composable(route, arguments) { backStackEntry ->
                // Recupera i parametri dalla route
                val username = backStackEntry.arguments?.getString("username") ?: ""
                val firstName = backStackEntry.arguments?.getString("firstName") ?: ""
                val lastName = backStackEntry.arguments?.getString("lastName") ?: ""
                val email = backStackEntry.arguments?.getString("email") ?: ""
                val phone = backStackEntry.arguments?.getString("phone") ?: ""

                // Passa i parametri al composable UserDetailsScreen
               /*UserDetailsScreen(
                    navController = navController,
                    username = username,
                    firstName = firstName,
                    lastName = lastName,
                    email = email,
                    phone = phone
                )*/
            }
        }*/

        with(PopCornedRoute.Statistic) {
            composable(route) {
                val statisticVm = koinViewModel<StatisticViewModel>()
                val state by statisticVm.places.collectAsStateWithLifecycle()
                StatisticScreen(state = state, navController = navController)
            }
        }
    }
}
