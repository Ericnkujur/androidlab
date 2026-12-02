package com.example.gymtracker.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class NavRoutes {

    @Serializable
    data object Members : NavRoutes()

    @Serializable
    data object Enroll : NavRoutes()

    @Serializable
    data class MemberDetail(val memberId: Int) : NavRoutes()
}
