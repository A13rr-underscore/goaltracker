package com.example.goaltracker.viewModel

import androidx.lifecycle.ViewModel
import com.example.goaltracker.model.GoalModel
import com.example.goaltracker.repo.GoalRepoImplementation
import kotlinx.coroutines.flow.StateFlow
import android.util.Log
class GoalViewModel : ViewModel() {

    private val repository = GoalRepoImplementation()

    val goals = repository.goals

    init {
        repository.loadGoals()
    }

    fun addGoal(title: String, deadline: String) {

        Log.d("GOAL", "addGoal() called")

        val goal = GoalModel(
            id = System.currentTimeMillis().toString(),
            title = title,
            deadline = deadline,
            createdAt = System.currentTimeMillis(),
            completed = false
        )

        repository.addGoal(goal)
    }

    fun deleteGoal(goal: GoalModel) {
        repository.deleteGoal(goal)
    }
}