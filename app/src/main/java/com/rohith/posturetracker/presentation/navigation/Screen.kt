package com.rohith.posturetracker.presentation.navigation

sealed class Screen(val route: String) {
    object RealTimeAnalysis : Screen("realtime_analysis")
    object AnalyticsDashboard : Screen("analytics_dashboard")
    object Settings : Screen("settings")
}
