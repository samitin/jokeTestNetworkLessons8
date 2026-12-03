package com.example.joketestnetworklessons8.history.presentation

interface HistoryRepository {
    suspend fun getJokes() : List<String>
}