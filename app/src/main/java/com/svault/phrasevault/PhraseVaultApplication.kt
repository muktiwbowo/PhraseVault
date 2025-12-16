package com.svault.phrasevault

import android.app.Application
import com.svault.phrasevault.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level

class PhraseVaultApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidLogger(Level.ERROR)
            androidContext(this@PhraseVaultApplication)
            modules(appModule)
        }
    }
}
