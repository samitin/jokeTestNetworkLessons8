package com.example.joketestnetworklessons8.cache


import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Joke_table")
data class JokeCache(
    @PrimaryKey
    @ColumnInfo(name = "id") val id : Int,
    @ColumnInfo(name ="category")val category : String,
    @ColumnInfo(name ="joke")val joke : String
    ){
    interface Mapper<T : Any>{
        fun map(id : Int, category : String, joke : String) : T
    }
    fun <T : Any>map(mapper: Mapper<T>) : T = mapper.map(id,category,joke)
}
