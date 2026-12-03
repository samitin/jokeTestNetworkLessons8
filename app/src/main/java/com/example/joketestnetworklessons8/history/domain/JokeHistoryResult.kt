package com.example.joketestnetworklessons8.history.domain

data class JokeHistoryResult(
    private val id: Int,
    private val jokeText: String
){
    interface Mapper<T : Any>{
        fun map(id : Int, text : String) : T
    }
    fun <T : Any>map(mapper: Mapper<T>) : T = mapper.map(id,jokeText)
}
