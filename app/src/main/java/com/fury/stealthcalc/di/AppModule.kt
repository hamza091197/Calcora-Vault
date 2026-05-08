package com.fury.stealthcalc.di

import android.app.Application
import android.content.Context
import android.content.SharedPreferences
import androidx.room.Room
import com.fury.stealthcalc.data.VaultDatabase
import com.fury.stealthcalc.data.VaultMediaDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideVaultDatabase(app: Application): VaultDatabase {
        return Room.databaseBuilder(
            app,
            VaultDatabase::class.java,
            "stealth_vault_db"
        ).build()
    }

    @Provides
    @Singleton
    fun provideVaultMediaDao(db: VaultDatabase): VaultMediaDao {
        return db.vaultMediaDao
    }

    @Provides
    @Singleton
    fun provideSharedPreferences(app: Application): SharedPreferences {
        return app.getSharedPreferences("stealth_calc_prefs", Context.MODE_PRIVATE)
    }

    @Provides
    @Singleton
    fun provideMediaManager(app: Application): com.fury.stealthcalc.data.MediaManager {
        return com.fury.stealthcalc.data.MediaManager(app)
    }
}