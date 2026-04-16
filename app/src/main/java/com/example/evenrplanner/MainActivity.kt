package com.example.evenrplanner

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.evenrplanner.ui.navigation.Screen
import com.example.evenrplanner.ui.screens.AddEditEventScreen
import com.example.evenrplanner.ui.screens.EventListScreen
import com.example.evenrplanner.ui.theme.EvenrPlannerTheme
import com.example.evenrplanner.viewmodel.EventViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EvenrPlannerTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {
    val navController = rememberNavController()
    val viewModel: EventViewModel = viewModel()
    val items = listOf(Screen.EventList, Screen.AddEditEvent)

    Scaffold(
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination
                items.forEach { screen ->
                    NavigationBarItem(
                        icon = { screen.icon?.let { Icon(it, contentDescription = null) } },
                        label = { Text(screen.title) },
                        selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                        onClick = {
                            navController.navigate(screen.route) {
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
            startDestination = Screen.EventList.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.EventList.route) {
                EventListScreen(
                    viewModel = viewModel,
                    onAddEventClick = {
                        navController.navigate(Screen.AddEditEvent.createRoute())
                    },
                    onEventClick = { event ->
                        navController.navigate(Screen.AddEditEvent.createRoute(event.id))
                    }
                )
            }
            composable(
                route = Screen.AddEditEvent.route,
                arguments = listOf(navArgument("eventId") { 
                    type = NavType.IntType
                    defaultValue = -1
                })
            ) { backStackEntry ->
                val eventId = backStackEntry.arguments?.getInt("eventId")
                AddEditEventScreen(
                    viewModel = viewModel,
                    eventId = if (eventId == -1) null else eventId,
                    onNavigateBack = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}
