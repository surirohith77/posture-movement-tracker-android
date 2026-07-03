package com.rohith.posturetracker.data.mapper

import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.rohith.posturetracker.data.local.database.entity.ExerciseEntity
import com.rohith.posturetracker.data.local.database.entity.PoseEntity
import com.rohith.posturetracker.data.local.database.entity.PostureEntity
import com.rohith.posturetracker.domain.model.DetectedExercise
import com.rohith.posturetracker.domain.model.ExerciseType
import com.rohith.posturetracker.domain.model.Keypoint
import com.rohith.posturetracker.domain.model.Pose
import com.rohith.posturetracker.domain.model.PostureAnalysis
import com.rohith.posturetracker.domain.model.PostureType
import java.util.UUID

private val gson = Gson()

fun Pose.toPoseEntity(sessionId: String, exerciseType: String? = null): PoseEntity {
    val landmarksJson = gson.toJson(keypoints)
    return PoseEntity(
        id = UUID.randomUUID().toString(),
        timestamp = timestamp,
        landmarks = landmarksJson,
        confidence = confidence,
        exerciseType = exerciseType,
        sessionId = sessionId
    )
}

fun PoseEntity.toPose(): Pose {
    val listType = object : TypeToken<List<Keypoint>>() {}.type
    val keypoints: List<Keypoint> = gson.fromJson(landmarks, listType)
    return Pose(
        keypoints = keypoints,
        timestamp = timestamp,
        confidence = confidence
    )
}

fun DetectedExercise.toExerciseEntity(): ExerciseEntity {
    return ExerciseEntity(
        id = id,
        sessionId = sessionId,
        type = type.name,
        reps = reps,
        duration = duration,
        formScore = formScore,
        timestamp = timestamp
    )
}

fun ExerciseEntity.toDetectedExercise(): DetectedExercise {
    val exerciseType = try {
        ExerciseType.valueOf(type)
    } catch (e: Exception) {
        ExerciseType.UNKNOWN
    }
    return DetectedExercise(
        id = id,
        sessionId = sessionId,
        type = exerciseType,
        reps = reps,
        duration = duration,
        formScore = formScore,
        timestamp = timestamp
    )
}

fun PostureAnalysis.toPostureEntity(): PostureEntity {
    return PostureEntity(
        id = id,
        timestamp = timestamp,
        posture = posture.name,
        deviationScore = deviationScore,
        recommendation = recommendation,
        sessionId = sessionId
    )
}

fun PostureEntity.toPostureAnalysis(): PostureAnalysis {
    val postureType = try {
        PostureType.valueOf(posture)
    } catch (e: Exception) {
        PostureType.UNKNOWN
    }
    return PostureAnalysis(
        id = id,
        timestamp = timestamp,
        posture = postureType,
        deviationScore = deviationScore,
        recommendation = recommendation,
        sessionId = sessionId
    )
}
