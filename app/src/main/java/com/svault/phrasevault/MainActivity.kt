package com.svault.phrasevault

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.svault.phrasevault.ui.screens.HomeScreen
import com.svault.phrasevault.ui.theme.PhraseVaultTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PhraseVaultTheme {
                HomeScreen()
            }
        }
    }
}