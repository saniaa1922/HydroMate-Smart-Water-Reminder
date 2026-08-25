package com.sania.hydromate.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sania.hydromate.data.model.DailySummary
import com.sania.hydromate.data.repository.HydroMateRepository
import com.sania.hydromate.data.repository.PreferencesRepository
import kotlinx.coroutines.launch

class StatisticsViewModel(
    private val repository: HydroMateRepository,
    private val preferencesRepository: PreferencesRepository
) : ViewModel() {

    private val _weeklySummaries = MutableLiveData<List<DailySummary>>()
    val weeklySummaries: LiveData<List<DailySummary>> = _weeklySummaries

    private val _avgDailyIntake = MutableLiveData<Float>()
    val avgDailyIntake: LiveData<Float> = _avgDailyIntake

    private val _bestDayInfo = MutableLiveData<String>()
    val bestDayInfo: LiveData<String> = _bestDayInfo

    private val _longestStreak = MutableLiveData<Int>()
    val longestStreak: LiveData<Int> = _longestStreak

    fun loadStatistics() {
        viewModelScope.launch {
            val goal = preferencesRepository.dailyGoalMl
            val list = repository.getWeeklyStatistics(goal)
            _weeklySummaries.postValue(list)

            // Compute Average
            val validDays = list.filter { it.totalAmountMl > 0 }
            val avg = if (validDays.isNotEmpty()) {
                list.map { it.totalAmountMl }.average().toFloat() / 1000f
            } else {
                0f
            }
            _avgDailyIntake.postValue(avg)

            // Compute Best Day
            val best = list.maxByOrNull { it.totalAmountMl }
            if (best != null && best.totalAmountMl > 0) {
                _bestDayInfo.postValue("${best.dayLabel} (${String.format("%.1f", best.totalAmountMl / 1000f)} L)")
            } else {
                _bestDayInfo.postValue("No data yet")
            }

            // Longest streak
            val streak = repository.calculateLongestStreak(goal)
            _longestStreak.postValue(streak)
        }
    }
}
