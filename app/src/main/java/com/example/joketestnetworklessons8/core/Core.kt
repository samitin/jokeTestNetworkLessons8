package com.example.joketestnetworklessons8.core


import com.example.joketestnetworklessons8.cache.CacheModule
import com.example.joketestnetworklessons8.joke.data.cloud.CloudModule
import com.example.joketestnetworklessons8.main.Navigation

interface Core : ProvideNavigation, ProvideResourceManager,
    ProvideCacheDataSource, ProvideRunAsync,CacheModule, CloudModule
interface ProvideNavigation{
    fun navigation() : Navigation.Mutable
}
interface ProvideResourceManager{
    fun resourceManager() : ResourceManager
}
interface ProvideCacheDataSource{
    fun cacheDataSource(): JokeCacheDataSource
}
interface ProvideRunAsync{
    fun runAsync() : RunAsync
}