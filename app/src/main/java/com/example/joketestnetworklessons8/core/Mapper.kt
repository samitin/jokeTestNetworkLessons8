package com.example.joketestnetworklessons8.core

interface Mapper<R,S> {
    fun map(data: S) : R
    interface Unit<S> : Mapper<kotlin.Unit,S>
}