package com.example.illuminight

import android.app.Application

class IllumiNightApp : Application() {
    override fun onCreate() {
        super.onCreate()
        ServiceLocator.init(this)
    }
}
