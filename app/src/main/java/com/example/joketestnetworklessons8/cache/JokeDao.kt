package com.example.joketestnetworklessons8.cache

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface JokeDao {

    @Query("SELECT * FROM Joke_table ")
    fun allJokes(): List<JokeCache>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insert(number: JokeCache)

    @Query("SELECT * FROM joke_table WHERE id = :id")
    fun getJoke(id: Int): JokeCache?
}