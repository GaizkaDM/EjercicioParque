package com.gaizkafrost.ejercicioparque

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.gaizkafrost.ejercicioparque.databinding.ItemParkBinding // 1. Importa la clase de ViewBinding
import com.squareup.picasso.Picasso

class AdaptadorParques(
    private val eventListenerClick: (Park, View) -> Unit,
    private val eventListenerLongClick: (Park, View) -> Boolean
) : RecyclerView.Adapter<AdaptadorParques.ParkViewHolder>() { // 2. Usa el ViewHolder interno

    // 3. DEFINE LA CLASE ParkViewHolder DENTRO DEL ADAPTADOR
    inner class ParkViewHolder(val binding: ItemParkBinding) : RecyclerView.ViewHolder(binding.root) {

        // 4. CREA EL MÉTODO bind() PARA ASIGNAR DATOS Y LISTENERS
        fun bind(
            park: Park,
            clickListener: (Park, View) -> Unit,
            longClickListener: (Park, View) -> Boolean
        ) {
            // Asigna los datos a las vistas usando el objeto 'binding'
            binding.tvParkName.text = park.name
            binding.tvParkDescription.text = park.description

            // Carga la imagen con Picasso
            park.imageUrl?.let {
                if (it.isNotEmpty()) {
                    Picasso.get().load(it).into(binding.ivParkImage)
                }
            }

            // Asigna los listeners a la vista raíz del item
            binding.root.setOnClickListener { clickListener(park, it) }
            binding.root.setOnLongClickListener { longClickListener(park, it) }
        }
    }

    // 5. USA ViewBinding PARA CREAR EL ViewHolder
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ParkViewHolder {
        val binding = ItemParkBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ParkViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return Parks.parks.size
    }

    // 6. LLAMA AL MÉTODO bind() DEL HOLDER
    override fun onBindViewHolder(holder: ParkViewHolder, position: Int) {
        val park = Parks.parks[position]
        holder.bind(park, eventListenerClick, eventListenerLongClick)
    }
}
