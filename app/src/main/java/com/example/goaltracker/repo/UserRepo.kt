package com.example.goaltracker.repo

import com.example.goaltracker.model.UserModel

interface UserRepo {

    fun login(
        email: String,
        password: String,
        callback: (Boolean, String) -> Unit
    )

    fun register(
        email: String,
        password: String,
        callback: (Boolean, String, String) -> Unit
    )

    fun forgetPassword(
        email: String,
        callback: (Boolean, String) -> Unit
    )
    fun addUser(
        id: String,
        userModel: UserModel,
        callback: (Boolean, String) -> Unit
    )

    fun getUserById(
        id: String,
        callback: (Boolean, String, UserModel?) -> Unit
    )

    fun getAllUser(
        callback: (Boolean, String, List<UserModel?>) -> Unit
    )

    fun editProfile(
        id: String,
        userModel: UserModel,
        callback: (Boolean, String) -> Unit
    )

    fun delteUser(
        id: String,
        callback: (Boolean, String) -> Unit
    )
    fun changePassword(
        currentPassword: String,
        newPassword: String,
        callback: (Boolean, String) -> Unit
    )

    fun logout(
        callback: (Boolean, String) -> Unit
    )
}