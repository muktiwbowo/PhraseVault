package com.svault.phrasevault.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.svault.phrasevault.data.PhraseCategory
import com.svault.phrasevault.ui.screens.AddPhraseScreen
import com.svault.phrasevault.ui.screens.DetailPhraseScreen
import com.svault.phrasevault.ui.screens.HomeScreen
import com.svault.phrasevault.ui.viewmodel.PhraseViewModel
import org.koin.androidx.compose.koinViewModel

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
    modifier: Modifier = Modifier,
    viewModel: PhraseViewModel = koinViewModel()
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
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
                onSave = { text: String, category: PhraseCategory, imagePath: String? ->
                    viewModel.addPhrase(text, category, imagePath)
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
            val phrases by viewModel.phrases.collectAsState()
            val phrase = phrases.find { it.id == phraseId } ?: return@composable

            DetailPhraseScreen(
                phrase = phrase,
                onBack = {
                    navController.popBackStack()
                },
                onDelete = {
                    viewModel.deletePhrase(phraseId)
                    navController.popBackStack()
                }
            )
        }
    }
}
