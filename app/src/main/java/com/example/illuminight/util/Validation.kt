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

    fun passwordError(password: String): String? = when {
        password.length < 8 -> "Min 8 characters"
        !password.any { it.isDigit() } -> "Add at least 1 number"
        else -> null
    }
}
