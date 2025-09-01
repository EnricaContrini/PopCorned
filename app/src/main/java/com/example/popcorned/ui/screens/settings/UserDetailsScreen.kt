package com.example.popcorned.ui.screens.settings

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.popcorned.data.database.User

@Composable
fun UserDetailsScreen(
    user: User,
    navController: NavController,
    viewModel: SettingsViewModel,
    username: String,
    firstName: String,
    lastName: String,
    email: String,
    phone: String

) {
    val ctx = LocalContext.current



    fun editUserDetails(user: User, navController: NavController) {
        // Navigare alla schermata di modifica
        navController.navigate("edit_user_details_route")
    }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                containerColor = if (isSystemInDarkTheme()) Color(0xFF5c1502) else Color(0xFFa82805),
                contentColor = Color.Black,
                onClick = { editUserDetails(user, navController) }
            ) {
                Icon(Icons.Outlined.Edit, "Edit user details")
            }
        },
    ) { contentPadding ->
        //dettagli dell'utente
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .padding(contentPadding)
                .padding(12.dp)
                .fillMaxSize()
        ) {
            Spacer(Modifier.size(16.dp))
            Text(
                text = "Username: ${user.username}",
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                style = MaterialTheme.typography.headlineMedium
            )
            Text(
                text = "First Name: ${user.firstName}",
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                style = MaterialTheme.typography.bodyLarge
            )

            Text(
                text = "Last Name: ${user.lastName}",
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                style = MaterialTheme.typography.bodyLarge
            )

            Text(
                text = "Email: ${user.email}",
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                style = MaterialTheme.typography.bodyLarge
            )

            Text(
                text = "Phone: ${user.phone}",
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}
