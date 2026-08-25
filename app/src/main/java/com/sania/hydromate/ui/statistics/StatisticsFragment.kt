package com.sania.hydromate.ui.statistics

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter
import com.github.mikephil.charting.formatter.ValueFormatter
import com.sania.hydromate.HydroMateApp
import com.sania.hydromate.R
import com.sania.hydromate.data.model.DailySummary
import com.sania.hydromate.databinding.FragmentStatisticsBinding
import com.sania.hydromate.viewmodel.StatisticsViewModel
import java.util.Locale

class StatisticsFragment : Fragment() {

    private var _binding: FragmentStatisticsBinding? = null
    private val binding get() = _binding!!

    private val viewModel: StatisticsViewModel by viewModels {
        (requireActivity().application as HydroMateApp).viewModelFactory
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentStatisticsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupBarChart()
        observeViewModel()
        viewModel.loadStatistics()
    }

    private fun setupBarChart() {
        binding.barChartWeekly.apply {
            description.isEnabled = false
            legend.isEnabled = false
            setDrawGridBackground(false)
            setDrawBarShadow(false)
            setFitBars(true)
            isDoubleTapToZoomEnabled = false
            setScaleEnabled(false)

            xAxis.apply {
                position = XAxis.XAxisPosition.BOTTOM
                setDrawGridLines(false)
                granularity = 1f
                textColor = ContextCompat.getColor(requireContext(), R.color.on_surface_variant)
                textSize = 12f
            }

            axisLeft.apply {
                setDrawGridLines(true)
                gridColor = ContextCompat.getColor(requireContext(), R.color.surface_container_highest)
                textColor = ContextCompat.getColor(requireContext(), R.color.on_surface_variant)
                axisMinimum = 0f
            }

            axisRight.isEnabled = false
        }
    }

    private fun observeViewModel() {
        viewModel.weeklySummaries.observe(viewLifecycleOwner) { summaries ->
            updateChartData(summaries)
        }

        viewModel.avgDailyIntake.observe(viewLifecycleOwner) { avgLiters ->
            binding.tvAvgDailyIntake.text = String.format(Locale.getDefault(), "%.1f L / day", avgLiters)
        }

        viewModel.bestDayInfo.observe(viewLifecycleOwner) { bestDay ->
            binding.tvBestDay.text = bestDay
        }

        viewModel.longestStreak.observe(viewLifecycleOwner) { streak ->
            binding.tvLongestStreak.text = getString(R.string.days_count, streak)
        }
    }

    private fun updateChartData(summaries: List<DailySummary>) {
        if (summaries.isEmpty()) return

        val entries = mutableListOf<BarEntry>()
        val labels = mutableListOf<String>()
        val colors = mutableListOf<Int>()

        val primaryColor = ContextCompat.getColor(requireContext(), R.color.primary)
        val normalColor = ContextCompat.getColor(requireContext(), R.color.secondary_container)

        val maxIntake = summaries.maxOfOrNull { it.totalAmountMl } ?: 0

        summaries.forEachIndexed { index, summary ->
            entries.add(BarEntry(index.toFloat(), summary.totalAmountMl.toFloat()))
            labels.add(summary.dayLabel)

            if (summary.totalAmountMl == maxIntake && maxIntake > 0) {
                colors.add(primaryColor)
            } else {
                colors.add(normalColor)
            }
        }

        val dataSet = BarDataSet(entries, "Water Intake").apply {
            setColors(colors)
            valueTextColor = ContextCompat.getColor(requireContext(), R.color.on_surface)
            valueTextSize = 11f
            valueFormatter = object : ValueFormatter() {
                override fun getFormattedValue(value: Float): String {
                    return if (value > 0) "${value.toInt()}" else ""
                }
            }
        }

        val barData = BarData(dataSet).apply {
            barWidth = 0.5f
        }

        binding.barChartWeekly.xAxis.valueFormatter = IndexAxisValueFormatter(labels)
        binding.barChartWeekly.data = barData
        binding.barChartWeekly.animateY(800)
        binding.barChartWeekly.invalidate()
    }

    override fun onResume() {
        super.onResume()
        viewModel.loadStatistics()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
