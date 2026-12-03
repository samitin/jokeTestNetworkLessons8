package com.example.joketestnetworklessons8.history.presentation

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.joketestnetworklessons8.R
import com.example.joketestnetworklessons8.core.Mapper
import com.example.joketestnetworklessons8.databinding.ItemHistoryBinding

class HistoryAdapter(
    private val clickHistoryItemListener: ClickHistoryItemListener,
    private val mapper: HistoryItemUi.Mapper<String> = HistoryItemToStringMapper(),
    private val listItem : MutableList<HistoryItemUi> = mutableListOf()
): RecyclerView.Adapter<HistoryAdapter.HistoryItemViewHolder>(), Mapper.Unit<List<HistoryItemUi>>{



    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HistoryItemViewHolder =
        HistoryItemViewHolder(
            ItemHistoryBinding.inflate(LayoutInflater.from(parent.context)),
            mapper,
            clickHistoryItemListener)


    override fun onBindViewHolder(holder: HistoryItemViewHolder, position: Int) {
        holder.bind(listItem[position])
    }

    override fun getItemCount(): Int = listItem.size

    override fun map(data: List<HistoryItemUi>) {
        val diff = DiffUtilCallback(listItem,data)
        val result = DiffUtil.calculateDiff(diff)
        listItem.clear()
        listItem.addAll(data)
        result.dispatchUpdatesTo(this)
    }


    class HistoryItemViewHolder(
        private val binding: ItemHistoryBinding,
        private val mapper: HistoryItemUi.Mapper<String>,
        private val clickListener : ClickHistoryItemListener) : RecyclerView.ViewHolder(binding.root){

        fun bind(model : HistoryItemUi){
            binding.itemText.apply {
                text = model.map(mapper)
                setOnClickListener {
                    clickListener.onClick(model)
                }
            }
            }

        }

}

interface ClickHistoryItemListener{
    fun onClick(item : HistoryItemUi)
}

class DiffUtilCallback(
    private val oldList: List<HistoryItemUi>,
    private val newList: List<HistoryItemUi>
) : DiffUtil.Callback(){
    override fun getOldListSize(): Int = oldList.size
    override fun getNewListSize(): Int = newList.size

    override fun areItemsTheSame(oldItemPosition: Int, newItemPosition: Int): Boolean =
        oldList[oldItemPosition] == newList[newItemPosition]

    override fun areContentsTheSame(oldItemPosition: Int, newItemPosition: Int): Boolean =
        oldList[oldItemPosition].equals(newList[newItemPosition])

}