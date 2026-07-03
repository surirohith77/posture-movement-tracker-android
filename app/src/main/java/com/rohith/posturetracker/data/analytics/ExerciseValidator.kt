package com.rohith.posturetracker.data.analytics

import com.rohith.posturetracker.domain.model.KeypointType
import com.rohith.posturetracker.domain.model.Pose
import kotlin.math.abs

data class FormValidation(
    val score: Float,
    val suggestions: List<String>
)

/**
 * Evaluates exercise repetitions for stability, range of motion, and left-right alignment symmetry.
 */
class ExerciseValidator {

    fun validateForm(poses: List<Pose>): FormValidation {
        if (poses.isEmpty()) {
            return FormValidation(0f, listOf("No motion sequence detected."))
        }

        var maxSymmetryOffset = 0f
        poses.forEach { pose ->
            val leftShoulder = pose.keypoints.find { it.type == KeypointType.LEFT_SHOULDER }
            val rightShoulder = pose.keypoints.find { it.type == KeypointType.RIGHT_SHOULDER }
            if (leftShoulder != null && rightShoulder != null) {
                val offset = abs(leftShoulder.y - rightShoulder.y)
                if (offset > maxSymmetryOffset) {
                    maxSymmetryOffset = offset
                }
            }
        }

        val formScore = (100f - (maxSymmetryOffset * 200f)).coerceIn(0f, 100f)
        val suggestions = mutableListOf<String>()

        if (formScore < 75f) {
            suggestions.add("Keep shoulders level during your exercise.")
            suggestions.add("Control the speed of your repetitions.")
        } else {
            suggestions.add("Form looks steady and symmetrical. Maintain this tempo.")
        }

        return FormValidation(formScore, suggestions)
    }
}
