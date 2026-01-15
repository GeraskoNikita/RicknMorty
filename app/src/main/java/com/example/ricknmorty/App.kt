package com.example.ricknmorty

import android.app.Application
import com.example.ricknmorty.data.datasource.AppModule
import com.example.ricknmorty.data.datasource.networkModule

import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin


class App : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@App)
            modules(networkModule, AppModule)
        }
    }
}
