fun main() {
    val comp = Comparador()
    comp.numero1 = 10
    comp.numero2 = 10
    println(comp.comparar())
}

class Comparador {

    var numero1: Int = 0
    var numero2: Int = 0

    fun comparar(): String {
        return when {
            numero1 > numero2 -> "El numero 1 es mayor"
            numero2 > numero1 -> "El numero 2 es mayor"
            else -> "Son iguales"
        }
    }
}

