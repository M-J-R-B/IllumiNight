package com.example.illuminight.data

import android.content.Context
import android.content.SharedPreferences
import kotlinx.coroutines.delay

class InMemoryAuthRepository(private val context: Context) : AuthRepository {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("auth_prefs", Context.MODE_PRIVATE)

    // VERY simple in-memory user store for demo (email -> Pair(name, password))
    private val users = mutableMapOf<String, Pair<String, String>>()

    override suspend fun login(email: String, password: String): Result<User> {
        delay(400) // simulate I/O
        val user = users[email]
        return if (user != null && user.second == password) {
            prefs.edit().putString(KEY_CURRENT_NAME, user.first).apply()
            prefs.edit().putString(KEY_CURRENT_EMAIL, email).apply()
            Result.success(User(user.first, email))
        } else Result.failure(IllegalArgumentException("Invalid credentials"))
    }

    override suspend fun register(name: String, email: String, password: String): Result<Unit> {
        delay(400)
        if (users.containsKey(email)) return Result.failure(IllegalStateException("Email already registered"))
        users[email] = name to password
        return Result.success(Unit)
    }

    override fun isLoggedIn(): Boolean = prefs.getString(KEY_CURRENT_EMAIL, null) != null

    override fun currentUserName(): String? = prefs.getString(KEY_CURRENT_NAME, null)

    override fun logout() {
        prefs.edit().remove(KEY_CURRENT_NAME).remove(KEY_CURRENT_EMAIL).apply()
    }

    override fun getHomeItems(): List<String> = listOf(
        "Scene: Porch Light – Auto 15s OFF",
        "Scene: Garden Path – Motion Triggered",
        "Scene: Garage Entry – Night Only",
        "Scene: Backyard Party – Manual Override"
    )

    companion object {
        private const val KEY_CURRENT_NAME = "current_name"
        private const val KEY_CURRENT_EMAIL = "current_email"
    }

    private var lightOn = false


    override fun observeLightState(callback: (Boolean) -> Unit) {
        val handler = android.os.Handler(context.mainLooper)
        val runnable = object : Runnable {
            override fun run() {
// Mock toggle every 5 seconds
                lightOn = !lightOn
                callback(lightOn)
                handler.postDelayed(this, 5000)
            }
        }
        handler.post(runnable)
    }
}
