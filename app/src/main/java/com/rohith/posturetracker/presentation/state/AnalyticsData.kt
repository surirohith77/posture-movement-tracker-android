package com.rohith.posturetracker.presentation.state

data class DailyStat(
    val dayName: String,
    val postureScore: Float,
    val activeMinutes: Int
)

data class WeeklyTrend(
    val weekName: String,
    val averageScore: Float
)

/**
 * UI state representing aggregated wellness, movement patterns, and posture history insights.
 */
data class AnalyticsData(
    val sessionDurationMinutes: Long,
    val totalExercises: Int,
    val formScores: Map<String, Float>,
    val averagePostureScore: Float,
    val sedentaryTimeMinutes: Long,
    val activeTimeMinutes: Long,
    val dailyStats: List<DailyStat>,
    val weeklyTrends: List<WeeklyTrend>
)
