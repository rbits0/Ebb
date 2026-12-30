package com.rbits.ebbforspotify.data

import android.content.Context
import android.util.Log
import com.rbits.ebbforspotify.TAG
import com.spotify.android.appremote.api.ConnectionParams
import com.spotify.android.appremote.api.Connector
import com.spotify.android.appremote.api.SpotifyAppRemote
import com.spotify.android.appremote.api.error.SpotifyConnectionTerminatedException
import com.spotify.android.appremote.api.error.SpotifyDisconnectedException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class MusicConnection(private val context: Context) {
    private val clientId = "788b776413124a688a208a9cc8a7d25a"
    private val redirectUri = "http://127.0.0.1:8000/callback"
    private var spotifyAppRemote: SpotifyAppRemote? = null
    private val _playerState = MutableStateFlow(PlayerState())
    val playerState: StateFlow<PlayerState> = _playerState

    fun connect() {
        val connectionParams = ConnectionParams.Builder(clientId)
            .setRedirectUri(redirectUri)
            .showAuthView(true)
            .build()

        disconnect()
        SpotifyAppRemote.connect(
            context,
            connectionParams,
            object : Connector.ConnectionListener {
                override fun onConnected(appRemote: SpotifyAppRemote) {
                    if (spotifyAppRemote != null) {
                        Log.e(TAG, "Already connected")
                    }
                    spotifyAppRemote = appRemote
                    onConnect()
                }

                override fun onFailure(throwable: Throwable) {
                    Log.e(TAG, throwable.message, throwable)

                    when (throwable) {
                        is SpotifyDisconnectedException,
                        is SpotifyConnectionTerminatedException -> {
                            onDisconnect()
                        }

                        else -> {
                            // TODO: Handle failure
                            onDisconnect()
                        }
                    }
                }
            }
        )
    }

    fun disconnect() {
        if (spotifyAppRemote == null) return
        SpotifyAppRemote.disconnect(spotifyAppRemote)
        onDisconnect()
    }

    private fun onConnect() {
        _playerState.update {
            it.copy(isConnected = true)
        }
        Log.i(TAG, "Connected to Spotify")
    }

    private fun onDisconnect() {
        spotifyAppRemote = null
        _playerState.update {
            it.copy(isConnected = false)
        }
        Log.i(TAG, "Disconnected from Spotify")
    }

}