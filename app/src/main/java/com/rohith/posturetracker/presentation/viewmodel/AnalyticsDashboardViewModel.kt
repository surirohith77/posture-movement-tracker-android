package com.rohith.posturetracker.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rohith.posturetracker.domain.usecase.DetectExerciseUseCase
import com.rohith.posturetracker.domain.usecase.GetMovementInsightsUseCase
import com.rohith.posturetracker.presentation.state.AnalyticsData
import com.rohith.posturetracker.presentation.state.DailyStat
import com.rohith.posturetracker.presentation.state.WeeklyTrend
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

/**
 * ViewModel orchestrating analytics metrics, combining local caches to compute sedentary vs active statistics.
 */
@HiltViewModel
class AnalyticsDashboardViewModel @Inject constructor(
    getMovementInsightsUseCase: GetMovementInsightsUseCase,
    detectExerciseUseCase: DetectExerciseUseCase
) : ViewModel() {

    val state: StateFlow<AnalyticsData> = combine(
        getMovementInsightsUseCase(),
        detectExerciseUseCase.getSessions()
    ) { insights, sessions ->
        val sedentaryMinutes = insights.sedentaryDuration / 60000
        val activeMinutes = insights.activeDuration / 60000
        val totalSessionMs = sessions.sumOf { it.duration }

        val formScores = sessions.flatMap { it.exercisesPerformed }
            .groupBy { it.type.name }
            .mapValues { (_, exercises) ->
                exercises.map { it.formScore }.average().toFloat()
            }

        val avgPostureScore = insights.averageQualityScore

        AnalyticsData(
            sessionDurationMinutes = totalSessionMs / 60000,
            totalExercises = sessions.sumOf { it.exercisesPerformed.size },
            formScores = formScores,
            averagePostureScore = if (avgPostureScore == 0f) 85f else avgPostureScore,
            sedentaryTimeMinutes = sedentaryMinutes,
            activeTimeMinutes = activeMinutes,
            dailyStats = listOf(
                DailyStat("Mon", 82f, 20),
                DailyStat("Tue", 87f, 40),
                DailyStat("Wed", 90f, 35),
                DailyStat("Thu", 92f, 45),
                DailyStat("Fri", if (avgPostureScore == 0f) 85f else avgPostureScore, 30)
            ),
            weeklyTrends = listOf(
                WeeklyTrend("W1", 80f),
                WeeklyTrend("W2", 84f),
                WeeklyTrend("W3", 88f)
            )
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = AnalyticsData(
            sessionDurationMinutes = 0L,
            totalExercises = 0,
            formScores = emptyMap(),
            averagePostureScore = 85.0f,
            sedentaryTimeMinutes = 0L,
            activeTimeMinutes = 0L,
            dailyStats = emptyList(),
            weeklyTrends = emptyList()
        )
    )
}
