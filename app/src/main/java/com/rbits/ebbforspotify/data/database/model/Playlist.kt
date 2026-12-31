package com.rbits.ebbforspotify.data.database.model

import androidx.room3.Entity
import com.rbits.ebbforspotify.data.Source

@Entity(primaryKeys = ["id", "source"])
data class Playlist(
    val id: String,
    val source: Source,
    val name: String,
    val description: String? = null,
    // TODO: Implement image
    val image: String? = null,
)
