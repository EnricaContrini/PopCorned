package com.example.popcorned.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import androidx.room.Delete
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow


@Dao
interface UserDao {

    // Inserisce un nuovo utente
    @Insert
    suspend fun insertUser(user: User)

    // Ottieni un utente per ID
    @Query("SELECT * FROM users WHERE id = :userId LIMIT 1")
    suspend fun getUserById(userId: Long): User?

    // Aggiorna un utente esistente
    @Update
    suspend fun updateUser(user: User)

    // Ottieni tutti gli utenti
    @Query("SELECT * FROM users")
    fun getAllUsers(): Flow<List<User>>
}

