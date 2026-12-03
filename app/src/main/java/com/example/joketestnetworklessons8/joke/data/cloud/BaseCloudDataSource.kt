package com.example.joketestnetworklessons8.joke.data.cloud

import com.example.joketestnetworklessons8.core.error.HandleError
import com.example.joketestnetworklessons8.core.JokeCloudDataSource
import com.example.joketestnetworklessons8.joke.data.JokeData
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class BaseCloudDataSource (
    private val service: JokeService,
    private val mapper: JokeDto.Mapper<JokeData>,
    private val handleError: HandleError
): JokeCloudDataSource {

    override suspend fun getJoke(): JokeData {
        try {
            val data = service.getJoke()
            val jokeDto: JokeDto = data.body()!!
            return jokeDto.map(mapper)
        }catch (e : Exception){
            throw handleError.handle(e)
        }
    }
}