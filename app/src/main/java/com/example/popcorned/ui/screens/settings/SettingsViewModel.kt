package com.example.popcorned.ui.screens.settings

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.popcorned.data.repositories.SettingsRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

// Stato che contiene tutti i dati dell'utente
data class SettingsState(
    val username: String,
    val firstName: String,
    val lastName: String,
    val email: String,
    val phone: String
)

class SettingsViewModel(
    private val repository: SettingsRepository
) : ViewModel() {

    var state by mutableStateOf(SettingsState("", "", "", "", ""))
        private set

    init {
        // Caricare i dati iniziali dal repository
        viewModelScope.launch {
            state = SettingsState(
                username = repository.username.first(),
                firstName = repository.firstName.first(),
                lastName = repository.lastName.first(),
                email = repository.email.first(),
                phone = repository.phone.first()
            )
        }
    }

    // Metodi per aggiornare i valori nel DataStore e nello stato
    fun setUsername(value: String) {
        updateState(state.copy(username = value))
        viewModelScope.launch { repository.setUsername(value) }
    }

    fun setFirstName(value: String) {
        updateState(state.copy(firstName = value))
        viewModelScope.launch { repository.setFirstName(value) }
    }

    fun setLastName(value: String) {
        updateState(state.copy(lastName = value))
        viewModelScope.launch { repository.setLastName(value) }
    }

    fun setEmail(value: String) {
        updateState(state.copy(email = value))
        viewModelScope.launch { repository.setEmail(value) }
    }

    fun setPhone(value: String) {
        updateState(state.copy(phone = value))
        viewModelScope.launch { repository.setPhone(value) }
    }

    // Funzione di utilità per aggiornare lo stato
    private fun updateState(newState: SettingsState) {
        state = newState
    }
}
