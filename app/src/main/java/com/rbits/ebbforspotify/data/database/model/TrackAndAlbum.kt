package com.rbits.ebbforspotify.data.database.model

import androidx.room3.Embedded
import androidx.room3.Relation

data class TrackAndAlbum(
    @Embedded val track: Track,
    @Relation(
        parentColumns = ["albumId", "albumSource"],
        entityColumns = ["id", "source"],
    )
    val album: Album
)