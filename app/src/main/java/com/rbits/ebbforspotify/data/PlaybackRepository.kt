package com.rbits.ebbforspotify.data

import com.rbits.ebbforspotify.data.spotify.SpotifyConnection

class PlaybackRepository(private val spotifyConnection: SpotifyConnection) {
    val playerState = spotifyConnection.playerState

    fun playTrack(trackId: TrackId) {
        when (trackId) {
            is TrackId.Spotify -> spotifyConnection.playTrack(trackId)
        }
    }
}