package com.rohith.posturetracker.presentation.state

import java.time.Duration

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
    val sessionDuration: Duration,
    val totalExercises: Int,
    val formScores: Map<String, Float>,
    val averagePostureScore: Float,
    val sedentaryTime: Duration,
    val activeTime: Duration,
    val dailyStats: List<DailyStat>,
    val weeklyTrends: List<WeeklyTrend>
)
