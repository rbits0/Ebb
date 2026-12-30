package com.rbits.ebbforspotify

import android.app.Application
import android.content.Context
import com.rbits.ebbforspotify.data.PlaybackRepository
import com.rbits.ebbforspotify.data.spotify.SpotifyConnection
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
    val spotifyConnection = SpotifyConnection(context)
    val playbackRepository = PlaybackRepository(spotifyConnection)
    val musicViewModelFactory = MusicViewModel.factory(playbackRepository)
}