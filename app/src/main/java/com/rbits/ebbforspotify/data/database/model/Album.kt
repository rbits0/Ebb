package com.rbits.ebbforspotify.data.database.model

import androidx.room3.Entity
import com.rbits.ebbforspotify.data.Source
import java.time.LocalDate

@Entity(primaryKeys = ["id", "source"])
data class Album(
    val id: String,
    val source: Source,
    val name: String,
    val releaseDate: LocalDate,
    // TODO: Implement image
    val image: String? = null,
)
