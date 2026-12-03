package com.example.joketestnetworklessons8.cache

import android.content.Context
import androidx.room.Room

interface CacheModule {
    fun provideDataBase(): JokeDataBase

    class Base(private val context: Context): CacheModule{

        private val dataBase by lazy {
            return@lazy Room.databaseBuilder(
                context,
                JokeDataBase::class.java,
                "Joke_table"
            ).fallbackToDestructiveMigration(false).build()
        }

        override fun provideDataBase(): JokeDataBase = dataBase


    }

    class Mock(private val context: Context) : CacheModule {
        private val database by lazy {
            Room.inMemoryDatabaseBuilder(context, JokeDataBase::class.java).build()
        }
        override fun provideDataBase(): JokeDataBase = database
    }
}