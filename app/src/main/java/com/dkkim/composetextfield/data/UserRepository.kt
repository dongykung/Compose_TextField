package com.dkkim.composetextfield.data

import kotlinx.coroutines.delay

class UserRepository {

    private val userNameList = listOf("android", "android2", "android3")

    suspend fun isUsernameAvailable(username: String): Boolean {
        delay(10L)
        return !userNameList.contains(username)
    }

    fun isUsernameCorrect(username: String): Boolean {
        return username.length >= 10
    }
}