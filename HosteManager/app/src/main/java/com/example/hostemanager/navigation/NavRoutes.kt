package com.example.hostemanager.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class NavRoutes {
    @Serializable
    data object Rooms : NavRoutes()

    @Serializable
    data object Allocate : NavRoutes()

    @Serializable
    data class RoomDetail(val roomId: Int) : NavRoutes()
}
