package com.svault.phrasevault.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.svault.phrasevault.data.Phrase
import com.svault.phrasevault.data.PhraseCategory

@Entity(tableName = "phrases")
data class PhraseEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val quote: String,
    val category: String,
    val dateAdded: String
)

fun PhraseEntity.toPhrase(): Phrase {
    return Phrase(
        id = id,
        quote = quote,
        category = when (category) {
            "INSPIRATIONAL" -> PhraseCategory.INSPIRATIONAL
            "PROFOUND" -> PhraseCategory.PROFOUND
            "FUNNY" -> PhraseCategory.FUNNY
            else -> PhraseCategory.INSPIRATIONAL
        },
        dateAdded = dateAdded
    )
}

fun Phrase.toEntity(): PhraseEntity {
    return PhraseEntity(
        id = id,
        quote = quote,
        category = category.name,
        dateAdded = dateAdded
    )
}
