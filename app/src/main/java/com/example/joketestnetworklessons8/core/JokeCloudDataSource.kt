package com.example.joketestnetworklessons8.core

import com.example.joketestnetworklessons8.joke.data.JokeData

interface JokeCloudDataSource {

    suspend fun getJoke() : JokeData


}