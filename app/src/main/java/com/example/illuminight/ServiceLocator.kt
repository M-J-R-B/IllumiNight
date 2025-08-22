package com.example.illuminight

import android.content.Context
import com.example.illuminight.data.AuthRepository
import com.example.illuminight.data.InMemoryAuthRepository

object ServiceLocator {
    private lateinit var appContext: Context
    val authRepository: AuthRepository by lazy { InMemoryAuthRepository(appContext) }

    fun init(context: Context) {
        appContext = context.applicationContext
    }
}
