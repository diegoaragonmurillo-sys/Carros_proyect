package automotriz

fun ejecutarPrueba() {
    println("===== INICIO DEL LABORATORIO: SISTEMA AUTOMOTRIZ =====")

    // f
    val miCamion = Camion("Volvo", "FH16", 18000)
    miCamion.combustibleLitros = 250  // Esto activa el mensaje del Setter
    miCamion.mostrarDetalles()

    println("\n-----------------------------------------------------")

    // 2. ca
    val miDeportivo = AutoDeportivo("Porsche", "911 Carrera")
    miDeportivo.mostrarDetalles()
    miDeportivo.conducir()

    println("=====================================================")
}

fun main() {
    ejecutarPrueba()
}