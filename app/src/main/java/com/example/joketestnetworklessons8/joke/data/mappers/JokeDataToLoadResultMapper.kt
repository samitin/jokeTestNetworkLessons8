package com.example.joketestnetworklessons8.joke.data.mappers

import com.example.joketestnetworklessons8.joke.data.JokeData
import com.example.joketestnetworklessons8.joke.domain.data.LoadResult

class JokeDataToLoadResultMapper : JokeData.Mapper<LoadResult> {
    override fun map(id: Int, category: String, jokeText: String): LoadResult {
        return LoadResult.Base(id,category,jokeText)
    }
}