# Machine Learning & MediaPipe Models

This document outlines the computer vision and machine learning integrations used in the application.

---

## 🧍 MediaPipe Pose Detection
The core tracking module leverages the **MediaPipe Pose Landmarker** model:
- **Keypoints**: Tracks 33 body landmarks (e.g. nose, shoulders, elbows, wrists, hips, knees, ankles).
- **Domain Mapping**: Poses are mapped in [Pose.kt](app/src/main/java/com/rohith/posturetracker/domain/model/Pose.kt) using normalized 3D coordinates `(x, y, z)` and a landmark visibility score `(0.0 to 1.0)`.

### Posture Assessment Criteria
1. **Head & Neck Angle**: Extracted by comparing the ear coordinates (`LEFT_EAR`, `RIGHT_EAR`) relative to shoulder coordinates (`LEFT_SHOULDER`, `RIGHT_SHOULDER`). An increased horizontal displacement threshold denotes slouching.
2. **Symmetry Offset**: Measures left-right shoulder coordinates to verify if the user is leaning.
3. **Curvature**: Computes shoulder-to-hip alignment metrics to verify slouching.

---

## ✋ Hand Gesture Control
The gesture detector stubs identify hand landmarks:
- **Wave**: Triggers play/pause commands during exercise sessions.
- **Thumbs Up**: Confirms alignment calibration.
- **Fist**: Stops recording.

---

## 🏋️ Movement Classification
The `MovementClassifier` tracks exercise repetitions:
- **Squats**: Evaluates the knee-to-hip distance ratios.
- **Pushups**: Audits the vertical translation offsets of elbows relative to shoulders.
