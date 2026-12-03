package com.example.joketestnetworklessons8.history.presentation

data class HistoryItemUi (private val jokeText : String) {

    interface Mapper<T> {
        fun map(jokeText : String) : T
    }
    fun <T> map(mapper : Mapper<T>): T = mapper.map(jokeText)
}