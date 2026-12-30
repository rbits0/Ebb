package com.rbits.ebbforspotify.data

sealed class ArtistId {
    data class Spotify(val id: String) : ArtistId()
}

data class Artist<T: ArtistId>(
    val id: ArtistId,
    val name: String,
    // TODO: Implement image
    val image: String? = null,
)

typealias SpotifyArtist = Artist<ArtistId.Spotify>