package com.sania.hydromate.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sania.hydromate.data.model.WaterIntake
import com.sania.hydromate.data.repository.HydroMateRepository
import com.sania.hydromate.data.repository.PreferencesRepository
import kotlinx.coroutines.launch

class HistoryViewModel(
    private val repository: HydroMateRepository,
    private val preferencesRepository: PreferencesRepository
) : ViewModel() {

    val allIntakes: LiveData<List<WaterIntake>> = repository.allIntakes
    val todayTotal: LiveData<Int?> = repository.getTodayTotalIntake()

    val dailyGoal: Int
        get() = preferencesRepository.dailyGoalMl

    fun deleteIntake(intake: WaterIntake) {
        viewModelScope.launch {
            repository.deleteIntake(intake)
        }
    }

    fun undoDelete(intake: WaterIntake) {
        viewModelScope.launch {
            repository.logIntake(intake)
        }
    }
}
