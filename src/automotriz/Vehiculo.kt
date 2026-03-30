package automotriz

open class Vehiculo(open var marca: String = "Genérico", open var modelo: String = "Base") {

    open var combustibleLitros: Int = 40
        set(valor) {
            println(">>> [SISTEMA]: Cargando $valor litros al tanque del $marca...")
            field = valor
        }

    open fun mostrarDetalles() {
        println("Vehículo: $marca $modelo | Combustible actual: $combustibleLitros L")
    }
}

class Camion(marca: String, modelo: String, val cargaMax: Int) : Vehiculo(marca, modelo)