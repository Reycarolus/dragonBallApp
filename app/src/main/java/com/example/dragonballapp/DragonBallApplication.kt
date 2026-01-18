package com.example.dragonballapp

import android.app.Application
import com.example.dragonballapp.data.AppContainer
import com.example.dragonballapp.data.DefaultAppContainer

class DragonBallApplication : Application() {
    lateinit var container: AppContainer
    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer()
    }
}