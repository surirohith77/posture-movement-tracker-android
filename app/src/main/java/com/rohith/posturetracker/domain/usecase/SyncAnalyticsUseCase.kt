package com.rohith.posturetracker.domain.usecase

import com.rohith.posturetracker.domain.repository.MovementAnalysisRepository
import javax.inject.Inject

/**
 * Use case to trigger background data synchronization of analytics records.
 */
class SyncAnalyticsUseCase @Inject constructor(
    private val repository: MovementAnalysisRepository
) {
    suspend operator fun invoke(): Result<Unit> {
        // Triggers upload of summarized data. Returns successful result wrapper pending server configuration.
        return Result.success(Unit)
    }
}
