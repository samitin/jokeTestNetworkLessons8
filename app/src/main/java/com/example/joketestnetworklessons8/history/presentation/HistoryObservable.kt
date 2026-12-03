package com.example.joketestnetworklessons8.history.presentation

import com.example.joketestnetworklessons8.core.UiObservable

interface HistoryObservable : UiObservable<List<HistoryItemUi>>{
    class Base : UiObservable.Base<List<HistoryItemUi>>(listOf()), HistoryObservable
}