package com.example.joketestnetworklessons8.history.data

import com.example.joketestnetworklessons8.joke.data.JokeData

class JokeDataToStringMapper : JokeData.Mapper<String> {
    override fun map(id: Int, category: String, jokeText: String): String {
        return "$id \n $category \n $jokeText"
    }
}