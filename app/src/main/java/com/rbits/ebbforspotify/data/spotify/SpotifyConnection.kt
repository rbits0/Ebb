package com.rbits.ebbforspotify.data.spotify

import android.content.Context
import android.util.Log
import com.rbits.ebbforspotify.TAG
import com.rbits.ebbforspotify.data.MusicConnection
import com.rbits.ebbforspotify.data.PlayerState
import com.rbits.ebbforspotify.data.PlaylistId
import com.rbits.ebbforspotify.data.TrackId
import com.spotify.android.appremote.api.ConnectionParams
import com.spotify.android.appremote.api.Connector
import com.spotify.android.appremote.api.SpotifyAppRemote
import com.spotify.android.appremote.api.error.SpotifyConnectionTerminatedException
import com.spotify.android.appremote.api.error.SpotifyDisconnectedException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class SpotifyConnection(private val context: Context) :
    MusicConnection<TrackId.Spotify, PlaylistId.Spotify>()
{
    private val clientId = "788b776413124a688a208a9cc8a7d25a"
    private val redirectUri = "http://127.0.0.1:8000/callback"
    private var spotifyAppRemote: SpotifyAppRemote? = null
    private val _playerState = MutableStateFlow(PlayerState())
    override val playerState: StateFlow<PlayerState> = _playerState

    override fun connect() {
        val connectionParams =
            ConnectionParams.Builder(clientId).setRedirectUri(redirectUri).showAuthView(true)
                .build()

        disconnect()
        SpotifyAppRemote.connect(
            context, connectionParams, object : Connector.ConnectionListener {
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

    override fun disconnect() {
        if (spotifyAppRemote == null) return
        SpotifyAppRemote.disconnect(spotifyAppRemote)
        onDisconnect()
    }

    override fun playTrack(trackId: TrackId.Spotify) {
        spotifyAppRemote?.playerApi?.play("spotify:track:${trackId.id}")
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