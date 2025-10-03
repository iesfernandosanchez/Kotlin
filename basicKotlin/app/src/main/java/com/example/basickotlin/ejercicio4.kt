package com.curso20252026.pmdm

fun main() {
    val dato: Any = true

    when (dato) {
        is String -> println("Es un String de longitud ${dato.length}")
        is Int -> println("Es un Int: su doble es ${dato * 2}")
        is Boolean -> println(if (dato) "Es verdadero" else "Es falso")
        else -> println("Tipo no reconocido")
    }
}