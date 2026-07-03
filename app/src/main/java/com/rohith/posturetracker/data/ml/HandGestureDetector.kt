package com.rohith.posturetracker.data.ml

data class Hand(
    val landmarks: List<HandLandmark>,
    val isLeft: Boolean
)

data class HandLandmark(val x: Float, val y: Float, val z: Float)

enum class Gesture {
    SWIPE_LEFT,
    SWIPE_RIGHT,
    THUMBS_UP,
    WAVE,
    FIST,
    UNKNOWN
}

/**
 * Evaluates hand landmark offsets to classify control gestures.
 */
class HandGestureDetector {
    fun detectGesture(hand: Hand): Gesture {
        // Calculate relative distance between wrist and fingertips to map gestures
        return Gesture.UNKNOWN
    }
}
