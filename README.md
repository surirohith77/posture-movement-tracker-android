# AI Health Posture & Movement Tracker

A production-ready Android application combining **real-time computer vision**, machine learning pose classifications, and offline-first data synchronization. This repository showcases advanced software engineering practices, clean architecture separation, CameraX integration, and robust unit-test coverages.

---

## 🚀 Core Features
* **Real-time Computer Vision**: Acquires camera image streams using CameraX and processes frames with high-performance ML pipelines.
* **Intelligent Posture Warnings**: Evaluates head, shoulder, and back alignment coordinates and triggers immediate overlay corrections when deviations occur.
* **Offline-First Storage**: Caches all pose coordinates, exercise reps, and posture history in a local Room Database.
* **WorkManager Sync Pipeline**: Background sync schedules upload summaries, runs heavy ML analysis when idle, and issues daily summary notifications at 9 PM.
* **Reactive UI States**: Combines multiple cache streams (Kotlin Flows) into single View State sources, driving a declarative Jetpack Compose UI.

---

## 🛠️ Technology Stack
* **Language**: Kotlin
* **UI**: Jetpack Compose (Material 3)
* **DI**: Dagger-Hilt
* **Local Storage**: Room Database & DataStore
* **Camera API**: CameraX (camera2, lifecycle, view)
* **Background Scheduling**: WorkManager
* **Concurrency**: Kotlin Coroutines & Flow
* **Testing**: JUnit 4, Mockito, Truth

---

## 📂 Architecture Layout
The codebase complies strictly with **Clean Architecture** rules, decoupling operations into independent, testable packages:

1. **Domain Layer (Pure Kotlin)**: Houses keypoint models ([Pose](app/src/main/java/com/rohith/posturetracker/domain/model/Pose.kt)), use cases ([AnalyzePostureUseCase](app/src/main/java/com/rohith/posturetracker/domain/usecase/AnalyzePostureUseCase.kt)), and contracts.
2. **Data Layer (ML, Caching & Infra)**: Implements local Room entities, mappers, [PostureAnalyzer](app/src/main/java/com/rohith/posturetracker/data/analytics/PostureAnalyzer.kt) algorithms, and detector stubs.
3. **Presentation Layer (Compose & CameraX)**: Controls camera capture, manages frame queueing/dropping ([FrameProcessor](app/src/main/java/com/rohith/posturetracker/presentation/camera/FrameProcessor.kt)), and hosts ViewModels.

---

## ⚙️ Compilation & Setup
1. Open Android Studio (Koala or newer).
2. Choose **Open Project** and import the `AIHealthPostureTracker` directory.
3. Gradle will sync dependencies using the version catalog.
4. Build and run on a physical device with a camera (API 24+).

---

## 🧪 Unit Tests
Unit tests can be executed via command-line:
```bash
./gradlew test
```
Or right-click `app/src/test/java` in Android Studio and select **Run 'All Tests'**.
