package com.rbits.ebbforspotify.data.database.model

import androidx.room3.Embedded
import androidx.room3.Relation

data class AlbumWithTracks(
    @Embedded val album: Album,
    @Relation(
        parentColumns = ["id", "source"],
        entityColumns = ["albumId", "albumSource"],
    )
    val tracks: List<Track>,
)
