package com.example.e_court.pages

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.e_court.R

@Composable
fun FirstViewScreen(navController: NavController) {
    val nid = "" // later replace with SharedPreferences

    // Auto redirect if logged in
    LaunchedEffect(nid) {
        if (nid.isNotEmpty()) {
            navController.navigate("profile") {
                popUpTo("firstview") { inclusive = true }
            }
        }
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.courtimg),
            contentDescription = "Court Background",
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
        )
        Text("ই-কোর্ট: ডিজিটাল বিচার প্ল্যাটফর্ম")
        Text("দ্রুত, সহজ, এবং স্বচ্ছ বিচার, অনলাইনে।")

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = { navController.navigate("login") }) {
            Text("Login")
        }
        Spacer(modifier = Modifier.height(20.dp))
        Button(onClick = { navController.navigate("landing") }) {
            Text("See More")
        }
    }
}
