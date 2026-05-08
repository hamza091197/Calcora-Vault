package com.fury.stealthcalc.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface VaultMediaDao {

    @Query("SELECT * FROM vault_media ORDER BY timestamp DESC")
    fun getAllMedia(): Flow<List<VaultMedia>>

    @Query("SELECT * FROM vault_media WHERE id = :id")
    suspend fun getMediaById(id: Int): VaultMedia?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMedia(media: VaultMedia)

    @Delete
    suspend fun deleteMedia(media: VaultMedia)
}
