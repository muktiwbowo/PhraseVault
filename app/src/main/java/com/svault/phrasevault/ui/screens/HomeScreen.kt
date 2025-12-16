package com.svault.phrasevault.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.svault.phrasevault.data.Phrase
import com.svault.phrasevault.data.PhraseCategory
import com.svault.phrasevault.ui.components.PhraseCard
import com.svault.phrasevault.ui.theme.border
import com.svault.phrasevault.ui.theme.paper

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    modifier: Modifier = Modifier
) {
    val samplePhrases = remember {
        listOf(
            Phrase(1, "Carpe Diem Seize the day", PhraseCategory.INSPIRATIONAL, "Dec 16, 2025"),
            Phrase(2, "Veni, Vidi, Vici I came, I saw, I conquered", PhraseCategory.INSPIRATIONAL, "Dec 15, 2025"),
            Phrase(3, "Cogito, ergo sum I think, therefore I am", PhraseCategory.PROFOUND, "Dec 14, 2025"),
            Phrase(4, "Memento Mori Remember you must die", PhraseCategory.PROFOUND, "Dec 13, 2025"),
            Phrase(5, "In vino veritas In wine, there is truth", PhraseCategory.FUNNY, "Dec 12, 2025"),
            Phrase(6, "Ad astra per aspera To the stars through difficulties", PhraseCategory.INSPIRATIONAL, "Dec 11, 2025"),
            Phrase(7, "Dum spiro spero While I breathe, I hope", PhraseCategory.INSPIRATIONAL, "Dec 10, 2025"),
            Phrase(8, "Fortuna audaces iuvat Fortune favors the bold", PhraseCategory.INSPIRATIONAL, "Dec 9, 2025")
        )
    }

    var searchQuery by remember { mutableStateOf("") }

    val filteredPhrases = remember(searchQuery) {
        if (searchQuery.isEmpty()) {
            samplePhrases
        } else {
            samplePhrases.filter { phrase ->
                phrase.quote.contains(searchQuery, ignoreCase = true)
            }
        }
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        floatingActionButton = {
            FloatingActionButton(
                onClick = { /* TODO: Add new phrase */ },
                containerColor = MaterialTheme.colorScheme.secondary,
                contentColor = MaterialTheme.colorScheme.onSecondary,
                shape = CircleShape
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add phrase"
                )
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            stickyHeader {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(paper)
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp)
                    ) {
                        Text(
                            text = "PhraseVault",
                            style = MaterialTheme.typography.headlineLarge,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = "Your collection of memorable phrases",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }
                    HorizontalDivider(
                        color = border,
                        thickness = 2.dp
                    )
                }
            }

            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    placeholder = { Text("Search phrases...") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Search"
                        )
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = border
                    )
                )
            }

            items(filteredPhrases) { phrase ->
                PhraseCard(
                    phrase = phrase,
                    onClick = { /* TODO: Open phrase details */ }
                )
            }
        }
    }
}
