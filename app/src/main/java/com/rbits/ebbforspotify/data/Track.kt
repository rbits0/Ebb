package com.rbits.ebbforspotify.data

sealed class TrackId {
    data class Spotify(val id: String) : TrackId()
}

data class Track<T: TrackId>(
    val id: T,
    val name: String,
    val artists: List<ArtistId>,
    val album: String,
    val durationMs: Long,
    val explicit: Boolean? = null,
)

typealias SpotifyTrack = Track<TrackId.Spotify>
