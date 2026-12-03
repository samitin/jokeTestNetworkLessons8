package com.example.joketestnetworklessons8.history.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.joketestnetworklessons8.core.UiObserver
import com.example.joketestnetworklessons8.core_ui.BaseFragment
import com.example.joketestnetworklessons8.databinding.FragmentHistoryBinding
import com.example.joketestnetworklessons8.history.presentation.ClickHistoryItemListener
import com.example.joketestnetworklessons8.history.presentation.HistoryAdapter
import com.example.joketestnetworklessons8.history.presentation.HistoryItemUi
import com.example.joketestnetworklessons8.history.presentation.HistoryViewModel

class HistoryFragment : BaseFragment<HistoryViewModel, FragmentHistoryBinding>(){
    override val clasz: Class<HistoryViewModel> = HistoryViewModel::class.java
    override fun createBinding(inflater: LayoutInflater, container: ViewGroup?): FragmentHistoryBinding =
        FragmentHistoryBinding.inflate(inflater,container,false)
    private lateinit var historyObserver: HistoryObserver


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adapter = HistoryAdapter(object : ClickHistoryItemListener {
            override fun onClick(item: HistoryItemUi) {

            }
        })

        binding.historyRv.adapter = adapter
        historyObserver = object : HistoryObserver {
            override fun update(data: List<HistoryItemUi>) {
                adapter.map(data)
            }
        }

        viewModel.showHistory()
    }

    override fun onResume() {
        super.onResume()
        viewModel.startGettingUpdates(historyObserver)
    }

    override fun onPause() {
        super.onPause()
        viewModel.stopGettingUpdates()
    }
}
interface HistoryObserver : UiObserver<List<HistoryItemUi>>
