package com.gaizkafrost.ejercicioparque

import android.os.Bundle

// Cambia AppCompatActivity por BaseActivity
class InfoActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.info_activity)

        // (Opcional) Cambia el título de la barra superior
        title = "Página de Contacto"
    }
    // ¡No necesitas añadir aquí el código del menú! Ya lo hereda de BaseActivity.
}
