package com.rbits.ebbforspotify

import android.app.Application
import android.content.Context
import com.rbits.ebbforspotify.data.MusicConnection
import com.rbits.ebbforspotify.data.PlaybackRepository
import com.rbits.ebbforspotify.ui.MusicViewModel

class EbbApplication : Application() {
    lateinit var appContainer: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        appContainer = AppContainer(this)
    }
}

class AppContainer(context: Context) {
    val musicConnection = MusicConnection(context)
    val playbackRepository = PlaybackRepository(musicConnection)
    val musicViewModelFactory = MusicViewModel.factory(playbackRepository)
}