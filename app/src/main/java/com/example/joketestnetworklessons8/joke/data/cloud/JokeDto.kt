package com.example.joketestnetworklessons8.joke.data.cloud

import com.example.joketestnetworklessons8.joke.domain.data.LoadResult
import com.google.gson.annotations.SerializedName

data class JokeDto (
    @SerializedName("category") private val category : String ="" ,
    @SerializedName("type") private val type : String =""  ,
    @SerializedName("joke")private val joke : String =""  ,
    @SerializedName("id") private val id : Int = 0,
){
    interface Mapper<T : Any>{
        fun map(id: Int,category: String,joke: String) : T
    }
    fun <T : Any>map(mapper: Mapper<T>) : T = mapper.map(id,category ,joke)
}
