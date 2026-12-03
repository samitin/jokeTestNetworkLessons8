package com.example.joketestnetworklessons8.joke.data.mappers

import com.example.joketestnetworklessons8.joke.data.JokeData
import com.example.joketestnetworklessons8.cache.JokeCache

class JokeDataToJokeCacheMapper : JokeData.Mapper<JokeCache> {
    override fun map(id: Int, category: String, jokeText: String): JokeCache {
        return JokeCache(id,category,jokeText)
    }
}