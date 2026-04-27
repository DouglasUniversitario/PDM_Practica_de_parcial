package com.pdm0126.taller1_00229020.parcial.Screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun EndScreen(navigateBack: () -> Unit ) {
    LazyRow(
        modifier = Modifier.fillMaxSize(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ){
        item {
            Text("Pasaste de Pantalla!")
        }
        item {
            Button(onClick = {navigateBack()}) {
                Text("Pa tras")
            }
        }
    }
}