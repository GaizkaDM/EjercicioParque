package com.gaizkafrost.ejercicioparque

import android.os.Bundle

// Cambia AppCompatActivity por BaseActivity
class ContactActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.contact_activity)

        // (Opcional) Cambia el título de la barra superior
        title = "Información General"
    }
    // ¡No necesitas añadir aquí el código del menú! Ya lo hereda de BaseActivity.
}
