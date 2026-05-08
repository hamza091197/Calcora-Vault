package com.fury.stealthcalc.presentation.vault

import android.content.SharedPreferences
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fury.stealthcalc.data.MediaManager
import com.fury.stealthcalc.data.VaultMedia
import com.fury.stealthcalc.data.VaultMediaDao
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class VaultViewModel @Inject constructor(
    private val vaultMediaDao: VaultMediaDao,
    private val mediaManager: MediaManager,
    private val sharedPreferences: SharedPreferences
) : ViewModel() {

    val vaultMedia = vaultMediaDao.getAllMedia()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _isImporting = MutableStateFlow(false)
    val isImporting = _isImporting.asStateFlow()

    fun importMedia(uris: List<Uri>) {
        viewModelScope.launch {
            _isImporting.value = true
            withContext(Dispatchers.IO) {
                uris.forEach { uri ->
                    val media = mediaManager.copyUriToVault(uri)
                    if (media != null) {
                        vaultMediaDao.insertMedia(media)
                    }
                }
            }
            _isImporting.value = false
        }
    }

    fun deleteMedia(media: VaultMedia, onDeleted: () -> Unit = {}) {
        viewModelScope.launch(Dispatchers.IO) {
            val file = java.io.File(media.internalPath)
            if (file.exists()) {
                file.delete()
            }
            vaultMediaDao.deleteMedia(media)
            withContext(Dispatchers.Main) {
                onDeleted()
            }
        }
    }

    suspend fun getMediaById(id: Int): VaultMedia? {
        return withContext(Dispatchers.IO) {
            vaultMediaDao.getMediaById(id)
        }
    }

    fun deleteMediaList(mediaList: List<VaultMedia>) {
        viewModelScope.launch(Dispatchers.IO) {
            mediaList.forEach { media ->
                val file = java.io.File(media.internalPath)
                if (file.exists()) {
                    file.delete()
                }
                vaultMediaDao.deleteMedia(media)
            }
        }
    }

    fun changeVaultPassword(newPassword: String) {
        sharedPreferences.edit().putString("vault_password", newPassword).apply()
    }
}
