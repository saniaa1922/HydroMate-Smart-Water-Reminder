package com.sania.hydromate.ui.achievements

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.sania.hydromate.R
import com.sania.hydromate.data.model.Achievement
import com.sania.hydromate.databinding.ItemAchievementBinding

class AchievementsAdapter :
    ListAdapter<Achievement, AchievementsAdapter.AchievementViewHolder>(DiffCallback) {

    companion object {
        private val DiffCallback = object : DiffUtil.ItemCallback<Achievement>() {
            override fun areItemsTheSame(oldItem: Achievement, newItem: Achievement): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(oldItem: Achievement, newItem: Achievement): Boolean {
                return oldItem == newItem
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AchievementViewHolder {
        val binding = ItemAchievementBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return AchievementViewHolder(binding)
    }

    override fun onBindViewHolder(holder: AchievementViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class AchievementViewHolder(private val binding: ItemAchievementBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(achievement: Achievement) {
            val context = binding.root.context
            binding.tvBadgeTitle.text = achievement.title
            binding.tvBadgeDesc.text = achievement.description
            binding.ivBadgeIcon.setImageResource(achievement.iconRes)

            if (achievement.isUnlocked) {
                binding.llBadgeContainer.alpha = 1.0f
                binding.tvBadgeStatus.text = context.getString(R.string.unlocked)
                binding.tvBadgeStatus.setTextColor(ContextCompat.getColor(context, R.color.primary))
                binding.tvBadgeStatus.setBackgroundResource(R.drawable.bg_circular_badge)
                binding.ivBadgeIcon.setColorFilter(ContextCompat.getColor(context, R.color.primary))
            } else {
                binding.llBadgeContainer.alpha = 0.5f
                binding.tvBadgeStatus.text = context.getString(R.string.locked)
                binding.tvBadgeStatus.setTextColor(ContextCompat.getColor(context, R.color.outline))
                binding.tvBadgeStatus.setBackgroundColor(ContextCompat.getColor(context, R.color.surface_container_highest))
                binding.ivBadgeIcon.setColorFilter(ContextCompat.getColor(context, R.color.outline))
            }
        }
    }
}
