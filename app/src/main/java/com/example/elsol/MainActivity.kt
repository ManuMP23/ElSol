package com.example.elsol

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.appbar.MaterialToolbar

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Configurar la Toolbar
        val toolbar: MaterialToolbar = findViewById(R.id.topAppBar)
        setSupportActionBar(toolbar)
        supportActionBar?.title = "El Sol"

        // Configurar el RecyclerView
        val recyclerView: RecyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = GridLayoutManager(this, 2)

        val items = mutableListOf(
            SolarItem(R.drawable.corona_solar, "corona solar"),
            SolarItem(R.drawable.erupcionsolar, "erupción solar"),
            SolarItem(R.drawable.espiculas, "espículas"),
            SolarItem(R.drawable.filamentos, "filamentos"),
            SolarItem(R.drawable.magnetosfera, "magnetosfera"),
            SolarItem(R.drawable.manchasolar, "manchas solares")
        )

        recyclerView.adapter = SolarAdapter(items)


        recyclerView.adapter = SolarAdapter(items)
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_topbar, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_compare -> {
                val intent = Intent(this, ComparePlanetsActivity::class.java)
                startActivity(intent)
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

}
