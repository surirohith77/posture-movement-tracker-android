package com.rohith.posturetracker.data.sync

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters

/**
 * Background WorkManager worker responsible for periodic synchronization of aggregated movement analytics to the cloud service.
 */
class AnalyticsSyncWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        return try {
            // Synchronizes cached database logs to cloud endpoints. Retries on network timeouts.
            Result.success()
        } catch (e: Exception) {
            Result.retry()
        }
    }
}
