package com.example.joketestnetworklessons8.cache

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [JokeCache::class], version = 1)
abstract class JokeDataBase: RoomDatabase() {
    abstract fun jokeDao() : JokeDao
}