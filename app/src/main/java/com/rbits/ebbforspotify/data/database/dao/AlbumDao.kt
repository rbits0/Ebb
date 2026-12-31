package com.rbits.ebbforspotify.data.database.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.Query
import androidx.room3.Update
import androidx.room3.Upsert
import com.rbits.ebbforspotify.data.database.model.Album

@Dao
interface AlbumDao {
    @Insert
    suspend fun insertAll(vararg albums: Album)

    @Update
    suspend fun updateAll(vararg albums: Album)

    @Upsert
    suspend fun upsertAll(vararg albums: Album)

    @Delete
    suspend fun delete(album: Album)

    @Query("SELECT * FROM Album")
    suspend fun getAll(): List<Album>
}
