package com.rbits.ebbforspotify.data

sealed class PlaylistId {
    data class Spotify(val id: String) : PlaylistId()
}

data class Playlist<T: PlaylistId>(
    val id: T?,
    val tracks: List<Track<*>>,
    val name: String,
    val description: String? = null,
    // TODO: Implement image
    val image: String? = null,
)

typealias SpotifyPlaylist = Playlist<PlaylistId.Spotify>