package com.gaizkafrost.ejercicioparque

import android.os.Build
import android.os.Bundle
import android.util.Log
import android.widget.ArrayAdapter
import android.widget.Toast
import com.gaizkafrost.ejercicioparque.databinding.ActivityMainBinding

class MainActivity : BaseActivity() {

    private lateinit var binding: ActivityMainBinding
    // Variable para guardar el parque que estamos editando, si lo hubiera.
    private var parkeSeleccionado: Park? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // --- CONFIGURACIÓN DE LOS DESPLEGABLES (SPINNERS) ---
        // Primero, creamos el adaptador una sola vez.
        val spinnerAdapter = ArrayAdapter.createFromResource(
            this,
            R.array.horas_array,
            android.R.layout.simple_spinner_item
        ).also { adapter ->
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }
        // Luego, lo asignamos a ambos spinners.
        binding.openingTimeSpinner.adapter = spinnerAdapter
        binding.closingTimeSpinner.adapter = spinnerAdapter

        // --- INICIO DE LA LÓGICA PARA RECIBIR Y RELLENAR DATOS ---

        // 1. Intenta obtener el objeto "Park" que se envió desde la otra actividad.
        parkeSeleccionado = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getSerializableExtra("PARK_EXTRA", Park::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getSerializableExtra("PARK_EXTRA") as? Park
        }

        // 2. Si `parkeSeleccionado` no es nulo, significa que venimos de editar.
        if (parkeSeleccionado != null) {
            title = "Editar Parque" // Cambia el título de la barra superior.
            rellenarCampos(parkeSeleccionado!!, spinnerAdapter) // Llama a la función para rellenar la UI.
        } else {
            title = "Añadir Nuevo Parque" // Si no, estamos creando un parque nuevo.
        }

        // --- FIN DE LA LÓGICA ---


        // --- CONFIGURACIÓN DEL BOTÓN "GUARDAR" ---
        binding.buttonSave.setOnClickListener {
            // (Tu lógica de guardado actual está bien como ejemplo)
            val nombre = binding.nameTextView.text.toString()
            val descripcion = binding.descriptionTextView.text.toString()
            // ... resto del código ...

            Toast.makeText(this, "Datos del parque '$nombre' guardados.", Toast.LENGTH_LONG).show()

            // Aquí iría la lógica para actualizar el objeto Park en la lista
            // y luego volver a la pantalla anterior.
        }
    }

    /**
     * Función que recibe un objeto Park y rellena todos los campos de la interfaz.
     */
    private fun rellenarCampos(park: Park, adapter: ArrayAdapter<CharSequence>) {
        // Rellenar campos de texto
        binding.nameTextView.setText(park.name)
        binding.descriptionTextView.setText(park.description)
        binding.phoneTextView.setText(park.phone)


        // Seleccionar los valores correctos en los Spinners
        val openingTimePosition = adapter.getPosition(park.openingTime)
        if (openingTimePosition >= 0) {
            binding.openingTimeSpinner.setSelection(openingTimePosition)
        }

        val closingTimePosition = adapter.getPosition(park.closingTime)
        if (closingTimePosition >= 0) {
            binding.closingTimeSpinner.setSelection(closingTimePosition)
        }

        // Marcar los CheckBoxes
        // Los nombres de tus CheckBox son checkBox, checkBox2, checkBox3. Adáptalos si es necesario.
        binding.checkBox2.isChecked = park.sports ?: false      // Asumo que checkBox2 es para Deportes
        binding.checkBox3.isChecked = park.children ?: false   // Asumo que checkBox3 es para Infantil/Atracciones // Asumo que checkBox es para Bar/Restauración
    }
}

