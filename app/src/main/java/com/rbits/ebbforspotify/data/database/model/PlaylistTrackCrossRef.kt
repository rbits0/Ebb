package com.rbits.ebbforspotify.data.database.model

import androidx.room3.Entity
import androidx.room3.ForeignKey
import androidx.room3.Index
import com.rbits.ebbforspotify.data.Source

@Entity(
    primaryKeys = ["playlistId", "playlistSource", "trackId", "trackSource"],
    indices = [Index("playlistId", "playlistSource", "trackId", "trackSource")],
    foreignKeys = [
        ForeignKey(
            entity = Playlist::class,
            parentColumns = ["id", "source"],
            childColumns = ["playlistId", "playlistSource"],
            onDelete = ForeignKey.CASCADE,
        ),
        ForeignKey(
            entity = Track::class,
            parentColumns = ["id", "source"],
            childColumns = ["trackId", "trackSource"],
            onDelete = ForeignKey.CASCADE,
        ),
    ]
)
data class PlaylistTrackCrossRef(
    val playlistId: String,
    val playlistSource: Source,
    val trackId: String,
    val trackSource: Source,
)
