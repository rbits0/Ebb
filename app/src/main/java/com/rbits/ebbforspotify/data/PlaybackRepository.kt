package com.rbits.ebbforspotify.data

class PlaybackRepository(private val musicConnection: MusicConnection) {
    val playerState = musicConnection.playerState
}