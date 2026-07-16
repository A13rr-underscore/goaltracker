package com.example.goaltracker.repo

import com.example.goaltracker.model.GoalModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class GoalRepoImplementation : GoalRepo {

    private val auth = FirebaseAuth.getInstance()

    private val _goals = MutableStateFlow<List<GoalModel>>(emptyList())

    override val goals: StateFlow<List<GoalModel>>
        get() = _goals

    private fun getGoalReference(): DatabaseReference? {

        val uid = auth.currentUser?.uid ?: return null

        return FirebaseDatabase.getInstance()
            .reference
            .child("users")
            .child(uid)
            .child("Goals")
    }

    override fun addGoal(goal: GoalModel) {

        getGoalReference()?.child(goal.id)?.setValue(goal)
    }

    override fun loadGoals() {

        val reference = getGoalReference() ?: return

        reference.addValueEventListener(object : ValueEventListener {

            override fun onDataChange(snapshot: DataSnapshot) {

                val goalList = mutableListOf<GoalModel>()

                for (goalSnapshot in snapshot.children) {

                    val goal =
                        goalSnapshot.getValue(GoalModel::class.java)

                    if (goal != null) {
                        goalList.add(goal)
                    }
                }

                _goals.value = goalList
            }

            override fun onCancelled(error: DatabaseError) {
                // Optional: Log the error
            }
        })
    }

    override fun deleteGoal(goal: GoalModel) {

        getGoalReference()?.child(goal.id)?.removeValue()
    }
}

