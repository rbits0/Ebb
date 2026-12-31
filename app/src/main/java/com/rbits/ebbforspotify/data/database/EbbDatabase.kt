package com.rbits.ebbforspotify.data.database

import androidx.room3.ColumnTypeConverters
import androidx.room3.Database
import androidx.room3.RoomDatabase
import com.rbits.ebbforspotify.data.database.dao.AlbumDao
import com.rbits.ebbforspotify.data.database.dao.TrackDao
import com.rbits.ebbforspotify.data.database.model.Album
import com.rbits.ebbforspotify.data.database.model.Artist
import com.rbits.ebbforspotify.data.database.model.Playlist
import com.rbits.ebbforspotify.data.database.model.Track

@Database(
    entities = [
        Album::class,
        Artist::class,
        Playlist::class,
        Track::class,
    ],
    version = 1
)
@ColumnTypeConverters(Converters::class)
abstract class EbbDatabase : RoomDatabase() {
    abstract fun trackDao(): TrackDao
    abstract fun albumDao(): AlbumDao
}