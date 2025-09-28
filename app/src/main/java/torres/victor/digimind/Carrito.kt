package torres.victor.digimind

import java.io.Serializable

class Carrito: Serializable {

    var recordatorios = ArrayList<Recordatorio>()

    fun agregar(r: Recordatorio): Boolean{

        return recordatorios.add(r)

    }

}