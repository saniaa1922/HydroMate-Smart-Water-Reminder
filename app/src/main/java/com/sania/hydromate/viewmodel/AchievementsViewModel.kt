package com.sania.hydromate.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.sania.hydromate.data.model.Achievement
import com.sania.hydromate.data.repository.HydroMateRepository

class AchievementsViewModel(
    private val repository: HydroMateRepository
) : ViewModel() {

    val allAchievements: LiveData<List<Achievement>> = repository.allAchievements
}
