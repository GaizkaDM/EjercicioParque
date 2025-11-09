package com.gaizkafrost.ejercicioparque

import android.content.Context
import android.util.Log
import com.gaizkafrost.ejercicioparque.Park
import org.json.JSONArray
import org.json.JSONObject
import org.json.JSONTokener
import java.util.Scanner

//El objeto Parks contendrá una lista de parques y
//representará nuestro modelo de datos

object Parks {
    //Internamente guardaremos una lista de paqrues
    var parks: ArrayList<Park>

    init{
        parks = ArrayList<Park>()
    }

    fun cargar (context: Context, resource: Int) {
        //Este metodo añadirá a la lista Parks todos los parkes
        //definidos en el fichero res/raw/parks.json

        //Obtenemos un inputStream a partir del recurso JSON indicado y leemos el fichero
        val inputStream = context.resources.openRawResource(resource)
        //Lectura del stream. Con el dilimitador \\A indicamos que se lea todo el fichero
        //obtenemos un String con el conteneido del JSON
        val jsonString: String = Scanner(inputStream).useDelimiter("\\A").next()

        //Conversión del objeto a JSON
        val obj = (JSONTokener(jsonString)).nextValue() as JSONObject

        //Obtenemos el JSONArray del componente parks
        var jsa = obj["parks"] as JSONArray

        //Recorremos el JSONArray, creando los parques y añadiendolos a la colección
        for (i in 0..jsa.length() -1){
            var park = jsa[i]as JSONObject

            try{
                parks.add (
                    Park(
                        park["name"]as String,
                        park["desc"] as String,
                        park["phone"] as String,
                        park["website"] as String,
                        park["openingTime"] as String,
                        park["closingTime"] as String,
                        park["sports"] as Boolean,
                        park["children"] as Boolean,
                        park["bar"] as Boolean,
                    )
                )
            }catch (e: Exception){
                Log.e("[Park.kt]", e.toString())
            }
        }
    }  //End populate

    //Método para añadir un parke
    fun aniadir(parc:Park){
        parks.add(parc)
    }

    //Método para reemplazar un parque por otro
    fun replace (originalPark: Park, newPark: Park){
        val index = parks.indexOf(originalPark)
        parks[index]= newPark
    }

    //Método para eliminar un parque
    fun eliminar (originalPark: Park):Int {
        val index = parks.indexOf(originalPark)
        parks.remove(originalPark)
        return index //Retorna el indice del parque elimando
    }
}

