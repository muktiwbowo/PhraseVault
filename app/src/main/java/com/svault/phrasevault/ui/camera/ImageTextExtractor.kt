package com.svault.phrasevault.ui.camera

import android.content.Context
import android.net.Uri
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.latin.TextRecognizerOptions
import kotlinx.coroutines.tasks.await

object ImageTextExtractor {

    private val textRecognizer = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)

    suspend fun extractTextFromUri(context: Context, uri: Uri): Result<String> {
        return try {
            val image = InputImage.fromFilePath(context, uri)
            val result = textRecognizer.process(image).await()
            val extractedText = result.text

            if (extractedText.isNotEmpty()) {
                Result.success(extractedText)
            } else {
                Result.failure(Exception("No text detected in image"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
