package com.example.joketestnetworklessons8.joke.data


data class JokeData(
    private val id: Int,
    private val category : String,
    private val jokeText : String
){
    interface Mapper<T : Any> {
        fun map(id: Int, category : String, jokeText : String) : T

        class Matches(private val id: Int) : Mapper<Boolean> {
            override fun map(id: Int, category: String, jokeText: String): Boolean = this.id == id
        }
    }
    fun <T: Any> map(mapper: Mapper<T>) : T = mapper.map(id,category,jokeText)
}
