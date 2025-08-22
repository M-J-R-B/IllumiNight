package com.example.illuminight.presenter.register

interface RegisterContract {
    interface View {
        fun showNameError(message: String?)
        fun showEmailError(message: String?)
        fun showPasswordError(message: String?)
        fun showConfirmError(message: String?)
        fun showLoading(show: Boolean)
        fun showGeneralError(message: String)
        fun showRegisteredAndGoToLogin()
    }
    interface Presenter {
        fun attach(view: View)
        fun detach()
        fun onRegisterClicked(name: String, email: String, password: String, confirm: String)
    }
}
