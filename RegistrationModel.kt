package com.example.registromvp.mvp

class RegistrationModel : RegistrationContract.Model {

    companion object {
        private const val BASE_FEE = 2500.0
        private const val DISCOUNT_HIGH = 0.25 // 25%
        private const val DISCOUNT_MEDIUM = 0.10 // 10%
    }

    override fun calculateRegistrationFee(average: Double): Double {
        val discount = when {
            average >= 9.5 -> DISCOUNT_HIGH
            average >= 9.0 -> DISCOUNT_MEDIUM
            else -> 0.0
        }
        return BASE_FEE * (1 - discount)
    }
}