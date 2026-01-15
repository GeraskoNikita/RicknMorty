package com.example.ricknmorty.data.datasource

import org.koin.dsl.module
import retrofit2.Retrofit

val AppModule = module {

    single { createHttpLoggingInterceptor() }

    single { createOkHttpClient(get()) }

    single { createRetrofit(get()) }

    single<RickAndMortyApi> {
        get<Retrofit>().create(RickAndMortyApi::class.java)
    }
}
