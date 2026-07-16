package com.example.goaltracker.model

data class GoalModel(
    val id: String = "",
    val title: String = "",
    val deadline: String = "",
    val createdAt: Long = System.currentTimeMillis(),
    val completed: Boolean = false
)