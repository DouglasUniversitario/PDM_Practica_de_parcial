package com.pdm0126.taller1_00229020.parcial.Screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun WelcomeScreen(navigateToNext: () -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Text(
                "AndroidPedia",
                style = MaterialTheme.typography.headlineMedium
            )
        }
        item {
            Text("Cuantos sabes de android")
        }
        item {
            Spacer(
                modifier = Modifier.height(16.dp)
            )
        }
        item {
            Text("Douglas Alfaro")
        }
        item {
            Spacer(
                modifier = Modifier.height(24.dp)
            )
        }
        item {
            Button(onClick = {navigateToNext()}){
                Text("Siguiente")
            }
        }
    }
}