package com.svault.phrasevault.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.svault.phrasevault.data.Phrase
import com.svault.phrasevault.data.PhraseCategory
import com.svault.phrasevault.data.repository.PhraseRepository
import com.svault.phrasevault.utils.ImageStorage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class PhraseViewModel(
    private val repository: PhraseRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val allPhrases = repository.getAllPhrases()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val phrases: StateFlow<List<Phrase>> = combine(
        allPhrases,
        _searchQuery
    ) { phrases, query ->
        if (query.isEmpty()) {
            phrases
        } else {
            phrases.filter { phrase ->
                phrase.quote.contains(query, ignoreCase = true)
            }
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun getPhraseById(id: Int): Phrase? {
        return allPhrases.value.find { it.id == id }
    }

    fun addPhrase(quote: String, category: PhraseCategory, imagePath: String? = null) {
        viewModelScope.launch {
            val dateFormat = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
            val currentDate = dateFormat.format(Date())

            val phrase = Phrase(
                id = 0,
                quote = quote,
                category = category,
                dateAdded = currentDate,
                imagePath = imagePath
            )
            repository.insertPhrase(phrase)
        }
    }

    fun deletePhrase(id: Int) {
        viewModelScope.launch {
            // Get the phrase first to check if it has an image
            val phrase = repository.getPhraseById(id)

            // Delete the image file if it exists
            phrase?.imagePath?.let { imagePath ->
                ImageStorage.deleteImage(imagePath)
            }

            // Delete the phrase from database
            repository.deletePhraseById(id)
        }
    }

    fun updatePhrase(phrase: Phrase) {
        viewModelScope.launch {
            repository.updatePhrase(phrase)
        }
    }
}
