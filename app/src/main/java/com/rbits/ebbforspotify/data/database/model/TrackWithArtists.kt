package com.rbits.ebbforspotify.data.database.model

import androidx.room3.Embedded
import androidx.room3.Junction
import androidx.room3.Relation

data class TrackWithArtists(
    @Embedded val track: Track,
    @Relation(
        parentColumns = ["trackId", "trackSource"],
        entityColumns = ["artistId", "artistSource"],
        associateBy = Junction(TrackArtistCrossRef::class),
    )
    val artists: List<Artist>,
)
