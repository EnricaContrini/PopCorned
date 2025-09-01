package com.example.popcorned.ui.screens.settings

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@Composable
fun SettingsScreen(
    navController: NavHostController,
    state: SettingsState,
    setUsername: (String) -> Unit,
    setFirstName: (String) -> Unit,
    setLastName: (String) -> Unit,
    setEmail: (String) -> Unit,
    setPhone: (String) -> Unit
) {
    val context = LocalContext.current


    var savedData by remember { mutableStateOf<SettingsState?>(null) }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Header
        Text(
            text = "Registration",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Username Input
        OutlinedTextField(
            value = state.username,
            onValueChange = { setUsername(it) },
            label = { Text("Username") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = {
                Icon(Icons.Default.AccountCircle, contentDescription = "Username Icon")
            }
        )

        // First Name Input
        OutlinedTextField(
            value = state.firstName,
            onValueChange = { setFirstName(it) },
            label = { Text("First Name") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = {
                Icon(Icons.Default.Person, contentDescription = "First Name Icon")
            }
        )

        // Last Name Input
        OutlinedTextField(
            value = state.lastName,
            onValueChange = { setLastName(it) },
            label = { Text("Last Name") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = {
                Icon(Icons.Default.Person, contentDescription = "Last Name Icon")
            }
        )

        // Email Input
        OutlinedTextField(
            value = state.email,
            onValueChange = { setEmail(it) },
            label = { Text("Email") },
            singleLine = true,
            keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Email),
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = {
                Icon(Icons.Default.Email, contentDescription = "Email Icon")
            }
        )

        // Phone Input
        OutlinedTextField(
            value = state.phone,
            onValueChange = { setPhone(it) },
            label = { Text("Phone") },
            singleLine = true,
            keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Phone),
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = {
                Icon(Icons.Default.Phone, contentDescription = "Phone Icon")
            }
        )

        Button(
            onClick = {
                if (state.username.isNotEmpty() && state.firstName.isNotEmpty() && state.lastName.isNotEmpty() &&
                    state.email.isNotEmpty() && state.phone.isNotEmpty()) {

                    // Save the data and navigate
                    savedData = state
                    //navController.navigateUp()
                    Toast.makeText(context, "User Saved!", Toast.LENGTH_SHORT).show()

                    // Svuota i campi dopo il salvataggio
                    setUsername("")
                    setFirstName("")
                    setLastName("")
                    setEmail("")
                    setPhone("")
                } else {
                    Toast.makeText(context, "Please fill out all fields", Toast.LENGTH_SHORT).show()
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFedd5d4)),
            enabled = state.username.isNotEmpty() && state.firstName.isNotEmpty() && state.lastName.isNotEmpty() && state.email.isNotEmpty() && state.phone.isNotEmpty()
        ) {
            Text("Save Settings", color = Color.Black)
        }

        // Display saved data below the button
        savedData?.let { data ->
            Spacer(modifier = Modifier.size(24.dp))

            // Display the saved user data
            Text(text = "Username: ${data.username}", style = MaterialTheme.typography.titleMedium)
        }
    }
}
