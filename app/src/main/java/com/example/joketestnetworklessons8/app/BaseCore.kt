package com.example.joketestnetworklessons8.app

import android.content.Context
import com.example.joketestnetworklessons8.core.Core
import com.example.joketestnetworklessons8.core.JokeCacheDataSource
import com.example.joketestnetworklessons8.core.ResourceManager
import com.example.joketestnetworklessons8.cache.BaseJokeCacheDataSource
import com.example.joketestnetworklessons8.cache.CacheModule
import com.example.joketestnetworklessons8.cache.JokeDao
import com.example.joketestnetworklessons8.cache.JokeDataBase
import com.example.joketestnetworklessons8.core.DispatcherList
import com.example.joketestnetworklessons8.core.RunAsync
import com.example.joketestnetworklessons8.joke.data.cloud.CloudModule
import com.example.joketestnetworklessons8.joke.data.mappers.JokeCacheToJokeDataMapper
import com.example.joketestnetworklessons8.joke.data.mappers.JokeDataToJokeCacheMapper
import com.example.joketestnetworklessons8.main.Navigation
import kotlinx.coroutines.CoroutineScope

class BaseCore(context: Context) : Core{
    private val navigation = Navigation.Base()
    private val resourceManager: ResourceManager = BaseResourceManager(context)
    private val cloudModule by lazy { CloudModule.Base() }
    private val cacheModule by lazy { CacheModule.Base(context) }
    private val jokeCacheDataSource: JokeCacheDataSource by lazy {
        val jokeDao: JokeDao = provideDataBase().jokeDao()
        val jokeCacheToJokeDataMapper = JokeCacheToJokeDataMapper()
        val jokeDataToJokeCacheMapper = JokeDataToJokeCacheMapper()
        val cacheDataSource : JokeCacheDataSource = BaseJokeCacheDataSource(jokeDao, jokeCacheToJokeDataMapper, jokeDataToJokeCacheMapper)
        cacheDataSource
    }
    private val runAsync = RunAsync.Base(DispatcherList.Base())

    override fun navigation(): Navigation.Mutable = navigation
    override fun resourceManager(): ResourceManager = resourceManager
    override fun <T> service(clasz: Class<T>): T = cloudModule.service(clasz)
    override fun cacheDataSource(): JokeCacheDataSource = jokeCacheDataSource
    override fun provideDataBase(): JokeDataBase = cacheModule.provideDataBase()
    override fun runAsync(): RunAsync = runAsync

}