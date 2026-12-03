package com.example.joketestnetworklessons8.joke.data.mappers

import com.example.joketestnetworklessons8.joke.data.JokeData
import com.example.joketestnetworklessons8.joke.data.cloud.JokeDto

class JokeDtoToJokeDataMapper : JokeDto.Mapper<JokeData> {
    override fun map(id : Int,category : String,joke: String): JokeData {
        return JokeData(id, category, joke)
    }
}