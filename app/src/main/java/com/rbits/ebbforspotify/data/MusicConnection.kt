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

abstract class MusicConnection<
        TrackT: TrackId,
        PlaylistT: PlaylistId,
> {
    abstract val playerState: StateFlow<PlayerState>

    abstract fun connect()
    abstract fun disconnect()

    abstract fun playTrack(trackId: TrackT)
}
