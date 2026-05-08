package com.fury.stealthcalc.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [VaultMedia::class], version = 1, exportSchema = false)
abstract class VaultDatabase : RoomDatabase() {
    abstract val vaultMediaDao: VaultMediaDao
}
