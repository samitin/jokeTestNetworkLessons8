package com.example.joketestnetworklessons8.app.moduls

import com.example.joketestnetworklessons8.app.BaseProvideResource
import com.example.joketestnetworklessons8.core.Core
import com.example.joketestnetworklessons8.core.DispatcherList
import com.example.joketestnetworklessons8.core.HandleDeath
import com.example.joketestnetworklessons8.core.JokeCacheDataSource
import com.example.joketestnetworklessons8.core.JokeCloudDataSource
import com.example.joketestnetworklessons8.core.Module
import com.example.joketestnetworklessons8.core.RunAsync
import com.example.joketestnetworklessons8.core.error.HandleError
import com.example.joketestnetworklessons8.joke.data.BaseJokeRepository
import com.example.joketestnetworklessons8.joke.data.mappers.JokeDataToLoadResultMapper
import com.example.joketestnetworklessons8.joke.data.mappers.JokeDtoToJokeDataMapper
import com.example.joketestnetworklessons8.joke.data.cloud.BaseCloudDataSource
import com.example.joketestnetworklessons8.joke.data.cloud.JokeService
import com.example.joketestnetworklessons8.joke.domain.DomainExceptionToJokeResult
import com.example.joketestnetworklessons8.joke.domain.JokeInteractor
import com.example.joketestnetworklessons8.joke.domain.LoadResultToJokeResult
import com.example.joketestnetworklessons8.joke.domain.data.JokeRepository
import com.example.joketestnetworklessons8.joke.presentation.JokeObservable
import com.example.joketestnetworklessons8.joke.presentation.JokeResultToUiStateMapper
import com.example.joketestnetworklessons8.joke.presentation.JokeViewModel

class JokeModule(
    private val core: Core,
) : Module<JokeViewModel>{
    override fun viewModel(): JokeViewModel {

    // create cloudDataSource
        val service : JokeService = core.service(JokeService::class.java)
        val jokeDtoToJokeDataMapper: JokeDtoToJokeDataMapper = JokeDtoToJokeDataMapper()
        val handleError: HandleError = HandleError.Base()
        val cloudDataSource : JokeCloudDataSource = BaseCloudDataSource(service,jokeDtoToJokeDataMapper,handleError)

    // create cacheDataSource
        val cacheDataSource : JokeCacheDataSource = core.cacheDataSource()

    // create repository
        val jokeDataToLoadResultMapper = JokeDataToLoadResultMapper()
        val repository : JokeRepository =BaseJokeRepository(cloudDataSource, cacheDataSource, jokeDataToLoadResultMapper)

    // create interactor
        val observable : JokeObservable = JokeObservable.Base()
        val successMapper : LoadResultToJokeResult = LoadResultToJokeResult.Base()
        val errorMapper: DomainExceptionToJokeResult = DomainExceptionToJokeResult.Base(/*todo*/ BaseProvideResource(core.resourceManager()))
        val interactor : JokeInteractor = JokeInteractor.Base(repository, successMapper, errorMapper)

    // create ViewModel
        val handleDeath : HandleDeath = HandleDeath.Base()
        val jokeResultToUiStateMapper : JokeResultToUiStateMapper = JokeResultToUiStateMapper.Base(observable)
        val viewModel : JokeViewModel = JokeViewModel.Base(core.navigation(),handleDeath, observable, interactor, jokeResultToUiStateMapper,core.runAsync())

        return viewModel
    }
}