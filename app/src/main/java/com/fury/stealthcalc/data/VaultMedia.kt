package com.fury.stealthcalc.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "vault_media")
data class VaultMedia(
    @PrimaryKey(autoGenerate = true) val id: Int? = null,
    val fileName: String,
    val internalPath: String,
    val isVideo: Boolean,
    val timestamp: Long
)
