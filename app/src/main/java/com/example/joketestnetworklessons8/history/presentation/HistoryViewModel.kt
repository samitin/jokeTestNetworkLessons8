package com.example.joketestnetworklessons8.history.presentation

import com.example.joketestnetworklessons8.core.MyViewModel
import com.example.joketestnetworklessons8.core.RunAsync
import com.example.joketestnetworklessons8.core.UiObserver
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob

class HistoryViewModel(
    private val historyObservable: HistoryObservable,
    private val historyRepository: HistoryRepository,
    private val runAsync: RunAsync
) : MyViewModel<List<HistoryItemUi>>{

    val coroutineScope : CoroutineScope = CoroutineScope(Dispatchers.Main + SupervisorJob())


    fun showHistory(){
        runAsync.runAsync(coroutineScope,{
            val listHistory = historyRepository.getJokes().map { HistoryItemUi(it) }
            listHistory
        }){
            historyObservable.update(it)
        }
    }


    override fun startGettingUpdates(observer: UiObserver<List<HistoryItemUi>>) {
        historyObservable.updateObserver(observer)
    }

    override fun stopGettingUpdates() {
        historyObservable.updateObserver()
    }
}
