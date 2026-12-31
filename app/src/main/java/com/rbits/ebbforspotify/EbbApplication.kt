package com.rbits.ebbforspotify

import android.app.Application
import android.content.Context
import androidx.room3.Room
import androidx.sqlite.driver.AndroidSQLiteDriver
import com.rbits.ebbforspotify.data.PlaybackRepository
import com.rbits.ebbforspotify.data.database.EbbDatabase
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
    val db = Room.databaseBuilder<EbbDatabase>(context, "ebb-database")
        .setDriver(AndroidSQLiteDriver())
        .build()
    val spotifyConnection = SpotifyConnection(context)
    val playbackRepository = PlaybackRepository(spotifyConnection)
    val musicViewModelFactory = MusicViewModel.factory(playbackRepository)
}