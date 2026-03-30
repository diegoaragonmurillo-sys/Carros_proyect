package automotriz

interface Motorizado {
    val tipoMotor: String
}

interface Conducible {
    fun conducir()
}



class AutoDeportivo(marca: String, modelo: String) :
    Vehiculo(marca, modelo), Motorizado, Conducible {

    override val tipoMotor = "V8 Biturbo"

    override fun conducir() {
        println("¡El $marca $modelo ruge con su motor $tipoMotor y acelera a fondo!")
    }
}