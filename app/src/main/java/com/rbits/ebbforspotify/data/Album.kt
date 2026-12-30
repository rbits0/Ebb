package com.rbits.ebbforspotify.data

import java.time.LocalDate

sealed class AlbumId {
    data class Spotify(val id: String) : AlbumId()
}

data class Album<T: AlbumId>(
    val id: T,
    val tracks: List<TrackId>,
    val name: String,
    val releaseDate: LocalDate,
    val artists: List<ArtistId>,
    // TODO: Implement image
    val image: String? = null,
)

typealias SpotifyAlbum = Album<AlbumId.Spotify>