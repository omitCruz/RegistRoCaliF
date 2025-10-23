package com.example.registromvp.mvp

interface RegistrationContract {

    interface View {
        fun showRegistrationResult(
            name: String,
            career: String,
            average: Double,
            finalAmount: Double
        )
        fun showError(message: String)
    }

    interface Presenter {
        fun onRegisterButtonClicked(
            matricula: String,
            name: String,
            averageString: String,
            career: String
        )
        fun onDestroy()
    }

    interface Model {
        fun calculateRegistrationFee(average: Double): Double
    }
}