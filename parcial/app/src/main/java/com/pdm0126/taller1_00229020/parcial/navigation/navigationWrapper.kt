package com.pdm0126.taller1_00229020.parcial.navigation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.pdm0126.taller1_00229020.parcial.Screens.EndScreen
import com.pdm0126.taller1_00229020.parcial.Screens.WelcomeScreen
import com.pdm0126.taller1_00229020.parcial.routes.Routes
import kotlinx.serialization.Serializable


@Composable
fun NavigationWrapper() {
    //val backStack = remember { mutableStateListOf<Any>(Home) }
    val backStack = rememberNavBackStack(Routes.Home)

    NavDisplay (
        backStack = backStack,
        onBack = {backStack.removeLastOrNull()},
       entryProvider = entryProvider {
           entry <Routes.Home>{
               WelcomeScreen {
                   backStack.add(Routes.Detail(it.toString()))
               }
           }
           entry <Routes.Detail>{
               EndScreen {
                   backStack.removeLastOrNull()
               }
           }
       }

        /* entryProvider = { key ->
            when(key) {
                is Home -> NavEntry(key){
                    WelcomeScreen {
                        backStack.add(Detail(it.toString()))
                    }
                }
                is Detail -> NavEntry(key){
                    EndScreen {
                        backStack.removeLastOrNull()
                    }
                }
                else -> NavEntry(key = Unit) {
                    Text("Error")
                }
                }
            } */

    )
}