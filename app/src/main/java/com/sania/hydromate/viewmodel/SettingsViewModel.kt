package com.sania.hydromate.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sania.hydromate.data.model.User
import com.sania.hydromate.data.repository.HydroMateRepository
import com.sania.hydromate.data.repository.PreferencesRepository
import kotlinx.coroutines.launch

class SettingsViewModel(
    private val repository: HydroMateRepository,
    private val preferencesRepository: PreferencesRepository
) : ViewModel() {

    val user: LiveData<User?> = repository.user

    private val _notificationsEnabled = MutableLiveData<Boolean>()
    val notificationsEnabled: LiveData<Boolean> = _notificationsEnabled

    private val _reminderInterval = MutableLiveData<Int>()
    val reminderInterval: LiveData<Int> = _reminderInterval

    private val _isDarkMode = MutableLiveData<Boolean>()
    val isDarkMode: LiveData<Boolean> = _isDarkMode

    init {
        _notificationsEnabled.value = preferencesRepository.notificationsEnabled
        _reminderInterval.value = preferencesRepository.reminderIntervalMinutes
        _isDarkMode.value = preferencesRepository.isDarkMode
    }

    fun setNotificationsEnabled(enabled: Boolean) {
        preferencesRepository.notificationsEnabled = enabled
        _notificationsEnabled.value = enabled
    }

    fun setReminderInterval(minutes: Int) {
        preferencesRepository.reminderIntervalMinutes = minutes
        _reminderInterval.value = minutes
    }

    fun setDarkMode(darkMode: Boolean) {
        preferencesRepository.isDarkMode = darkMode
        _isDarkMode.value = darkMode
    }

    fun updateProfile(name: String, weight: Float, dailyGoalMl: Int) {
        viewModelScope.launch {
            val updatedUser = User(
                id = 1,
                name = name,
                weightKg = weight,
                dailyGoalMl = dailyGoalMl,
                wakeupTime = preferencesRepository.wakeupTime,
                sleepTime = preferencesRepository.sleepTime,
                reminderIntervalMinutes = preferencesRepository.reminderIntervalMinutes,
                notificationsEnabled = preferencesRepository.notificationsEnabled,
                darkModeEnabled = preferencesRepository.isDarkMode
            )
            repository.saveUser(updatedUser)
        }
    }

    fun resetAllData(onComplete: () -> Unit) {
        viewModelScope.launch {
            repository.resetAllData()
            onComplete()
        }
    }
}
