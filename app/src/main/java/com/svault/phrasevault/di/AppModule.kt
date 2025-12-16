package com.svault.phrasevault.di

import androidx.room.Room
import com.svault.phrasevault.data.local.AppDatabase
import com.svault.phrasevault.data.repository.PhraseRepository
import com.svault.phrasevault.ui.viewmodel.PhraseViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    // Database
    single {
        Room.databaseBuilder(
            androidContext(),
            AppDatabase::class.java,
            "phrase_vault_database"
        )
            .fallbackToDestructiveMigration()
            .build()
    }

    // DAO
    single { get<AppDatabase>().phraseDao() }

    // Repository
    single { PhraseRepository(get()) }

    // ViewModel
    viewModel { PhraseViewModel(get()) }
}
