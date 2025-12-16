package com.svault.phrasevault.utils

import android.content.Context
import android.net.Uri
import java.io.File
import java.io.FileOutputStream

object ImageStorage {

    private const val IMAGES_FOLDER = "phrase_images"

    fun saveImage(context: Context, sourceUri: Uri): String? {
        return try {
            val imagesDir = File(context.filesDir, IMAGES_FOLDER)
            if (!imagesDir.exists()) {
                imagesDir.mkdirs()
            }

            val fileName = "phrase_${System.currentTimeMillis()}.jpg"
            val destinationFile = File(imagesDir, fileName)

            context.contentResolver.openInputStream(sourceUri)?.use { input ->
                FileOutputStream(destinationFile).use { output ->
                    input.copyTo(output)
                }
            }

            destinationFile.absolutePath
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    fun getImageFile(imagePath: String): File? {
        return try {
            val file = File(imagePath)
            if (file.exists()) file else null
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    fun deleteImage(imagePath: String): Boolean {
        return try {
            val file = File(imagePath)
            if (file.exists()) {
                file.delete()
            } else {
                false
            }
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }
}
