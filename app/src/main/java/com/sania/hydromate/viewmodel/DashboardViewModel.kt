package com.sania.hydromate.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sania.hydromate.data.model.BeverageType
import com.sania.hydromate.data.model.WaterIntake
import com.sania.hydromate.data.repository.HydroMateRepository
import com.sania.hydromate.data.repository.PreferencesRepository
import kotlinx.coroutines.launch

class DashboardViewModel(
    private val repository: HydroMateRepository,
    private val preferencesRepository: PreferencesRepository
) : ViewModel() {

    val todayTotal: LiveData<Int?> = repository.getTodayTotalIntake()

    private val _currentStreak = MutableLiveData<Int>()
    val currentStreak: LiveData<Int> = _currentStreak

    val dailyGoal: Int
        get() = preferencesRepository.dailyGoalMl

    val userName: String
        get() = preferencesRepository.userName

    init {
        refreshStreak()
    }

    fun refreshStreak() {
        viewModelScope.launch {
            val streak = repository.calculateCurrentStreak(dailyGoal)
            _currentStreak.postValue(streak)
        }
    }

    fun logWater(amountMl: Int, beverageType: BeverageType = BeverageType.WATER) {
        viewModelScope.launch {
            repository.logIntake(
                WaterIntake(
                    amountMl = amountMl,
                    timestamp = System.currentTimeMillis(),
                    beverageType = beverageType.name,
                    note = "Logged via Dashboard"
                )
            )
            refreshStreak()
        }
    }
}
