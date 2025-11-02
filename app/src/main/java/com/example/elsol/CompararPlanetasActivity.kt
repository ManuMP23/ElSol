package com.example.elsol

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.appbar.MaterialToolbar

data class Planet(
    val name: String,
    val diameter: Double,
    val distance: Double,
    val density: Double
)

class ComparePlanetsActivity : AppCompatActivity() {

    private val planets = listOf(
        Planet("Mercurio", 0.382, 0.387, 5400.0),
        Planet("Venus", 0.949, 0.723, 5250.0),
        Planet("Tierra", 1.0, 1.0, 5520.0),
        Planet("Marte", 0.53, 1.524, 3960.0),
        Planet("Júpiter", 11.2, 5.203, 1350.0),
        Planet("Saturno", 9.41, 9.539, 700.0),
        Planet("Urano", 3.98, 19.182, 1200.0),
        Planet("Neptuno", 3.81, 30.107, 1500.0),
        Planet("Plutón", 0.38, 39.44, 575.0)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_comparar_planetas)

        val toolbar: MaterialToolbar = findViewById(R.id.materialToolbar)
        toolbar.setNavigationOnClickListener { finish() }

        val names = planets.map { it.name }
        val adapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, names)

        val planet1: AutoCompleteTextView = findViewById(R.id.planet1)
        val planet2: AutoCompleteTextView = findViewById(R.id.planet2)

        planet1.setAdapter(adapter)
        planet2.setAdapter(adapter)

        // Forzar despliegue al tocar
        planet1.setOnClickListener { planet1.showDropDown() }
        planet2.setOnClickListener { planet2.showDropDown() }

        val name1: TextView = findViewById(R.id.planetName1)
        val name2: TextView = findViewById(R.id.planetName2)
        val diameter1: TextView = findViewById(R.id.diameter1)
        val diameter2: TextView = findViewById(R.id.diameter2)
        val distance1: TextView = findViewById(R.id.distance1)
        val distance2: TextView = findViewById(R.id.distance2)
        val density1: TextView = findViewById(R.id.density1)
        val density2: TextView = findViewById(R.id.density2)

        fun updateTable() {
            val p1 = planets.find { it.name == planet1.text.toString() }
            val p2 = planets.find { it.name == planet2.text.toString() }

            name1.text = p1?.name ?: "—"
            name2.text = p2?.name ?: "—"
            diameter1.text = p1?.diameter?.toString() ?: ""
            diameter2.text = p2?.diameter?.toString() ?: ""
            distance1.text = p1?.distance?.toString() ?: ""
            distance2.text = p2?.distance?.toString() ?: ""
            density1.text = p1?.density?.toString() ?: ""
            density2.text = p2?.density?.toString() ?: ""
        }

        planet1.setOnItemClickListener { _, _, _, _ ->
            planet1.clearFocus()
            updateTable()
        }

        planet2.setOnItemClickListener { _, _, _, _ ->
            planet2.clearFocus()
            updateTable()
        }
    }
}
