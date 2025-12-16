package com.svault.phrasevault.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.svault.phrasevault.data.Phrase
import com.svault.phrasevault.data.PhraseCategory
import com.svault.phrasevault.ui.screens.AddPhraseScreen
import com.svault.phrasevault.ui.screens.DetailPhraseScreen
import com.svault.phrasevault.ui.screens.HomeScreen

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object AddPhrase : Screen("add_phrase")
    object DetailPhrase : Screen("detail_phrase/{phraseId}") {
        fun createRoute(phraseId: Int) = "detail_phrase/$phraseId"
    }
}

@Composable
fun NavGraph(
    navController: NavHostController,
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

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                phrases = samplePhrases,
                onAddPhrase = {
                    navController.navigate(Screen.AddPhrase.route)
                },
                onPhraseClick = { phraseId ->
                    navController.navigate(Screen.DetailPhrase.createRoute(phraseId))
                }
            )
        }

        composable(Screen.AddPhrase.route) {
            AddPhraseScreen(
                onCancel = {
                    navController.popBackStack()
                },
                onSave = { text: String, category: PhraseCategory ->
                    // TODO: Save the phrase to database
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = Screen.DetailPhrase.route,
            arguments = listOf(
                navArgument("phraseId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val phraseId = backStackEntry.arguments?.getInt("phraseId") ?: return@composable
            val phrase = samplePhrases.find { it.id == phraseId } ?: return@composable

            DetailPhraseScreen(
                phrase = phrase,
                onBack = {
                    navController.popBackStack()
                },
                onDelete = {
                    // TODO: Delete the phrase from database
                    navController.popBackStack()
                }
            )
        }
    }
}
