package com.gaizkafrost.ejercicioparque

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.gaizkafrost.ejercicioparque.databinding.ActivityParkRecycleBinding

class ParkRecycleActivity : BaseActivity() {

    private lateinit var binding: ActivityParkRecycleBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityParkRecycleBinding.inflate(layoutInflater)
        setContentView(binding.root)

        title = "Galería de Parques"


        // Carga la lista en el singleton Parks
         Parks.cargar(context = this, resource = R.raw.parks)

        // Crear el adaptador y asignarlo al RecyclerView

        val adapter = AdaptadorParques(

            eventListenerClick = { park, view ->
                Toast.makeText(this, "Click en ${park.name}", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, MainActivity::class.java)
                intent.putExtra("PARK_EXTRA", park)

                startActivity(intent)

            },
            eventListenerLongClick = { park, view ->
                Toast.makeText(this, "Click largo en ${park.name}", Toast.LENGTH_SHORT).show()
                val removedIndex = Parks.eliminar(park)
                Log.e("ParkRecycleActivity", "Eliminado parque ${park.name} en la posición $removedIndex")

                // 2. Notifica al adaptador que un item ha sido eliminado en esa posición específica.
                //    Esto provoca que el RecyclerView actualice la vista y muestre una animación.
                if (removedIndex != -1) {
                    binding.rvParks.adapter?.notifyItemRemoved(removedIndex)
                }
                true
            }
        )

        // Asignar el adaptador al RecyclerView
        binding.rvParks.apply {
            layoutManager = LinearLayoutManager(this@ParkRecycleActivity)
            setHasFixedSize(true)
            this.adapter = adapter
        }
    }
}
