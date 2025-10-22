package com.example.magaassistant

import android.app.Application
import com.example.magaassistant.di.LocalPipelineModule

class MagaAssistantApp : Application() {
    override fun onCreate() {
        super.onCreate()
        LocalPipelineModule.initialize(this)
    }
}
