package com.rbits.ebbforspotify

import android.app.Service
import android.content.Intent
import android.os.Binder
import android.os.IBinder
import android.util.Log
import com.spotify.android.appremote.api.ConnectionParams
import com.spotify.android.appremote.api.Connector
import com.spotify.android.appremote.api.SpotifyAppRemote
import com.spotify.android.appremote.api.error.SpotifyConnectionTerminatedException
import com.spotify.android.appremote.api.error.SpotifyDisconnectedException

class MusicService : Service() {
    private val clientId = "788b776413124a688a208a9cc8a7d25a"
    private val redirectUri = "http://127.0.0.1:8000/callback"
    private var spotifyAppRemote: SpotifyAppRemote? = null
    private val binder = LocalBinder()

    inner class LocalBinder : Binder() {
        fun getService(): MusicService = this@MusicService
    }

    override fun onBind(intent: Intent): IBinder {
        return binder
    }

    fun authorise() {
        val spotifyIntent = packageManager.getLaunchIntentForPackage("com.spotify.music")
        startActivity(spotifyIntent)
        connect()
    }

    fun connect() {
        val connectionParams = ConnectionParams.Builder(clientId)
            .setRedirectUri(redirectUri)
            .showAuthView(true)
            .build()

        SpotifyAppRemote.disconnect(spotifyAppRemote)
        SpotifyAppRemote.connect(this, connectionParams, object : Connector.ConnectionListener {
            override fun onConnected(appRemote: SpotifyAppRemote) {
                spotifyAppRemote = appRemote
                Log.i(TAG, "Connected to Spotify")
            }

            override fun onFailure(throwable: Throwable) {
                Log.e(TAG, throwable.message, throwable)

                when (throwable) {
                    is SpotifyDisconnectedException, is SpotifyConnectionTerminatedException -> {
                        onDisconnect()
                    }
                    else -> {
                        // TODO: Handle failure
                        onDisconnect()
                    }
                }
            }

        })
    }

    fun disconnect() {
        SpotifyAppRemote.disconnect(spotifyAppRemote)
        onDisconnect()
    }

    private fun onDisconnect() {
        spotifyAppRemote = null
        Log.i(TAG, "Disconnected from Spotify")
    }

}