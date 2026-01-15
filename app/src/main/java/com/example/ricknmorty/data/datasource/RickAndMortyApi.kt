package com.example.ricknmorty.data.datasource

import com.example.ricknmorty.data.model.CharacterDto
import retrofit2.http.GET

interface RickAndMortyApi {

    @GET ("characters")
    suspend fun getAllCharacters(): List<CharacterDto>
}