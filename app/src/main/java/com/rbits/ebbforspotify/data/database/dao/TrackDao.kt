package com.rbits.ebbforspotify.data.database.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.Query
import androidx.room3.Transaction
import androidx.room3.Update
import androidx.room3.Upsert
import com.rbits.ebbforspotify.data.database.model.Track
import com.rbits.ebbforspotify.data.database.model.TrackAndAlbum

@Dao
interface TrackDao {
    @Insert
    suspend fun insertAll(vararg tracks: Track)

    @Update
    suspend fun updateAll(vararg tracks: Track)

    @Upsert
    suspend fun upsertAll(vararg tracks: Track)

    @Delete
    suspend fun delete(track: Track)

    @Query("SELECT * FROM Track")
    suspend fun getAll(): List<Track>

    @Transaction
    @Query("SELECT * FROM Track")
    suspend fun getTracksAndAlbums(): List<TrackAndAlbum>
}