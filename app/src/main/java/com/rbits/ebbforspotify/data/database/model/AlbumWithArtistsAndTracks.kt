package com.rbits.ebbforspotify.data.database.model

import androidx.room3.Embedded
import androidx.room3.Junction
import androidx.room3.Relation

data class AlbumWithArtistsAndTracks(
    @Embedded val album: Album,
    @Relation(
        parentColumns = ["albumId", "albumSource"],
        entityColumns = ["artistId", "artistSource"],
        associateBy = Junction(AlbumArtistCrossRef::class),
    )
    val artists: List<Artist>,
    @Relation(
        parentColumns = ["id", "source"],
        entityColumns = ["albumId", "albumSource"],
    )
    val tracks: List<Track>,
)
