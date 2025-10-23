package com.example.registromvp

import com.example.registromvp.R
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class ResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val tvNombreEstudiante: TextView = findViewById(R.id.tvNombreEstudiante)
        val tvCarrera: TextView = findViewById(R.id.tvCarrera)
        val tvPromedio: TextView = findViewById(R.id.tvPromedio)
        val tvMontoFinal: TextView = findViewById(R.id.tvMontoFinal)

        val extras = intent.extras

        if (extras != null) {
            val name = extras.getString("EXTRA_NAME", "N/A")
            val career = extras.getString("EXTRA_CAREER", "N/A")
            val average = extras.getDouble("EXTRA_AVERAGE", 0.0)
            val amount = extras.getDouble("EXTRA_AMOUNT", 0.0)

            val amountString = String.format(Locale.US, "$%.2f", amount)

            tvNombreEstudiante.text = "Nombre: $name"
            tvCarrera.text = "Carrera: $career"
            tvPromedio.text = "Promedio: $average"
            tvMontoFinal.text = "Monto a Pagar: $amountString"
        }
    }
}