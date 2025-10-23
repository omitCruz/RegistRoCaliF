package com.example.registromvp.mvp

class RegistrationPresenter(
    private var view: RegistrationContract.View?,
    private val model: RegistrationContract.Model
) : RegistrationContract.Presenter {

    override fun onRegisterButtonClicked(
        matricula: String,
        name: String,
        averageString: String,
        career: String
    ) {

        if (matricula.isEmpty() || name.isEmpty() || averageString.isEmpty()) {
            view?.showError("Todos los campos son obligatorios")
            return
        }

        val average = averageString.toDoubleOrNull()
        if (average == null || average < 0.0 || average > 10.0) {
            view?.showError("El promedio debe ser un número válido entre 0 y 10")
            return
        }

        val finalAmount = model.calculateRegistrationFee(average)

        view?.showRegistrationResult(name, career, average, finalAmount)
    }

    override fun onDestroy() {
        view = null
    }
}