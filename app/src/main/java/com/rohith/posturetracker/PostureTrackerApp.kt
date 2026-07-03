package com.rohith.posturetracker

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Base Application class annotated with [HiltAndroidApp] to setup Dagger-Hilt injection.
 */
@HiltAndroidApp
class PostureTrackerApp : Application()
