package com.sania.hydromate.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sania.hydromate.data.model.User
import com.sania.hydromate.data.repository.HydroMateRepository
import com.sania.hydromate.data.repository.PreferencesRepository
import com.sania.hydromate.utils.DateTimeUtils
import kotlinx.coroutines.launch

class OnboardingViewModel(
    private val repository: HydroMateRepository,
    private val preferencesRepository: PreferencesRepository
) : ViewModel() {

    private val _suggestedGoal = MutableLiveData<Int>()
    val suggestedGoal: LiveData<Int> = _suggestedGoal

    init {
        _suggestedGoal.value = DateTimeUtils.calculateGoalFromWeight(70f)
    }

    fun onWeightChanged(weightKg: Float) {
        val calculated = DateTimeUtils.calculateGoalFromWeight(weightKg)
        _suggestedGoal.value = calculated
    }

    fun completeOnboarding(
        name: String,
        weightKg: Float,
        wakeupTime: String,
        sleepTime: String,
        onSuccess: () -> Unit
    ) {
        val goal = _suggestedGoal.value ?: 2500
        val user = User(
            id = 1,
            name = name.ifBlank { "Alex" },
            weightKg = weightKg,
            dailyGoalMl = goal,
            wakeupTime = wakeupTime,
            sleepTime = sleepTime,
            reminderIntervalMinutes = 60,
            notificationsEnabled = true,
            darkModeEnabled = false
        )

        viewModelScope.launch {
            repository.saveUser(user)
            preferencesRepository.isOnboardingCompleted = true
            onSuccess()
        }
    }
}
