package com.example.goaltracker.model

data class UserModel(
    val id: String = "",
    val username: String = "",
    val email: String = ""
) {
    fun toMap(): Map<String, Any?> {
        return mapOf(
            "id" to id,
            "username" to username,
            "email" to email
        )
    }
}