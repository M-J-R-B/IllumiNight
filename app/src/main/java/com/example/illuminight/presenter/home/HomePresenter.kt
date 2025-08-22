package com.example.illuminight.presenter.home

import com.example.illuminight.data.AuthRepository

class HomePresenter(private val repo: AuthRepository) : HomeContract.Presenter {
    private var view: HomeContract.View? = null

    override fun attach(view: HomeContract.View) {
        this.view = view
    }

    override fun detach() { view = null }

    override fun load() {
        val name = repo.currentUserName() ?: "Guest"
        view?.showWelcome(name)
        view?.showItems(repo.getHomeItems())
        repo.observeLightState { state ->
            view?.showBulbState(state)
        }
    }

    override fun onLogout() {
        repo.logout()
        view?.goToLogin()
    }
}
