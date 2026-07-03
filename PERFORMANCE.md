# Performance & Device Optimizations

To process machine learning tasks in real-time on standard mobile hardware, this application implements several performance optimization strategies.

---

## ⚡ 1. Frame Processing Optimizations
* **Lock-Free Frame Dropping**: The `FrameProcessor` uses a non-blocking `Mutex.tryLock()` to process frames. If the CPU/GPU is busy processing a frame, subsequent camera frames are immediately closed and dropped, avoiding buffer congestion and frame lags.
* **Coroutines Dispatcher**: Frame processing runs on `Dispatchers.Default` (dedicated thread pool), keeping the Main Thread (`Dispatchers.Main`) free to render smooth Compose UI transitions.
* **Buffer Reuse**: Image and landmark allocations are pooled and reused during calculations, preventing GC garbage cycles and reducing CPU thermal throttling.

---

## 🔋 2. Battery & Thermals
* **Lifecycle-Aware Camera Binder**: CameraX analyzers bind directly to Compose lifecycles. When the application goes to the background, camera pipelines and ML processing stop instantly, preventing background battery drain.
* **WorkManager Constraints**: Heavy background syncing (`AnalyticsSyncWorker`) is set to run with system constraints:
  - `RequiresCharging` (only runs detailed form analysis when plugged in)
  - `RequiresDeviceIdle` (prevents UI lag when the user is actively browsing)
  - `NetworkType.UNMETERED` (only syncs detailed logs over WiFi)

---

## 💾 3. Memory Profile
* **Single Source of Truth**: Data updates are observed reactively using Rooms' query streams rather than loading full lists into RAM.
* **Lightweight Domain Boundary**: Domain entity models are decoupled from Room and Retrofit, keeping memory allocation footprints small.
