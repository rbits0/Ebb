package com.rbits.ebbforspotify.data

import com.rbits.ebbforspotify.data.database.model.Track
import com.rbits.ebbforspotify.data.spotify.SpotifyConnection

class PlaybackRepository(private val spotifyConnection: SpotifyConnection) {
    val playerState = spotifyConnection.playerState

    fun playTrack(track: Track) {
        when (track.source) {
            Source.Spotify -> spotifyConnection.playTrack(track)
            Source.Local -> TODO()
        }
    }
}