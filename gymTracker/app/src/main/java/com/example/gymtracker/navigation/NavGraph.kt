package com.example.gymtracker.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.gymtracker.screens.EnrollMemberScreen
import com.example.gymtracker.screens.MemberDetailScreen
import com.example.gymtracker.screens.MemberListScreen
import com.example.gymtracker.viewmodel.MemberViewModel

@Composable
fun AppNavGraph(
    viewModel: MemberViewModel,
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    val showBottomBar = currentDestination?.hierarchy?.any {
        it.hasRoute<NavRoutes.Members>() || it.hasRoute<NavRoutes.Enroll>()
    } == true

    Scaffold(
        modifier = modifier,
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Person, contentDescription = "Members") },
                        label = { Text("Members") },
                        selected = currentDestination?.hierarchy?.any { it.hasRoute<NavRoutes.Members>() } == true,
                        onClick = {
                            navController.navigate(NavRoutes.Members) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Add, contentDescription = "Enroll") },
                        label = { Text("Enroll") },
                        selected = currentDestination?.hierarchy?.any { it.hasRoute<NavRoutes.Enroll>() } == true,
                        onClick = {
                            navController.navigate(NavRoutes.Enroll) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = NavRoutes.Members,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable<NavRoutes.Members> {
                MemberListScreen(
                    viewModel = viewModel,
                    onMemberClick = { memberId ->
                        navController.navigate(NavRoutes.MemberDetail(memberId))
                    }
                )
            }
            composable<NavRoutes.Enroll> {
                EnrollMemberScreen(
                    viewModel = viewModel
                )
            }
            composable<NavRoutes.MemberDetail> { backStackEntry ->
                val detailRoute = backStackEntry.toRoute<NavRoutes.MemberDetail>()
                MemberDetailScreen(
                    memberId = detailRoute.memberId,
                    viewModel = viewModel,
                    onNavigateBack = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}
