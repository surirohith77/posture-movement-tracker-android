package com.rohith.posturetracker.data.analytics

import com.rohith.posturetracker.domain.model.KeypointType
import com.rohith.posturetracker.domain.model.Pose
import com.rohith.posturetracker.domain.model.PostureAnalysis
import com.rohith.posturetracker.domain.model.PostureType
import java.util.UUID
import kotlin.math.abs

/**
 * Evaluates user posture alignment (head, ears, shoulders) from pose coordinate streams.
 */
class PostureAnalyzer {

    fun analyzePosture(pose: Pose, sessionId: String): PostureAnalysis {
        val leftEar = pose.keypoints.find { it.type == KeypointType.LEFT_EAR }
        val leftShoulder = pose.keypoints.find { it.type == KeypointType.LEFT_SHOULDER }

        if (leftEar == null || leftShoulder == null) {
            return PostureAnalysis(
                id = UUID.randomUUID().toString(),
                timestamp = pose.timestamp,
                posture = PostureType.UNKNOWN,
                deviationScore = 0f,
                recommendation = "Position the camera so your upper body profile is fully visible.",
                sessionId = sessionId
            )
        }

        // Horizontal displacement offset between ear and shoulder denotes slouching
        val offset = abs(leftEar.x - leftShoulder.x)
        val deviationScore = (offset * 300f).coerceIn(0f, 100f)

        val posture = when {
            deviationScore < 20f -> PostureType.GOOD
            else -> PostureType.SLOUCHING
        }

        val recommendation = when (posture) {
            PostureType.GOOD -> "Keep up the excellent posture!"
            PostureType.SLOUCHING -> "Your head is leaning forward. Try pulling your chin back and aligning your ears over your shoulders."
            else -> "Sit up straight."
        }

        return PostureAnalysis(
            id = UUID.randomUUID().toString(),
            timestamp = pose.timestamp,
            posture = posture,
            deviationScore = deviationScore,
            recommendation = recommendation,
            sessionId = sessionId
        )
    }
}
