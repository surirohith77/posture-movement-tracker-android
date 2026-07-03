package com.rohith.posturetracker.presentation.camera

import androidx.camera.core.ImageProxy
import com.rohith.posturetracker.data.ml.PoseDetectionService
import com.rohith.posturetracker.domain.model.Pose
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex

/**
 * Asynchronously processes camera frames, dropping intermediate frames using locking
 * mechanisms if the processor is busy.
 */
class FrameProcessor(
    private val poseDetector: PoseDetectionService,
    private val scope: CoroutineScope
) {
    private var processingCallback: ((Pose) -> Unit)? = null
    private val processingMutex = Mutex()

    fun setProcessingCallback(callback: (Pose) -> Unit) {
        this.processingCallback = callback
    }

    fun processFrame(imageProxy: ImageProxy) {
        scope.launch(Dispatchers.Default) {
            // Attempt to acquire lock. If busy, drop frame instantly to prevent backpressure buffer overflow.
            val acquired = processingMutex.tryLock()
            if (!acquired) {
                imageProxy.close()
                return@launch
            }

            try {
                // Forward camera image frame to pose detection analyzer pipeline.
                val timestamp = imageProxy.imageInfo.timestamp
                val pose = poseDetector.processPose(bitmap = null, timestamp = timestamp)
                if (pose != null) {
                    processingCallback?.invoke(pose)
                }
            } finally {
                imageProxy.close()
                processingMutex.unlock()
            }
        }
    }
}
