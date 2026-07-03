# Architecture & Class Data Flow

This document details the architectural boundaries, design decisions, and data flow patterns inside the `AIHealthPostureTracker` application.

---

## 📐 Separation of Concerns

The project isolates its layers to protect business rules from external frameworks:

```text
       ┌──────────────────────────────┐
       │         Presentation         │
       │  (CameraX, Compose UI, VM)   │
       └──────────────┬───────────────┘
                      │ (Queries state & submits events)
                      ▼
 ┌──────────────────────────────────────────┐
 │                  Domain                  │
 │ (Pure Kotlin - Use Cases, Models, Repos) │
 └────────────────────▲─────────────────────┘
                      │ (Implements contracts)
                      │
       ┌──────────────┴───────────────┐
       │             Data             │
       │ (Room DB, MediaPipe stubs)   │
       └──────────────────────────────┘
```

---

## 🔄 Real-Time Frame Flow
The real-time camera data flow coordinates frames down to UI updates:

1. **Capture**: [CameraController](app/src/main/java/com/rohith/posturetracker/presentation/camera/CameraController.kt) configures CameraX's `ImageAnalysis` to receive frame streams.
2. **Backpressure**: [FrameProcessor](app/src/main/java/com/rohith/posturetracker/presentation/camera/FrameProcessor.kt) attempts to lock a mutex. If a frame is currently processing, it immediately drops the incoming frame and closes the `ImageProxy`, preventing memory leaks and rendering lag.
3. **Detection**: The frame is forwarded to `PoseDetectionService` (wrapping MediaPipe stubs), which converts the input to a domain [Pose](app/src/main/java/com/rohith/posturetracker/domain/model/Pose.kt).
4. **Analysis**: [PostureAnalyzer](app/src/main/java/com/rohith/posturetracker/data/analytics/PostureAnalyzer.kt) checks coordinates and creates a [PostureAnalysis](app/src/main/java/com/rohith/posturetracker/domain/model/PostureAnalysis.kt).
5. **State emission**: ViewModels combine the analysis with loading states, producing a UI `AnalysisState` observed reactively by Compose.

---

## ⚡ Background Sync Strategy
We leverage WorkManager to run scheduled operations:
* **AnalyticsSyncWorker**: Triggered periodically (e.g. every 30 minutes) to upload aggregates to the network when WiFi is connected.
* **ExerciseAnalysisWorker**: Triggered when the device is idle and charging to run heavy audits on exercise histories.
* **PostureReportWorker**: Schedules daily alerts at 9 PM summarizing user posture scores and suggesting stretches.
