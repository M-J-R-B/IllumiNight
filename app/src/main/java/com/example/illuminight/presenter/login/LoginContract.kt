package com.example.illuminight.presenter.login

interface LoginContract {
    interface View {
        fun showEmailError(message: String?)
        fun showPasswordError(message: String?)
        fun showLoading(show: Boolean)
        fun showGeneralError(message: String)
        fun navigateToHome()
        fun navigateToRegister()
    }
    interface Presenter {
        fun attach(view: View)
        fun detach()
        fun onLoginClicked(email: String, password: String)
        fun onRegisterLinkClicked()
    }
}
