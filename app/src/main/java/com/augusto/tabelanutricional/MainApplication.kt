package com.augusto.tabelanutricional

import android.app.Application
import com.augusto.tabelanutricional.core.di.AppModules.dataModule
import com.augusto.tabelanutricional.core.di.AppModules.domainModule
import com.augusto.tabelanutricional.core.di.AppModules.uiModule
import org.koin.core.context.startKoin

class MainApplication: Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            modules(
                uiModule,
                domainModule,
                dataModule
            )
        }
    }
}