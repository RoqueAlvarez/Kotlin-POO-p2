// Descuento
class Descuento {
    var monto = 0.0
    fun calcularDescuento() = when {
        monto >= 3000 -> monto * 0.20
        monto >= 1000 -> monto * 0.10
        else -> 0.0
    }
    fun totalAPagar() = monto - calcularDescuento()
}

// Evaluador
class Evaluador {
    var calificacion = 0
    fun resultado() = when {
        calificacion == 10 -> "Excelente"
        calificacion >= 8 -> "Bueno"
        calificacion >= 6 -> "Suficiente"
        else -> "Reprobado"
    }
}

// Propina
class Propina {
    var consumo = 0.0
    fun calcularPropina() = when {
        consumo >= 1000 -> consumo * 0.15
        consumo >= 500 -> consumo * 0.10
        else -> consumo * 0.05
    }
    fun totalConPropina() = consumo + calcularPropina()
}

// ValidadorEdad
class ValidadorEdad {
    var edad = 0
    fun categoria() = when {
        edad >= 65 -> "Adulto mayor"
        edad >= 18 -> "Adulto"
        else -> "Menor de edad"
    }
}

// Comparador
class Comparador {
    var numero1 = 0
    var numero2 = 0
    fun comparar() = when {
        numero1 > numero2 -> "El primero es mayor"
        numero1 < numero2 -> "El segundo es mayor"
        else -> "Son iguales"
    }
}

// Main
fun main() {
    val compra = Descuento()
    compra.monto = 3200.0
    println(compra.calcularDescuento())
    println(compra.totalAPagar())

    val eval = Evaluador()
    eval.calificacion = 8
    println(eval.resultado())

    val cuenta = Propina()
    cuenta.consumo = 800.0
    println(cuenta.calcularPropina())
    println(cuenta.totalConPropina())

    val persona = ValidadorEdad()
    persona.edad = 70
    println(persona.categoria())

    val comp = Comparador()
    comp.numero1 = 10
    comp.numero2 = 10
    println(comp.comparar())
}