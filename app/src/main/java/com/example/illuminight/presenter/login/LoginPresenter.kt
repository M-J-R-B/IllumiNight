package com.example.illuminight.presenter.login

import com.example.illuminight.data.AuthRepository
import com.example.illuminight.util.Validation
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

class LoginPresenter(private val repo: AuthRepository) : LoginContract.Presenter {
    private var view: LoginContract.View? = null
    private val scope = CoroutineScope(Dispatchers.Main)
    private var job: Job? = null

    override fun attach(view: LoginContract.View) { this.view = view }
    override fun detach() { this.view = null; job?.cancel() }

    override fun onLoginClicked(email: String, password: String) {
        val emailErr = Validation.emailError(email)
        val passErr = Validation.passwordErrorForLogin(password)
        view?.showEmailError(emailErr)
        view?.showPasswordError(passErr)
        if (emailErr != null || passErr != null) return

        view?.showLoading(true)
        job = scope.launch {
            val result = repo.login(email.trim(), password)
            view?.showLoading(false)
            result.onSuccess { view?.navigateToHome() }
                .onFailure { view?.showGeneralError(it.message ?: "Login failed") }
        }
    }

    override fun onRegisterLinkClicked() { view?.navigateToRegister() }
}
