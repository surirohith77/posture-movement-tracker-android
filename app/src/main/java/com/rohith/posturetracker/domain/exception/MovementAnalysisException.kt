package com.rohith.posturetracker.domain.exception

/**
 * Sealed exceptions describing specific failures in the real-time movement analysis pipeline.
 */
sealed class MovementAnalysisException(message: String, cause: Throwable? = null) : Exception(message, cause) {
    class CameraPermissionDeniedException : MovementAnalysisException("Camera permission has been denied by the user")
    class GPUNotAvailableException : MovementAnalysisException("GPU acceleration is not supported on this device")
    class PoseDetectionFailedException(cause: Throwable? = null) : MovementAnalysisException("MediaPipe pose detection failed to process frame", cause)
    class AnalysisQueueOverflowException : MovementAnalysisException("Frame processing queue has overflowed due to low processing rates")
}
