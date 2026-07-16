package com.example.goaltracker.repo

import com.example.goaltracker.model.GoalModel
import kotlinx.coroutines.flow.StateFlow

interface GoalRepo {

    val goals: StateFlow<List<GoalModel>>

    fun addGoal(goal: GoalModel)

    fun loadGoals()

    fun deleteGoal(goal: GoalModel)
}