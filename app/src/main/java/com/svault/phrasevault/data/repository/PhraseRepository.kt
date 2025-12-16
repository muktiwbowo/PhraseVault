package com.svault.phrasevault.data.repository

import com.svault.phrasevault.data.Phrase
import com.svault.phrasevault.data.local.PhraseDao
import com.svault.phrasevault.data.local.toEntity
import com.svault.phrasevault.data.local.toPhrase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class PhraseRepository(private val phraseDao: PhraseDao) {

    fun getAllPhrases(): Flow<List<Phrase>> {
        return phraseDao.getAllPhrases().map { entities ->
            entities.map { it.toPhrase() }
        }
    }

    suspend fun getPhraseById(id: Int): Phrase? {
        return phraseDao.getPhraseById(id)?.toPhrase()
    }

    suspend fun insertPhrase(phrase: Phrase): Long {
        return phraseDao.insertPhrase(phrase.toEntity())
    }

    suspend fun updatePhrase(phrase: Phrase) {
        phraseDao.updatePhrase(phrase.toEntity())
    }

    suspend fun deletePhrase(phrase: Phrase) {
        phraseDao.deletePhrase(phrase.toEntity())
    }

    suspend fun deletePhraseById(id: Int) {
        phraseDao.deletePhraseById(id)
    }

    fun searchPhrases(query: String): Flow<List<Phrase>> {
        return phraseDao.searchPhrases(query).map { entities ->
            entities.map { it.toPhrase() }
        }
    }
}
