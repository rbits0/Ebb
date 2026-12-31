package com.rbits.ebbforspotify.data.database.model

import androidx.room3.Embedded
import androidx.room3.Junction
import androidx.room3.Relation

data class PlaylistWithTracks(
    @Embedded val playlist: Playlist,
    // TODO: Check that this works
    @Relation(
        parentColumns = ["playlistId", "playlistSource"],
        entityColumns = ["trackId", "trackSource"],
        associateBy = Junction(PlaylistTrackCrossRef::class),
    )
    val tracks: List<Track>
)
