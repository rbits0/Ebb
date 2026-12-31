package com.rbits.ebbforspotify.data.database.model

import androidx.room3.Entity
import androidx.room3.ForeignKey
import androidx.room3.Index
import com.rbits.ebbforspotify.data.Source

@Entity(
    primaryKeys = ["trackId", "trackSource", "albumId", "albumSource"],
    indices = [Index("trackId", "trackSource", "albumId", "albumSource")],
    foreignKeys = [
        ForeignKey(
            entity = Track::class,
            parentColumns = ["id", "source"],
            childColumns = ["trackId", "trackSource"],
            onDelete = ForeignKey.CASCADE,
        ),
        ForeignKey(
            entity = Album::class,
            parentColumns = ["id", "source"],
            childColumns = ["albumId", "albumSource"],
            onDelete = ForeignKey.CASCADE,
        ),
    ]
)
data class AlbumArtistCrossRef(
    val trackId: String,
    val trackSource: Source,
    val albumId: String,
    val albumSource: Source,
)
