package com.gaizkafrost.ejercicioparque

import android.content.Intent
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity

// Importamos las clases a las que vamos a navegar


// La palabra 'open' permite que otras clases hereden de esta
abstract class BaseActivity : AppCompatActivity() {

    // 1. Cargamos el menú en la barra de la aplicación
    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        val inflater: MenuInflater = menuInflater
        inflater.inflate(R.menu.menu, menu)
        return true
    }

    // 2. Gestionamos los clics en las opciones del menú
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_main -> {
                // Si no estamos ya en MainActivity, vamos a ella
                if (this !is MainActivity) {
                    val intent = Intent(this, MainActivity::class.java)
                    startActivity(intent)
                }
                true
            }
            R.id.action_info -> {
                // CORRECCIÓN: Usar InfoActivity en lugar de MainActivity2
                if (this !is InfoActivity) {
                    val intent = Intent(this, InfoActivity::class.java)
                    startActivity(intent)
                }
                true
            }
            R.id.action_contact -> {
                // CORRECCIÓN: Usar ContactActivity en lugar de MainActivity3
                if (this !is ContactActivity) {
                    val intent = Intent(this, ContactActivity::class.java)
                    startActivity(intent)
                }
                true
            }
            R.id.action_lista -> {
                // CORRECCIÓN: Usar ContactActivity en lugar de MainActivity3
                if (this !is ParkRecycleActivity ) {
                    val intent = Intent(this, ParkRecycleActivity::class.java)
                    startActivity(intent)
                }
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
