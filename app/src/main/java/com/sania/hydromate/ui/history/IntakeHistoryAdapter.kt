package com.sania.hydromate.ui.history

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.sania.hydromate.R
import com.sania.hydromate.data.model.BeverageType
import com.sania.hydromate.data.model.WaterIntake
import com.sania.hydromate.databinding.ItemHistoryHeaderBinding
import com.sania.hydromate.databinding.ItemIntakeHistoryBinding
import com.sania.hydromate.utils.DateTimeUtils

sealed class HistoryListItem {
    data class Header(val title: String) : HistoryListItem()
    data class Item(val intake: WaterIntake) : HistoryListItem()
}

class IntakeHistoryAdapter(
    private val onDeleteClicked: (WaterIntake) -> Unit
) : ListAdapter<HistoryListItem, RecyclerView.ViewHolder>(DiffCallback) {

    companion object {
        private const val TYPE_HEADER = 0
        private const val TYPE_ITEM = 1

        private val DiffCallback = object : DiffUtil.ItemCallback<HistoryListItem>() {
            override fun areItemsTheSame(oldItem: HistoryListItem, newItem: HistoryListItem): Boolean {
                return when {
                    oldItem is HistoryListItem.Header && newItem is HistoryListItem.Header ->
                        oldItem.title == newItem.title
                    oldItem is HistoryListItem.Item && newItem is HistoryListItem.Item ->
                        oldItem.intake.id == newItem.intake.id
                    else -> false
                }
            }

            override fun areContentsTheSame(oldItem: HistoryListItem, newItem: HistoryListItem): Boolean {
                return oldItem == newItem
            }
        }
    }

    override fun getItemViewType(position: Int): Int {
        return when (getItem(position)) {
            is HistoryListItem.Header -> TYPE_HEADER
            is HistoryListItem.Item -> TYPE_ITEM
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return if (viewType == TYPE_HEADER) {
            val binding = ItemHistoryHeaderBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
            HeaderViewHolder(binding)
        } else {
            val binding = ItemIntakeHistoryBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
            ItemViewHolder(binding)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (val item = getItem(position)) {
            is HistoryListItem.Header -> (holder as HeaderViewHolder).bind(item)
            is HistoryListItem.Item -> (holder as ItemViewHolder).bind(item.intake)
        }
    }

    inner class HeaderViewHolder(private val binding: ItemHistoryHeaderBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(header: HistoryListItem.Header) {
            binding.tvHeaderTitle.text = header.title
        }
    }

    inner class ItemViewHolder(private val binding: ItemIntakeHistoryBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(intake: WaterIntake) {
            val beverage = BeverageType.fromString(intake.beverageType)
            binding.tvBeverageName.text = beverage.displayName
            binding.ivBeverageIcon.setImageResource(beverage.iconRes)
            binding.tvTimestamp.text = DateTimeUtils.formatTime(intake.timestamp)
            binding.tvAmount.text = "${intake.amountMl}ml"

            binding.btnDeleteIntake.setOnClickListener {
                onDeleteClicked(intake)
            }
        }
    }
}
