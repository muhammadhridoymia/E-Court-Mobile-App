
package com.example.e_court.pages

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun LoginScreen(navController: NavController) {
    var nid by remember { mutableStateOf("") }

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp)) {

        Text("Login to E-Court")

        Spacer(Modifier.height(20.dp))

        OutlinedTextField(
            value = nid,
            onValueChange = { nid = it },
            label = { Text("Enter NID") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = {
                if (nid.isNotEmpty()) {
                    // later save to SharedPreferences
                    navController.navigate("profile") {
                        popUpTo("firstview") { inclusive = true }
                    }
                }
            }
        ) {
            Text("Login")
        }
    }
}
