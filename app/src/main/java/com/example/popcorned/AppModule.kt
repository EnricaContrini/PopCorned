package com.example.popcorned

import android.content.Context
import androidx.datastore.preferences.preferencesDataStore
import androidx.room.Room
import com.example.popcorned.data.database.PopCornedDataBase
import com.example.popcorned.data.remote.OSMDataSource
import com.example.popcorned.data.repositories.MovieRepository
import com.example.popcorned.data.repositories.SettingsRepository
import com.example.popcorned.ui.PlacesViewModel
import com.example.popcorned.ui.screens.addmovie.AddMovieViewModel
import com.example.popcorned.ui.screens.settings.SettingsViewModel
import com.example.popcorned.ui.screens.statistic.StatisticViewModel
import com.example.popcorned.utils.LocationService
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val Context.dataStore by preferencesDataStore("settings")

val appModule = module {
    single { get<Context>().dataStore }

    single {
        Room.databaseBuilder(
            get(),
            PopCornedDataBase::class.java,
            "popcorned"
        )
            .fallbackToDestructiveMigration()
            .build()
    }

    single {
        HttpClient {
            install(ContentNegotiation) {
                json(Json {
                    ignoreUnknownKeys = true
                })
            }
        }
    }

    single { OSMDataSource(get()) }

    single { LocationService(get()) }

    single { SettingsRepository(get()) }

    single {
        MovieRepository(
            get<PopCornedDataBase>().placesDAO(),
            get<Context>().applicationContext.contentResolver
        )
    }

    viewModel { AddMovieViewModel() }

    viewModel { SettingsViewModel(get()) }

    viewModel { PlacesViewModel(get()) }

    viewModel { StatisticViewModel(get()) }

}
