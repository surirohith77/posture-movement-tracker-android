package com.rohith.posturetracker.presentation.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.rohith.posturetracker.presentation.ui.screens.AnalyticsDashboardScreen
import com.rohith.posturetracker.presentation.ui.screens.RealTimeAnalysisScreen
import com.rohith.posturetracker.presentation.ui.screens.SettingsScreen
import com.rohith.posturetracker.presentation.viewmodel.AnalyticsDashboardViewModel
import com.rohith.posturetracker.presentation.viewmodel.RealTimeAnalysisViewModel
import com.rohith.posturetracker.presentation.viewmodel.SettingsViewModel

@Composable
fun Navigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = currentRoute == Screen.RealTimeAnalysis.route,
                    onClick = {
                        navController.navigate(Screen.RealTimeAnalysis.route) {
                            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    icon = { Icon(imageVector = Icons.Default.PlayArrow, contentDescription = "Tracker") },
                    label = { Text("Tracker") }
                )
                
                NavigationBarItem(
                    selected = currentRoute == Screen.AnalyticsDashboard.route,
                    onClick = {
                        navController.navigate(Screen.AnalyticsDashboard.route) {
                            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    icon = { Icon(imageVector = Icons.Default.Info, contentDescription = "Dashboard") },
                    label = { Text("Dashboard") }
                )
                
                NavigationBarItem(
                    selected = currentRoute == Screen.Settings.route,
                    onClick = {
                        navController.navigate(Screen.Settings.route) {
                            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    icon = { Icon(imageVector = Icons.Default.Settings, contentDescription = "Settings") },
                    label = { Text("Settings") }
                )
            }
        },
        modifier = modifier.fillMaxSize()
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.RealTimeAnalysis.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(route = Screen.RealTimeAnalysis.route) {
                val viewModel: RealTimeAnalysisViewModel = hiltViewModel()
                val state by viewModel.state.collectAsState()
                
                RealTimeAnalysisScreen(
                    state = state,
                    onEvent = viewModel::onEvent
                )
            }
            
            composable(route = Screen.AnalyticsDashboard.route) {
                val viewModel: AnalyticsDashboardViewModel = hiltViewModel()
                val state by viewModel.state.collectAsState()
                
                AnalyticsDashboardScreen(state = state)
            }
            
            composable(route = Screen.Settings.route) {
                val viewModel: SettingsViewModel = hiltViewModel()
                val state by viewModel.state.collectAsState()
                
                SettingsScreen(
                    state = state,
                    onGpuToggle = viewModel::toggleGpu,
                    onSensitivityChange = viewModel::updateSensitivity,
                    onNotificationToggle = viewModel::toggleNotifications
                )
            }
        }
    }
}
