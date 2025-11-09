package com.gaizkafrost.ejercicioparque

import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.gaizkafrost.ejercicioparque.Park

class ParkViewHolder (itemView: View) : RecyclerView.ViewHolder(itemView){

    val name = itemView.findViewById<TextView>(R.id.tvParkName) as TextView
    val description = itemView.findViewById<TextView>(R.id.tvParkDescription) as TextView

    fun bind (
        parque: Park,
        eventListenerClick: (Park, View) -> Unit,
        eventListenerLongClick: (Park, View) -> Boolean
    ){
        name.text = parque.name
        description.text = parque.description

        itemView.setOnClickListener { eventListenerClick (parque, itemView) }
        itemView.setOnLongClickListener { eventListenerLongClick (parque, itemView); true }
    }
}
