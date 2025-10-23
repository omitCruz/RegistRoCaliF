package com.example.registromvp

import com.example.registromvp.mvp.RegistrationContract
import com.example.registromvp.mvp.RegistrationModel
import com.example.registromvp.mvp.RegistrationPresenter
import com.example.registromvp.R

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity(), RegistrationContract.View {

    private lateinit var etMatricula: EditText
    private lateinit var etNombre: EditText
    private lateinit var etPromedio: EditText
    private lateinit var spinnerCarrera: Spinner
    private lateinit var btnEnviar: Button

    private lateinit var presenter: RegistrationContract.Presenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        presenter = RegistrationPresenter(this, RegistrationModel())

        etMatricula = findViewById(R.id.etMatricula)
        etNombre = findViewById(R.id.etNombre)
        etPromedio = findViewById(R.id.etPromedio)
        spinnerCarrera = findViewById(R.id.spinnerCarrera)
        btnEnviar = findViewById(R.id.btnEnviar)

        setupSpinner()

        btnEnviar.setOnClickListener {
            presenter.onRegisterButtonClicked(
                matricula = etMatricula.text.toString(),
                name = etNombre.text.toString(),
                averageString = etPromedio.text.toString(),
                career = spinnerCarrera.selectedItem.toString()
            )
        }
    }

    private fun setupSpinner() {
        ArrayAdapter.createFromResource(
            this,
            R.array.carreras_array,
            android.R.layout.simple_spinner_item
        ).also { adapter ->
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            spinnerCarrera.adapter = adapter
        }
    }

    override fun showRegistrationResult(
        name: String,
        career: String,
        average: Double,
        finalAmount: Double
    ) {
        val intent = Intent(this, ResultActivity::class.java).apply {
            putExtra("EXTRA_NAME", name)
            putExtra("EXTRA_CAREER", career)
            putExtra("EXTRA_AVERAGE", average)
            putExtra("EXTRA_AMOUNT", finalAmount)
        }
        startActivity(intent)
    }

    override fun showError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }

    override fun onDestroy() {
        presenter.onDestroy()
        super.onDestroy()
    }
}