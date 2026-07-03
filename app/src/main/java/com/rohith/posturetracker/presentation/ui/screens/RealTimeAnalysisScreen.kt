package com.rohith.posturetracker.presentation.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rohith.posturetracker.domain.model.Pose
import com.rohith.posturetracker.presentation.state.AnalysisEvent
import com.rohith.posturetracker.presentation.state.AnalysisState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RealTimeAnalysisScreen(
    state: AnalysisState,
    onEvent: (AnalysisEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Real-Time AI Tracker") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        modifier = modifier
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Live Pose Skeleton Overlay / Preview Container
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .background(Color.Black, RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center
            ) {
                when (state) {
                    is AnalysisState.Processing -> {
                        DrawPoseSkeleton(pose = state.currentPose)

                        // Real-Time Frame Metrics Overlay
                        Column(
                            modifier = Modifier
                                .align(Alignment.TopStart)
                                .padding(12.dp)
                                .background(Color.Black.copy(alpha = 0.7f), RoundedCornerShape(8.dp))
                                .padding(8.dp)
                        ) {
                            Text("Inference FPS: ${state.frameRate}", color = Color.Green, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            Text("Latency: ${state.processingTime}ms", color = Color.Green, fontSize = 11.sp)
                        }
                    }
                    is AnalysisState.PostureAlert -> {
                        Column(
                            modifier = Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "⚠️ POSTURE ALERT",
                                color = MaterialTheme.colorScheme.error,
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 24.sp,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = state.alert.recommendation,
                                color = Color.White,
                                style = MaterialTheme.typography.bodyLarge,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(24.dp))
                            Button(
                                onClick = { onEvent(AnalysisEvent.StartAnalysis) },
                                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.errorContainer)
                            ) {
                                Text("Acknowledge & Resume", color = MaterialTheme.colorScheme.onErrorContainer)
                            }
                        }
                    }
                    is AnalysisState.CameraInitializing -> {
                        Text(
                            text = "Initializing camera stream...",
                            color = Color.Gray,
                            textAlign = TextAlign.Center
                        )
                    }
                    else -> {
                        Text(
                            text = "Align your device camera.\nPress Analyze to start real-time tracking.",
                            color = Color.White,
                            textAlign = TextAlign.Center,
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Lower Action controls
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(
                    onClick = { onEvent(AnalysisEvent.StartAnalysis) },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.weight(1f).padding(horizontal = 8.dp)
                ) {
                    Icon(imageVector = Icons.Default.PlayArrow, contentDescription = "Start Analysis")
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Analyze")
                }

                Button(
                    onClick = { onEvent(AnalysisEvent.CalibratePosture) },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.weight(1f).padding(horizontal = 8.dp)
                ) {
                    Icon(imageVector = Icons.Default.Refresh, contentDescription = "Calibrate")
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Calibrate")
                }
            }
        }
    }
}

@Composable
fun DrawPoseSkeleton(pose: Pose, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.fillMaxSize().padding(24.dp)) {
        val w = size.width
        val h = size.height

        // Render anatomical lines connecting joint nodes
        // Connect shoulders
        val leftShoulder = pose.keypoints.find { it.type == com.rohith.posturetracker.domain.model.KeypointType.LEFT_SHOULDER }
        val rightShoulder = pose.keypoints.find { it.type == com.rohith.posturetracker.domain.model.KeypointType.RIGHT_SHOULDER }
        if (leftShoulder != null && rightShoulder != null) {
            drawLine(
                color = Color.Green,
                start = Offset(leftShoulder.x * w, leftShoulder.y * h),
                end = Offset(rightShoulder.x * w, rightShoulder.y * h),
                strokeWidth = 4f
            )
        }

        // Draw keypoint nodes
        pose.keypoints.forEach { kp ->
            drawCircle(
                color = Color.Cyan,
                radius = 8f,
                center = Offset(kp.x * w, kp.y * h)
            )
        }
    }
}
