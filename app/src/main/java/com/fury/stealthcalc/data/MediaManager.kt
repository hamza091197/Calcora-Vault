package com.fury.stealthcalc.data

import android.content.Context
import android.net.Uri
import android.webkit.MimeTypeMap
import java.io.File
import java.io.FileOutputStream
import java.util.UUID

class MediaManager(private val context: Context) {

    fun copyUriToVault(uri: Uri): VaultMedia? {
        val contentResolver = context.contentResolver
        val mimeType = contentResolver.getType(uri) ?: return null
        
        val isVideo = mimeType.startsWith("video/")
        val extension = MimeTypeMap.getSingleton().getExtensionFromMimeType(mimeType) ?: if (isVideo) "mp4" else "jpg"
        
        val fileName = "${UUID.randomUUID()}.$extension"
        
        val vaultDir = File(context.filesDir, "vault_media")
        if (!vaultDir.exists()) {
            vaultDir.mkdirs()
        }
        
        val targetFile = File(vaultDir, fileName)
        
        try {
            contentResolver.openInputStream(uri)?.use { input ->
                FileOutputStream(targetFile).use { output ->
                    input.copyTo(output)
                }
            }
            
            return VaultMedia(
                fileName = fileName,
                internalPath = targetFile.absolutePath,
                isVideo = isVideo,
                timestamp = System.currentTimeMillis()
            )
        } catch (e: Exception) {
            e.printStackTrace()
            return null
        }
    }
}
