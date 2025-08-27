package com.example.illuminight.presenter.register

import com.example.illuminight.data.AuthRepository
import com.example.illuminight.util.Validation
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

class RegisterPresenter(private val repo: AuthRepository) : RegisterContract.Presenter {
    private var view: RegisterContract.View? = null
    private val scope = CoroutineScope(Dispatchers.Main)
    private var job: Job? = null

    override fun attach(view: RegisterContract.View) { this.view = view }
    override fun detach() { this.view = null; job?.cancel() }

    override fun onRegisterClicked(name: String, email: String, password: String, confirm: String) {
        val nameErr = Validation.nameError(name)
        val emailErr = Validation.emailError(email)
        val passErr = Validation.passwordErrorForRegistration(password)
        val confirmErr = if (confirm != password) "Passwords do not match" else null

        view?.showNameError(nameErr)
        view?.showEmailError(emailErr)
        view?.showPasswordError(passErr)
        view?.showConfirmError(confirmErr)
        if (nameErr != null || emailErr != null || passErr != null || confirmErr != null) return

        view?.showLoading(true)
        job = scope.launch {
            val result = repo.register(name.trim(), email.trim(), password)
            view?.showLoading(false)
            result.onSuccess { view?.showRegisteredAndGoToLogin() }
                .onFailure { view?.showGeneralError(it.message ?: "Registration failed") }
        }
    }
}
