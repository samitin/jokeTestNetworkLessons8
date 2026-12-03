package com.example.joketestnetworklessons8.app.moduls

import com.example.joketestnetworklessons8.core.Core
import com.example.joketestnetworklessons8.core.JokeCacheDataSource
import com.example.joketestnetworklessons8.core.Module
import com.example.joketestnetworklessons8.history.data.BaseHistoryRepository
import com.example.joketestnetworklessons8.history.data.JokeDataToStringMapper
import com.example.joketestnetworklessons8.history.presentation.HistoryObservable
import com.example.joketestnetworklessons8.history.presentation.HistoryRepository
import com.example.joketestnetworklessons8.history.presentation.HistoryViewModel
import com.example.joketestnetworklessons8.joke.data.JokeData
import com.example.joketestnetworklessons8.joke.data.mappers.JokeDtoToJokeDataMapper

class HistoryModule(private val core: Core): Module<HistoryViewModel> {
    override fun viewModel(): HistoryViewModel {
        val historyObservable: HistoryObservable = HistoryObservable.Base()

        val cacheDataSource: JokeCacheDataSource = core.cacheDataSource()
        val jokeDataToStringMapper: JokeData.Mapper<String> = JokeDataToStringMapper()
        val historyRepository: HistoryRepository = BaseHistoryRepository(cacheDataSource,jokeDataToStringMapper)
        return HistoryViewModel(
            historyObservable,
            historyRepository,
            core.runAsync()
        )
    }
}