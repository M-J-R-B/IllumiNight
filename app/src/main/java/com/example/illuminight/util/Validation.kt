package com.example.illuminight.util

object Validation {
    private val EMAIL_REGEX = """^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$""".toRegex()

    fun nameError(name: String): String? = when {
        name.isBlank() -> "Name is required"
        name.trim().length < 2 -> "Name is too short"
        else -> null
    }

    fun emailError(email: String): String? = when {
        email.isBlank() -> "Email is required"
        !EMAIL_REGEX.matches(email.trim()) -> "Invalid email"
        else -> null
    }


    fun passwordErrorForLogin(password: String): String? = when {
        password.isBlank() -> "Password is required"
        password.length < 8 -> "Min 8 characters"
        !password.any { it.isLetter() } -> "Add at least 1 letter"
        !password.any { it.isDigit() } -> "Add at least 1 number"
        !password.any { it in "!@#$%^&*()_+-=[]{}|;:,.<>?" } -> "Add at least 1 special character"
        else -> null
    }

    fun passwordErrorForRegistration(password: String): String? = when {
        password.isBlank() -> "Password is required"
        password.length < 8 -> "Min 8 characters"
        !password.any { it.isLetter() } -> "Add at least 1 letter"
        !password.any { it.isDigit() } -> "Add at least 1 number"
        !password.any { it in "!@#$%^&*()_+-=[]{}|;:,.<>?" } -> "Add at least 1 special character"
        password.length > 50 -> "Max 50 characters"
        hasRepeatingPattern(password) -> "Avoid repeating patterns"
        else -> null
    }

    private fun hasRepeatingPattern(password: String): Boolean {
        if (password.length < 3) return false
        for (i in 1..password.length / 2) {
            val pattern = password.substring(0, i)
            if (password.startsWith(pattern.repeat(3))) {
                return true
            }
        }
        return false
    }
}
