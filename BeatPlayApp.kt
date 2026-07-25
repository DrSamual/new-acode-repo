package com.beat.play

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class BeatPlayApp : Application() {
    override fun onCreate() {
        super.onCreate()
    }
}