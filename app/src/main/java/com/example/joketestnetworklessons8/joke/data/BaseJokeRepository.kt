package com.example.joketestnetworklessons8.joke.data

import com.example.joketestnetworklessons8.core.JokeCacheDataSource
import com.example.joketestnetworklessons8.core.JokeCloudDataSource
import com.example.joketestnetworklessons8.joke.domain.data.JokeRepository
import com.example.joketestnetworklessons8.joke.domain.data.LoadResult

class BaseJokeRepository(
    private val cloudDataSource: JokeCloudDataSource,
    private val cacheDataSource: JokeCacheDataSource,
    private val mapper: JokeData.Mapper<LoadResult>
) : JokeRepository {
    override suspend fun getJoke(): LoadResult {
        val jokeData : JokeData = cloudDataSource.getJoke()
        cacheDataSource.saveJoke(jokeData)
        return jokeData.map(mapper)
    }

}