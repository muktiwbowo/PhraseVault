package com.svault.phrasevault.data

enum class PhraseCategory {
    INSPIRATIONAL,
    PROFOUND,
    FUNNY
}

data class Phrase(
    val id: Int,
    val quote: String,
    val category: PhraseCategory,
    val dateAdded: String,
    val imagePath: String? = null
)
