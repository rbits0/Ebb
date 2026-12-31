package com.rbits.ebbforspotify.data.database.model

import androidx.room3.Entity
import androidx.room3.ForeignKey
import com.rbits.ebbforspotify.data.Source

@Entity(
    primaryKeys = ["id", "source"],
    foreignKeys = [ForeignKey(
        entity = Album::class,
        parentColumns = ["id", "source"],
        childColumns = ["albumId", "albumSource"],
        onDelete = ForeignKey.CASCADE,
    )],
)
data class Track(
    val id: String,
    val source: Source,
    val name: String,
    val albumId: String,
    val albumSource: Source,
    val durationMs: Long,
    val explicit: Boolean? = null,
)