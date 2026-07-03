package com.rohith.posturetracker.domain.usecase

import com.rohith.posturetracker.domain.repository.MovementAnalysisRepository
import com.rohith.posturetracker.domain.repository.MovementAnalysis
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Use case to orchestrate and initiate real-time pose and movement analysis.
 */
class StartRealTimeAnalysisUseCase @Inject constructor(
    private val repository: MovementAnalysisRepository
) {
    operator fun invoke(): Flow<MovementAnalysis> {
        return repository.startAnalysis()
    }
}
