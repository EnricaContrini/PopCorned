package com.example.popcorned.data.database

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [Place::class, User::class], version = 7)
abstract class PopCornedDataBase : RoomDatabase() {
    abstract fun placesDAO(): PlacesDAO

    abstract fun userDAO(): UserDao
}
