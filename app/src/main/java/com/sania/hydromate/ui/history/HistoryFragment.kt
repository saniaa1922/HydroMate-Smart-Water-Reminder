package com.sania.hydromate.ui.history

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.snackbar.Snackbar
import com.sania.hydromate.HydroMateApp
import com.sania.hydromate.data.model.WaterIntake
import com.sania.hydromate.databinding.FragmentHistoryBinding
import com.sania.hydromate.utils.DateTimeUtils
import com.sania.hydromate.viewmodel.HistoryViewModel
import java.util.Locale

class HistoryFragment : Fragment() {

    private var _binding: FragmentHistoryBinding? = null
    private val binding get() = _binding!!

    private val viewModel: HistoryViewModel by viewModels {
        (requireActivity().application as HydroMateApp).viewModelFactory
    }

    private lateinit var adapter: IntakeHistoryAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHistoryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        adapter = IntakeHistoryAdapter { intake ->
            viewModel.deleteIntake(intake)
            Snackbar.make(binding.root, "Deleted ${intake.amountMl}ml intake", Snackbar.LENGTH_LONG)
                .setAction("Undo") {
                    viewModel.undoDelete(intake)
                }
                .show()
        }

        binding.rvHistory.layoutManager = LinearLayoutManager(requireContext())
        binding.rvHistory.adapter = adapter
    }

    private fun observeViewModel() {
        viewModel.todayTotal.observe(viewLifecycleOwner) { totalMl ->
            val consumed = totalMl ?: 0
            val goal = viewModel.dailyGoal
            val progressPercent = ((consumed.toFloat() / goal.toFloat()) * 100).toInt().coerceIn(0, 100)

            binding.tvTodayConsumed.text = String.format(Locale.getDefault(), "%.1f L", consumed / 1000f)
            binding.tvTodayGoal.text = String.format(Locale.getDefault(), "Goal: %.1f L", goal / 1000f)
            binding.historyProgressBar.progress = progressPercent
        }

        viewModel.allIntakes.observe(viewLifecycleOwner) { intakes ->
            if (intakes.isNullOrEmpty()) {
                binding.tvEmptyHistory.visibility = View.VISIBLE
                binding.rvHistory.visibility = View.GONE
                adapter.submitList(emptyList())
            } else {
                binding.tvEmptyHistory.visibility = View.GONE
                binding.rvHistory.visibility = View.VISIBLE
                val groupedList = buildGroupedList(intakes)
                adapter.submitList(groupedList)
            }
        }
    }

    private fun buildGroupedList(intakes: List<WaterIntake>): List<HistoryListItem> {
        val result = mutableListOf<HistoryListItem>()

        val todayList = mutableListOf<WaterIntake>()
        val yesterdayList = mutableListOf<WaterIntake>()
        val earlierList = mutableListOf<WaterIntake>()

        for (item in intakes) {
            when {
                DateTimeUtils.isToday(item.timestamp) -> todayList.add(item)
                DateTimeUtils.isYesterday(item.timestamp) -> yesterdayList.add(item)
                else -> earlierList.add(item)
            }
        }

        if (todayList.isNotEmpty()) {
            result.add(HistoryListItem.Header("TODAY"))
            todayList.forEach { result.add(HistoryListItem.Item(it)) }
        }

        if (yesterdayList.isNotEmpty()) {
            result.add(HistoryListItem.Header("YESTERDAY"))
            yesterdayList.forEach { result.add(HistoryListItem.Item(it)) }
        }

        if (earlierList.isNotEmpty()) {
            result.add(HistoryListItem.Header("EARLIER"))
            earlierList.forEach { result.add(HistoryListItem.Item(it)) }
        }

        return result
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
