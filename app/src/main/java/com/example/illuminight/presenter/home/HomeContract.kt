package com.example.illuminight.presenter.home

interface HomeContract {
    interface View {
        fun showWelcome(name: String)
        fun showItems(items: List<String>)
        fun showMessage(message: String)
        fun goToLogin()
        fun showBulbState(on: Boolean)
    }
    interface Presenter {
        fun attach(view: View)
        fun detach()
        fun load()
        fun onLogout()
    }
}
