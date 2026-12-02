package com.example.hostemanager.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.MeetingRoom
import androidx.compose.material.icons.outlined.AddCircleOutline
import androidx.compose.material.icons.outlined.MeetingRoom
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.hostemanager.screens.AllocateRoomScreen
import com.example.hostemanager.screens.RoomDetailScreen
import com.example.hostemanager.screens.RoomListScreen
import com.example.hostemanager.viewmodel.HostelViewModel

data class BottomNavItem(
    val title: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val route: NavRoutes
)

@Composable
fun HostelNavGraph(
    viewModel: HostelViewModel,
    navController: NavHostController = rememberNavController()
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    val bottomNavItems = listOf(
        BottomNavItem(
            title = "Rooms",
            selectedIcon = Icons.Filled.MeetingRoom,
            unselectedIcon = Icons.Outlined.MeetingRoom,
            route = NavRoutes.Rooms
        ),
        BottomNavItem(
            title = "Allocate",
            selectedIcon = Icons.Filled.AddCircle,
            unselectedIcon = Icons.Outlined.AddCircleOutline,
            route = NavRoutes.Allocate
        )
    )

    val showBottomBar = currentDestination?.hierarchy?.any {
        it.hasRoute<NavRoutes.Rooms>() || it.hasRoute<NavRoutes.Allocate>()
    } == true

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    bottomNavItems.forEach { item ->
                        val isSelected = currentDestination?.hierarchy?.any {
                            it.hasRoute(item.route::class)
                        } == true

                        NavigationBarItem(
                            selected = isSelected,
                            onClick = {
                                navController.navigate(item.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            label = { Text(item.title) },
                            icon = {
                                Icon(
                                    imageVector = if (isSelected) item.selectedIcon else item.unselectedIcon,
                                    contentDescription = item.title
                                )
                            }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = NavRoutes.Rooms,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable<NavRoutes.Rooms> {
                RoomListScreen(
                    viewModel = viewModel,
                    onRoomClick = { roomId ->
                        navController.navigate(NavRoutes.RoomDetail(roomId))
                    }
                )
            }
            composable<NavRoutes.Allocate> {
                AllocateRoomScreen(
                    viewModel = viewModel,
                    onAllocateSuccess = {
                        navController.navigate(NavRoutes.Rooms) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
            composable<NavRoutes.RoomDetail> { backStackEntry ->
                val roomDetailRoute = backStackEntry.toRoute<NavRoutes.RoomDetail>()
                RoomDetailScreen(
                    roomId = roomDetailRoute.roomId,
                    viewModel = viewModel,
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}
