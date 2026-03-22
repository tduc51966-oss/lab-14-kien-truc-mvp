package com.example.lab14kientrucmvp

interface LoginView {
    fun showLoading()
    fun hideLoading()
    fun loginSuccess(message: String)
    fun loginError(error: String)
}