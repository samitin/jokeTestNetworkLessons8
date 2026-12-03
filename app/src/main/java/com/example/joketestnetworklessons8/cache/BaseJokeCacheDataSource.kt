package com.example.joketestnetworklessons8.cache

import com.example.joketestnetworklessons8.core.JokeCacheDataSource
import com.example.joketestnetworklessons8.joke.data.JokeData

class BaseJokeCacheDataSource(
    private val dao: JokeDao,
    private val mapperJokeCacheToJokeData: JokeCache.Mapper<JokeData>,
    private val mapperJokeDataToJokeCache: JokeData.Mapper<JokeCache>
) : JokeCacheDataSource{
    override suspend fun allJoke(): List<JokeData> {
        val allJoke: List<JokeData> = dao.allJokes().map { it.map(mapperJokeCacheToJokeData) }
        return allJoke
    }

    override suspend fun saveJoke(joke: JokeData) {
        dao.insert(joke.map(mapperJokeDataToJokeCache))
    }

    override suspend fun contains(id: Int): Boolean {
        val data = dao.getJoke(id)
        return data != null
    }
}