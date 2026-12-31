package com.rbits.ebbforspotify.data.database.model

import androidx.room3.Entity
import androidx.room3.ForeignKey
import androidx.room3.Index
import com.rbits.ebbforspotify.data.Source

@Entity(
    primaryKeys = ["trackId", "trackSource", "artistId", "artistSource"],
    indices = [Index("trackId", "trackSource", "artistId", "artistSource")],
    foreignKeys = [
        ForeignKey(
            entity = Track::class,
            parentColumns = ["id", "source"],
            childColumns = ["trackId", "trackSource"],
            onDelete = ForeignKey.CASCADE,
        ),
        ForeignKey(
            entity = Artist::class,
            parentColumns = ["id", "source"],
            childColumns = ["artistId", "artistSource"],
            onDelete = ForeignKey.CASCADE,
        ),
    ]
)
data class TrackArtistCrossRef(
    val trackId: String,
    val trackSource: Source,
    val artistId: String,
    val artistSource: Source,
)