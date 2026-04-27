package com.pdm0126.taller1_00229020.parcial.routes

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed class Routes: NavKey{

    @Serializable
    data object Home : Routes()
    @Serializable
    data class Detail (
        val id:String
    ) : Routes()

}
