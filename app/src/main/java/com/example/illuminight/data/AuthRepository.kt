package com.example.illuminight.data

interface AuthRepository {
    suspend fun login(email: String, password: String): Result<User>
    suspend fun register(name: String, email: String, password: String): Result<Unit>
    fun isLoggedIn(): Boolean
    fun currentUserName(): String?
    fun logout()
    fun clearAllUsers()
    fun getHomeItems(): List<String>
    fun observeLightState(callback: (Boolean) -> Unit)
}
