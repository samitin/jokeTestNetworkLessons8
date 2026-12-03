package com.example.joketestnetworklessons8.history.data

import com.example.joketestnetworklessons8.core.JokeCacheDataSource
import com.example.joketestnetworklessons8.history.presentation.HistoryRepository
import com.example.joketestnetworklessons8.joke.data.JokeData

class BaseHistoryRepository(
    private val cacheDataSource: JokeCacheDataSource,
    private val jokeDataToStringMapper: JokeData.Mapper<String>
): HistoryRepository {
    override suspend fun getJokes(): List<String> {
        return cacheDataSource.allJoke().map { it.map(jokeDataToStringMapper) }
    }
}