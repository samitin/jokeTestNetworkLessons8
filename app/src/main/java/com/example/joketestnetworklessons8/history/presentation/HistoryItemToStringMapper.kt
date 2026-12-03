package com.example.joketestnetworklessons8.history.presentation

class HistoryItemToStringMapper : HistoryItemUi.Mapper<String> {
    override fun map(jokeText: String): String = jokeText
}