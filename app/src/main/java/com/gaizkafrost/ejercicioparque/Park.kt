package com.gaizkafrost.ejercicioparque

import java.io.Serializable

//Definimos la data class Park que modelará un parque
data class Park(
    // Parámetros que sí queremos que sean obligatorios
    var name: String,
    var description: String?,

    // Parámetros opcionales con valores por defecto
    // Si no se les pasa un valor al crear el objeto, usarán el valor que les damos aquí.
    var phone: String? = null,
    var webiste: String? = null, // CORRECCIÓN: "website" en lugar de "webiste" es más común
    var openingTime: String? = null,
    var closingTime: String? = null,
    var sports: Boolean? = false,
    var children: Boolean? = false,
    var Bar: Boolean? = false,

    // Parámetro extra para la imagen, que sí usaremos en el RecyclerView
    val imageUrl: String? = null

) : Serializable
