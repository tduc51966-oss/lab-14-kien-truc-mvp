package com.example.lab14kientrucmvp

import android.os.Handler
import android.os.Looper

class LoginPresenter(private val view: LoginView) {

    fun login(username: String, password: String) {
        if (username.isEmpty() || password.isEmpty()) {
            view.loginError("Vui lòng nhập đầy đủ thông tin")
            return
        }

        view.showLoading()

        // Giả lập gọi API với delay 2 giây
        Handler(Looper.getMainLooper()).postDelayed({
            view.hideLoading()
            if (username == "admin" && password == "123456") {
                view.loginSuccess("Đăng nhập thành công!")
            } else {
                view.loginError("Tài khoản hoặc mật khẩu không đúng")
            }
        }, 2000)
    }
}