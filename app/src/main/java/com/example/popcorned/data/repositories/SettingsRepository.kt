package com.example.popcorned.data.repositories

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class SettingsRepository(private val dataStore: DataStore<Preferences>) {

    companion object {
        private val USERNAME_KEY = stringPreferencesKey("username")
        private val FIRST_NAME_KEY = stringPreferencesKey("first_name")
        private val LAST_NAME_KEY = stringPreferencesKey("last_name")
        private val EMAIL_KEY = stringPreferencesKey("email")
        private val PHONE_KEY = stringPreferencesKey("phone")
    }

    // Flussi per ottenere i valori salvati
    val username: Flow<String> = dataStore.data.map { it[USERNAME_KEY] ?: "" }
    val firstName: Flow<String> = dataStore.data.map { it[FIRST_NAME_KEY] ?: "" }
    val lastName: Flow<String> = dataStore.data.map { it[LAST_NAME_KEY] ?: "" }
    val email: Flow<String> = dataStore.data.map { it[EMAIL_KEY] ?: "" }
    val phone: Flow<String> = dataStore.data.map { it[PHONE_KEY] ?: "" }

    // Funzioni per impostare i valori singolarmente
    suspend fun setUsername(value: String) = dataStore.edit { it[USERNAME_KEY] = value }
    suspend fun setFirstName(value: String) = dataStore.edit { it[FIRST_NAME_KEY] = value }
    suspend fun setLastName(value: String) = dataStore.edit { it[LAST_NAME_KEY] = value }
    suspend fun setEmail(value: String) = dataStore.edit { it[EMAIL_KEY] = value }
    suspend fun setPhone(value: String) = dataStore.edit { it[PHONE_KEY] = value }

    // Funzione per impostare tutti i dati utente contemporaneamente
    suspend fun setUserData(username: String, firstName: String, lastName: String, email: String, phone: String) {
        dataStore.edit {
            it[USERNAME_KEY] = username
            it[FIRST_NAME_KEY] = firstName
            it[LAST_NAME_KEY] = lastName
            it[EMAIL_KEY] = email
            it[PHONE_KEY] = phone
        }
    }

    // Funzione per cancellare tutti i dati dell'utente
    suspend fun clearUserData() {
        dataStore.edit {
            it.remove(USERNAME_KEY)
            it.remove(FIRST_NAME_KEY)
            it.remove(LAST_NAME_KEY)
            it.remove(EMAIL_KEY)
            it.remove(PHONE_KEY)
        }
    }
}
