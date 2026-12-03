package com.example.joketestnetworklessons8.core

import com.example.joketestnetworklessons8.joke.data.JokeData

interface JokeCacheDataSource {

    suspend fun allJoke(): List<JokeData>
    suspend fun saveJoke(joke: JokeData)
    suspend fun contains(id: Int): Boolean
}
