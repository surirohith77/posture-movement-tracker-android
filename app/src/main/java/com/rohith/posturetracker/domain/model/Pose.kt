package com.rohith.posturetracker.domain.model

/**
 * Pure Kotlin domain model representing body keypoints and confidence scores.
 * Has no dependencies on MediaPipe or Android framework classes.
 */
data class Pose(
    val keypoints: List<Keypoint>,
    val timestamp: Long,
    val confidence: Float
)

data class Keypoint(
    val type: KeypointType,
    val x: Float, // Normalized coordinates 0.0 to 1.0
    val y: Float,
    val z: Float,
    val score: Float
)

enum class KeypointType {
    NOSE,
    LEFT_EYE, RIGHT_EYE,
    LEFT_EAR, RIGHT_EAR,
    LEFT_SHOULDER, RIGHT_SHOULDER,
    LEFT_ELBOW, RIGHT_ELBOW,
    LEFT_WRIST, RIGHT_WRIST,
    LEFT_HIP, RIGHT_HIP,
    LEFT_KNEE, RIGHT_KNEE,
    LEFT_ANKLE, RIGHT_ANKLE
}
