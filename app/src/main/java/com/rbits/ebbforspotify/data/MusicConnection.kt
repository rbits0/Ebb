package com.rbits.ebbforspotify.data

import com.rbits.ebbforspotify.data.database.model.Track
import kotlinx.coroutines.flow.StateFlow

abstract class MusicConnection {
    abstract val playerState: StateFlow<PlayerState>

    abstract fun connect()
    abstract fun disconnect()

    abstract fun playTrack(track: Track)
}
